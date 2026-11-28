package com.example.ui

import android.Manifest
import android.app.Application
import android.content.ActivityNotFoundException
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.speech.SpeechRecognizer
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.ai.AiRepository
import com.example.ai.PlaceholderAiRepository
import com.example.data.CallHistoryStorage
import com.example.data.Translations
import com.example.engine.ScamDetector
import com.example.engine.StressAnalyzer
import com.example.model.AppLang
import com.example.model.AppScreen
import com.example.model.AudioStressState
import com.example.model.CallHistoryEntry
import com.example.model.CallMode
import com.example.model.CaughtSignal
import com.example.model.EmergencyContactConfig
import com.example.model.HistoryFilter
import com.example.model.RiskLevel
import com.example.model.ScamCategory
import com.example.model.ScenarioId
import com.example.model.SosAction
import com.example.model.SosHelper
import com.example.model.Stats30Day
import com.example.model.TranscriptBubble
import com.example.model.TranscriptionUiState
import com.example.model.VoiceCommand
import com.example.voice.MicrophoneAudioRecorder
import com.example.voice.SpeechController
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class SavdhanUiState(
  val lang: AppLang = AppLang.EN,
  val isDarkTheme: Boolean = false,
  val isGuardEnabled: Boolean = true,
  val currentScreen: AppScreen = AppScreen.HOME,
  val missingTtsLanguages: Set<AppLang> = emptySet(),
  val showLanguagePickerModal: Boolean = false,
  val isHomeListening: Boolean = false,
  val homeVoiceFeedback: String? = null,
  val homeVoiceError: Boolean = false,
  val showHomeTapFallback: Boolean = false,
  val showVoiceCommandsModal: Boolean = false,
  val recentHistory: List<CallHistoryEntry> = emptyList(),
  val historyFilter: HistoryFilter = HistoryFilter.ALL,
  val stats30Day: Stats30Day = Stats30Day(0, 0, 0, 0),
  val isCallActive: Boolean = false,
  val callMode: CallMode? = null,
  val scenarioId: ScenarioId? = null,
  val elapsedSeconds: Int = 0,
  val isPaused: Boolean = false,
  val score: Int = 0,
  val riskLevel: RiskLevel = RiskLevel.SAFE,
  val caughtSignals: Map<ScamCategory, CaughtSignal> = emptyMap(),
  val transcript: List<TranscriptBubble> = emptyList(),
  val interimSpeech: String = "",
  val callMicNotice: String? = null,
  val callMicIsError: Boolean = false,
  val verdictBanner: String? = null,
  val activeWarningOverlay: RiskLevel? = null,
  val showFamilyAlert: Boolean = false,
  val stressState: AudioStressState = AudioStressState(),
  val transcriptionState: TranscriptionUiState = TranscriptionUiState.Idle,
  val emergencyContact: EmergencyContactConfig = EmergencyContactConfig(),
  val showSosEditDialog: Boolean = false,
  val sosStatusBanner: String? = null,
  val isPrivacyMode: Boolean = false,
  val isTranscriptRevealed: Boolean = false,
) {
  val isSelectedVoiceMissing: Boolean
    get() = lang != AppLang.EN && lang in missingTtsLanguages
}

class SavdhanViewModel(application: Application) : AndroidViewModel(application) {
  private val storage = CallHistoryStorage(application)
  private val aiRepository: AiRepository = PlaceholderAiRepository()
  private val audioRecorder = MicrophoneAudioRecorder()
  private val _uiState = MutableStateFlow(SavdhanUiState())
  val uiState: StateFlow<SavdhanUiState> = _uiState.asStateFlow()

  private var callSessionId = 0L
  private var demoIndex = 0
  private var demoJob: Job? = null
  private var clockJob: Job? = null
  private var micRestartJob: Job? = null
  private var transcribeTimerJob: Job? = null
  private var transcribeJob: Job? = null
  private var carefulShown = false
  private var dangerShown = false
  private var familyAlertShown = false
  private var warningsMuted = false
  private var voiceRetryCount = 0
  private var shouldKeepLiveMic = false
  private var pendingMicAction: (() -> Unit)? = null
  private var speechStartMs: Long = 0L
  private var lastManualLineAtMs: Long = 0L
  private var peakUtteranceEnergy: Float = 0f
  private val recentRmsSamples = ArrayDeque<Float>()
  private var lastRmsUiUpdateMs: Long = 0L

  private val speech =
    SpeechController(application) { missingSet ->
      _uiState.update { it.copy(missingTtsLanguages = missingSet) }
    }

  init {
    _uiState.update {
      it.copy(
        lang = storage.loadLanguage(),
        isDarkTheme = storage.loadDarkTheme(),
        isGuardEnabled = storage.loadGuardEnabled(),
        isPrivacyMode = storage.loadPrivacyMode(),
        emergencyContact = storage.loadEmergencyContact(),
      )
    }
    refreshHistoryAndStats()
  }

  private fun refreshHistoryAndStats() {
    _uiState.update {
      it.copy(
        recentHistory = storage.loadRecentHistory(),
        stats30Day = storage.load30DayStats(),
      )
    }
  }

  fun hasRecordAudioPermission(): Boolean =
    ContextCompat.checkSelfPermission(
      getApplication(),
      Manifest.permission.RECORD_AUDIO,
    ) == PackageManager.PERMISSION_GRANTED

  fun onPermissionResult(granted: Boolean, requestPermission: () -> Unit = {}) {
    val action = pendingMicAction
    pendingMicAction = null
    if (granted) {
      action?.invoke()
    } else {
      val s = Translations.get(_uiState.value.lang)
      if (_uiState.value.currentScreen == AppScreen.HOME) {
        _uiState.update {
          it.copy(
            isHomeListening = false,
            homeVoiceFeedback = s.micDenied,
            homeVoiceError = true,
            showHomeTapFallback = true,
          )
        }
      } else if (_uiState.value.currentScreen == AppScreen.TRANSCRIBE_AUDIO) {
        _uiState.update {
          it.copy(transcriptionState = TranscriptionUiState.Error(s.micDenied))
        }
      } else if (_uiState.value.isCallActive) {
        _uiState.update {
          it.copy(callMicNotice = s.micDenied, callMicIsError = true)
        }
      }
    }
  }

  fun setLanguage(lang: AppLang) {
    storage.saveLanguage(lang)
    _uiState.update { it.copy(lang = lang, showLanguagePickerModal = false) }
  }

  fun openLanguagePicker() {
    _uiState.update { it.copy(showLanguagePickerModal = true) }
  }

  fun dismissLanguagePicker() {
    _uiState.update { it.copy(showLanguagePickerModal = false) }
  }

  fun setDarkTheme(enabled: Boolean) {
    if (_uiState.value.isDarkTheme == enabled) return
    storage.saveDarkTheme(enabled)
    _uiState.update { it.copy(isDarkTheme = enabled) }
  }

  fun setGuardEnabled(enabled: Boolean) {
    if (_uiState.value.isGuardEnabled == enabled) return
    storage.saveGuardEnabled(enabled)
    if (!enabled) {
      speech.cancelSpeech()
      _uiState.update {
        it.copy(
          isGuardEnabled = false,
          activeWarningOverlay = null,
          showFamilyAlert = false,
        )
      }
    } else {
      val state = _uiState.value
      if (state.isCallActive && state.transcript.isNotEmpty()) {
        val rescoredTranscript =
          state.transcript.map { bubble ->
            if (bubble.matches.isNotEmpty()) bubble else bubble.copy(matches = ScamDetector.analyzeLine(bubble.text))
          }
        val updatedSignals = state.caughtSignals.toMutableMap()
        for (bubble in rescoredTranscript) {
          for (m in bubble.matches) {
            val existing = updatedSignals[m.category]
            if (existing == null) {
              updatedSignals[m.category] = CaughtSignal(m.category, listOf(m.phrase))
            } else if (existing.phrases.none { it.equals(m.phrase, ignoreCase = true) }) {
              updatedSignals[m.category] = existing.copy(phrases = existing.phrases + m.phrase)
            }
          }
        }
        val newScore = updatedSignals.keys.sumOf { it.points }.coerceAtMost(100)
        val newLevel = ScamDetector.computeRiskLevel(newScore)
        _uiState.update {
          it.copy(
            isGuardEnabled = true,
            score = newScore,
            riskLevel = newLevel,
            caughtSignals = updatedSignals,
            transcript = rescoredTranscript,
          )
        }
      } else {
        _uiState.update { it.copy(isGuardEnabled = true) }
      }
    }
  }

  fun togglePrivacyMode() {
    val next = !_uiState.value.isPrivacyMode
    storage.savePrivacyMode(next)
    _uiState.update { it.copy(isPrivacyMode = next, isTranscriptRevealed = false) }
  }

  fun setTranscriptRevealed(revealed: Boolean) {
    if (_uiState.value.isTranscriptRevealed == revealed) return
    _uiState.update { it.copy(isTranscriptRevealed = revealed) }
  }

  fun setHistoryFilter(filter: HistoryFilter) {
    _uiState.update { it.copy(historyFilter = filter) }
  }

  fun openVoiceCommandsModal() {
    _uiState.update { it.copy(showVoiceCommandsModal = true) }
  }

  fun dismissVoiceCommandsModal() {
    _uiState.update { it.copy(showVoiceCommandsModal = false) }
  }

  fun openSosSettingsDialog() {
    _uiState.update { it.copy(showSosEditDialog = true) }
  }

  fun dismissSosSettingsDialog() {
    _uiState.update { it.copy(showSosEditDialog = false) }
  }

  fun saveEmergencyContact(name: String, phone: String, action: SosAction) {
    val cleanedName = name.trim().ifBlank { "Rohan" }
    val cleanedPhone = phone.trim()
    if (!SosHelper.isValidPhone(cleanedPhone)) return
    val updated = EmergencyContactConfig(name = cleanedName, phone = cleanedPhone, action = action)
    storage.saveEmergencyContact(updated)
    _uiState.update {
      it.copy(
        emergencyContact = updated,
        showSosEditDialog = false,
      )
    }
  }

  fun dismissSosBanner() {
    _uiState.update { it.copy(sosStatusBanner = null) }
  }

  fun triggerEmergencySos(overrideAction: SosAction? = null) {
    val state = _uiState.value
    val contact = state.emergencyContact
    val action = overrideAction ?: contact.action
    val s = Translations.get(state.lang)
    val sanitizedPhone = SosHelper.sanitizePhoneForUri(contact.phone)
    val riskLabel = s.levels.getValue(state.riskLevel)
    val message = SosHelper.formatSosMessage(s.sosMessageTemplate, riskLabel, state.score)

    val intent =
      when (action) {
        SosAction.SMS ->
          Intent(Intent.ACTION_SENDTO, Uri.parse("smsto:${Uri.encode(sanitizedPhone)}")).apply {
            putExtra("sms_body", message)
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
          }
        SosAction.CALL ->
          Intent(Intent.ACTION_DIAL, Uri.parse("tel:${Uri.encode(sanitizedPhone)}")).apply {
            addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
          }
      }

    val bannerText =
      try {
        getApplication<Application>().startActivity(intent)
        when (action) {
          SosAction.SMS -> String.format(java.util.Locale.US, s.sosTriggeredSms, contact.name, contact.phone)
          SosAction.CALL -> String.format(java.util.Locale.US, s.sosTriggeredCall, contact.name, contact.phone)
        }
      } catch (_: ActivityNotFoundException) {
        String.format(java.util.Locale.US, s.sosNoAppFallback, contact.name, contact.phone)
      } catch (_: Exception) {
        String.format(java.util.Locale.US, s.sosNoAppFallback, contact.name, contact.phone)
      }

    _uiState.update { it.copy(sosStatusBanner = bannerText) }
  }

  fun callCyberCrimeHelpline() {
    val state = _uiState.value
    val s = Translations.get(state.lang)
    speech.cancelSpeech()
    if (state.isCallActive && !state.isPaused) {
      demoJob?.cancel()
      shouldKeepLiveMic = false
      micRestartJob?.cancel()
      speech.stopListening()
      _uiState.update { it.copy(isPaused = true) }
    }

    val intent =
      Intent(Intent.ACTION_DIAL, Uri.parse("tel:1930")).apply {
        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
      }

    var dialerOpened = false
    val bannerText =
      try {
        getApplication<Application>().startActivity(intent)
        dialerOpened = true
        String.format(java.util.Locale.US, s.sosTriggeredCall, "Cyber Crime Helpline", "1930")
      } catch (_: ActivityNotFoundException) {
        String.format(java.util.Locale.US, s.sosNoAppFallback, "Cyber Crime Helpline", "1930")
      } catch (_: Exception) {
        String.format(java.util.Locale.US, s.sosNoAppFallback, "Cyber Crime Helpline", "1930")
      }

    if (!dialerOpened) {
      Toast.makeText(getApplication(), bannerText, Toast.LENGTH_LONG).show()
    }
    _uiState.update { it.copy(sosStatusBanner = bannerText) }
  }

  fun openScenarioPicker() {
    speech.stopListening()
    _uiState.update {
      it.copy(
        currentScreen = AppScreen.SCENARIOS,
        isHomeListening = false,
        showVoiceCommandsModal = false,
      )
    }
  }

  fun openTranscribeAudioScreen() {
    speech.stopListening()
    speech.cancelSpeech()
    _uiState.update {
      it.copy(
        currentScreen = AppScreen.TRANSCRIBE_AUDIO,
        isHomeListening = false,
        showVoiceCommandsModal = false,
      )
    }
  }

  fun closeTranscribeAudioScreen() {
    cleanupTranscriptionResources()
    speech.cancelSpeech()
    _uiState.update {
      it.copy(
        currentScreen = AppScreen.HOME,
        transcriptionState = TranscriptionUiState.Idle,
      )
    }
  }

  fun startAudioTranscriptionRecording(requestPermission: () -> Unit) {
    if (!hasRecordAudioPermission()) {
      pendingMicAction = { beginAudioRecorder() }
      requestPermission()
      return
    }
    beginAudioRecorder()
  }

  private fun beginAudioRecorder() {
    cleanupTranscriptionResources()
    speech.cancelSpeech()
    val s = Translations.get(_uiState.value.lang)
    val started =
      audioRecorder.start(
        onAmplitudeChanged = { level ->
          _uiState.update { state ->
            val current = state.transcriptionState
            if (current is TranscriptionUiState.Recording) {
              state.copy(transcriptionState = current.copy(micLevel = level))
            } else {
              state
            }
          }
        },
        onError = {
          transcribeTimerJob?.cancel()
          _uiState.update {
            it.copy(transcriptionState = TranscriptionUiState.Error(s.transcribeRecorderError))
          }
        },
      )
    if (!started) return

    _uiState.update {
      it.copy(transcriptionState = TranscriptionUiState.Recording(elapsedSeconds = 0, micLevel = 0.08f))
    }
    transcribeTimerJob =
      viewModelScope.launch {
        while (true) {
          delay(1000L)
          _uiState.update { state ->
            val current = state.transcriptionState
            if (current is TranscriptionUiState.Recording) {
              state.copy(
                transcriptionState = current.copy(elapsedSeconds = current.elapsedSeconds + 1)
              )
            } else {
              state
            }
          }
        }
      }
  }

  fun stopAndTranscribeAudio() {
    if (_uiState.value.transcriptionState !is TranscriptionUiState.Recording) return
    transcribeTimerJob?.cancel()
    transcribeTimerJob = null

    val lang = _uiState.value.lang
    val s = Translations.get(lang)
    transcribeJob?.cancel()
    transcribeJob =
      viewModelScope.launch {
        val clip = withContext(Dispatchers.IO) { audioRecorder.stop() }
        if (clip.durationSeconds <= 0 || clip.wavBytes.size <= 44) {
          _uiState.update {
            it.copy(transcriptionState = TranscriptionUiState.Error(s.transcribeEmptyAudioError))
          }
          return@launch
        }

        _uiState.update {
          it.copy(transcriptionState = TranscriptionUiState.Loading(clip.durationSeconds))
        }
        try {
          val result =
            aiRepository.transcribeAudio(
              audioBytes = clip.wavBytes,
              mimeType = "audio/wav",
              durationSeconds = clip.durationSeconds,
              lang = lang,
            )
          val matches = ScamDetector.analyzeLine(result.transcript)
          val points = matches.map { it.category }.toSet().sumOf { it.points }.coerceAtMost(100)
          val riskLevel = ScamDetector.computeRiskLevel(points)
          _uiState.update {
            it.copy(
              transcriptionState =
                TranscriptionUiState.Success(
                  transcript = result.transcript,
                  modelId = result.modelId,
                  isPlaceholder = result.isPlaceholder,
                  durationSeconds = result.durationSeconds,
                  matches = matches,
                  riskLevel = riskLevel,
                )
            )
          }
        } catch (e: CancellationException) {
          throw e
        } catch (e: Exception) {
          _uiState.update {
            it.copy(
              transcriptionState =
                TranscriptionUiState.Error(e.localizedMessage ?: s.transcribeRecorderError)
            )
          }
        }
      }
  }

  fun clearAudioTranscription() {
    cleanupTranscriptionResources()
    speech.cancelSpeech()
    _uiState.update { it.copy(transcriptionState = TranscriptionUiState.Idle) }
  }

  fun readTranscriptionAloud(text: String) {
    speech.speak(_uiState.value.lang, textInLang = text, fallbackEnText = text)
  }

  private fun cleanupTranscriptionResources() {
    transcribeTimerJob?.cancel()
    transcribeTimerJob = null
    transcribeJob?.cancel()
    transcribeJob = null
    audioRecorder.cancel()
  }

  fun startDemoScenario(scenarioId: ScenarioId) {
    cleanupCallResources()
    val session = callSessionId
    resetForNewCall(CallMode.DEMO, scenarioId)
    startClock(session)
    scheduleNextDemoLine(session, immediate = true)
  }

  fun startLiveMicMode(requestPermission: () -> Unit) {
    cleanupCallResources()
    val session = callSessionId
    resetForNewCall(CallMode.MIC, null)
    startClock(session)

    if (!speech.isRecognitionAvailable()) {
      val s = Translations.get(_uiState.value.lang)
      _uiState.update { it.copy(callMicNotice = s.micUnsupported, callMicIsError = true) }
      return
    }

    if (!hasRecordAudioPermission()) {
      pendingMicAction = { beginLiveMicLoop(session) }
      requestPermission()
      return
    }
    beginLiveMicLoop(session)
  }

  fun onVoiceCommandClicked(requestPermission: () -> Unit) {
    val s = Translations.get(_uiState.value.lang)
    if (!speech.isRecognitionAvailable()) {
      _uiState.update {
        it.copy(
          homeVoiceFeedback = s.micUnsupported,
          homeVoiceError = true,
          showHomeTapFallback = true,
        )
      }
      return
    }

    if (_uiState.value.isHomeListening) {
      speech.stopListening()
      _uiState.update { it.copy(isHomeListening = false) }
      return
    }

    if (!hasRecordAudioPermission()) {
      pendingMicAction = { launchHomeVoiceRecognition() }
      requestPermission()
      return
    }
    launchHomeVoiceRecognition()
  }

  private fun launchHomeVoiceRecognition() {
    val lang = _uiState.value.lang
    speech.cancelSpeech()
    _uiState.update {
      it.copy(isHomeListening = true, homeVoiceFeedback = null, homeVoiceError = false)
    }

    speech.startListening(
      lang = lang,
      partialResults = false,
      onPartial = {},
      onFinal = { text ->
        _uiState.update { it.copy(isHomeListening = false) }
        val cmd = ScamDetector.matchVoiceCommand(text)
        if (cmd != null) {
          voiceRetryCount = 0
          val s = Translations.get(_uiState.value.lang)
          _uiState.update {
            it.copy(homeVoiceFeedback = "${s.heardCommandPrefix}\"$text\"", homeVoiceError = false)
          }
          executeVoiceCommand(cmd)
        } else {
          handleUnclearVoice()
        }
      },
      onError = { err ->
        _uiState.update { it.copy(isHomeListening = false) }
        val s = Translations.get(_uiState.value.lang)
        when (err) {
          SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS -> {
            _uiState.update {
              it.copy(homeVoiceFeedback = s.micDenied, homeVoiceError = true, showHomeTapFallback = true)
            }
          }
          -1 -> {
            _uiState.update {
              it.copy(homeVoiceFeedback = s.micUnsupported, homeVoiceError = true, showHomeTapFallback = true)
            }
          }
          else -> handleUnclearVoice()
        }
      },
    )
  }

  private fun handleUnclearVoice() {
    voiceRetryCount += 1
    val lang = _uiState.value.lang
    val s = Translations.get(lang)
    val en = Translations.get(AppLang.EN)
    _uiState.update {
      it.copy(
        homeVoiceFeedback = s.unclearSpeech,
        homeVoiceError = true,
        showHomeTapFallback = voiceRetryCount >= 2,
      )
    }
    speech.speak(lang, textInLang = s.unclearSpeech, fallbackEnText = en.unclearSpeech)
  }

  private fun executeVoiceCommand(cmd: VoiceCommand) {
    when (cmd) {
      VoiceCommand.START_A -> startDemoScenario(ScenarioId.A)
      VoiceCommand.START_B -> startDemoScenario(ScenarioId.B)
      VoiceCommand.START_C -> startDemoScenario(ScenarioId.C)
      VoiceCommand.START_D -> startDemoScenario(ScenarioId.D)
      VoiceCommand.HANG_UP -> {
        if (_uiState.value.isCallActive) endCall(goToSummary = true) else speakVerdict()
      }
      VoiceCommand.IS_REAL -> speakVerdict()
    }
  }

  private fun beginLiveMicLoop(session: Long) {
    if (session != callSessionId || !_uiState.value.isCallActive || _uiState.value.isPaused) return
    val s = Translations.get(_uiState.value.lang)
    shouldKeepLiveMic = true
    _uiState.update { it.copy(callMicNotice = s.listeningLiveStatus, callMicIsError = false) }

    fun listenOnce() {
      if (session != callSessionId || !_uiState.value.isCallActive || _uiState.value.isPaused || !shouldKeepLiveMic) {
        return
      }
      speech.startListening(
        lang = _uiState.value.lang,
        partialResults = true,
        onSpeechStart = {
          if (session == callSessionId && _uiState.value.isCallActive && !_uiState.value.isPaused) {
            speechStartMs = System.currentTimeMillis()
            peakUtteranceEnergy = 0f
            recentRmsSamples.clear()
          }
        },
        onRmsChanged = { rmsDb ->
          if (session == callSessionId && _uiState.value.isCallActive && !_uiState.value.isPaused) {
            val norm = StressAnalyzer.normalizeRmsDb(rmsDb)
            if (norm > peakUtteranceEnergy) peakUtteranceEnergy = norm
            recentRmsSamples.addLast(norm)
            if (recentRmsSamples.size > 16) recentRmsSamples.removeFirst()
            val now = System.currentTimeMillis()
            if (now - lastRmsUiUpdateMs >= 250L) {
              lastRmsUiUpdateMs = now
              val updatedStress =
                StressAnalyzer.evaluateLiveRms(
                  currentState = _uiState.value.stressState,
                  rmsdB = rmsDb,
                  recentNormalized = recentRmsSamples.toList(),
                )
              _uiState.update { it.copy(stressState = updatedStress) }
            }
          }
        },
        onPartial = { partial ->
          if (session == callSessionId && _uiState.value.isCallActive && !_uiState.value.isPaused) {
            if (speechStartMs == 0L && partial.isNotBlank()) {
              speechStartMs = System.currentTimeMillis()
            }
            _uiState.update { it.copy(interimSpeech = partial) }
          }
        },
        onFinal = { finalText ->
          if (session != callSessionId || !_uiState.value.isCallActive) return@startListening
          val now = System.currentTimeMillis()
          val durationMs = if (speechStartMs > 0L) (now - speechStartMs).coerceAtLeast(600L) else null
          val utterancePeak = peakUtteranceEnergy
          speechStartMs = 0L
          peakUtteranceEnergy = 0f
          _uiState.update { it.copy(interimSpeech = "") }
          if (finalText.isNotBlank()) {
            val cmd = ScamDetector.matchVoiceCommand(finalText)
            if (cmd == VoiceCommand.IS_REAL || cmd == VoiceCommand.HANG_UP) {
              executeVoiceCommand(cmd)
            } else {
              processCallerLine(
                rawText = finalText,
                speakLine = false,
                measuredDurationMs = durationMs,
                peakVoiceEnergy = utterancePeak,
              )
            }
          }
          if (shouldKeepLiveMic && !_uiState.value.isPaused && session == callSessionId) {
            micRestartJob?.cancel()
            micRestartJob = viewModelScope.launch {
              delay(250)
              listenOnce()
            }
          }
        },
        onError = { err ->
          if (session != callSessionId || !_uiState.value.isCallActive) return@startListening
          speechStartMs = 0L
          _uiState.update { it.copy(interimSpeech = "") }
          if (err == SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS) {
            shouldKeepLiveMic = false
            val st = Translations.get(_uiState.value.lang)
            _uiState.update { it.copy(callMicNotice = st.micDenied, callMicIsError = true) }
          } else if (shouldKeepLiveMic && !_uiState.value.isPaused) {
            micRestartJob?.cancel()
            micRestartJob = viewModelScope.launch {
              delay(350)
              listenOnce()
            }
          }
        },
      )
    }

    listenOnce()
  }

  private fun resetForNewCall(mode: CallMode, scenarioId: ScenarioId?) {
    demoIndex = 0
    carefulShown = false
    dangerShown = false
    familyAlertShown = false
    warningsMuted = false
    speechStartMs = 0L
    lastManualLineAtMs = 0L
    peakUtteranceEnergy = 0f
    recentRmsSamples.clear()
    _uiState.update {
      it.copy(
        currentScreen = AppScreen.LIVE_CALL,
        isCallActive = true,
        callMode = mode,
        scenarioId = scenarioId,
        elapsedSeconds = 0,
        isPaused = false,
        score = 0,
        riskLevel = RiskLevel.SAFE,
        caughtSignals = emptyMap(),
        transcript = emptyList(),
        interimSpeech = "",
        callMicNotice = null,
        callMicIsError = false,
        verdictBanner = null,
        activeWarningOverlay = null,
        showFamilyAlert = false,
        sosStatusBanner = null,
        isTranscriptRevealed = false,
        stressState = AudioStressState(),
      )
    }
  }

  private fun startClock(session: Long) {
    clockJob?.cancel()
    clockJob =
      viewModelScope.launch {
        while (session == callSessionId && _uiState.value.isCallActive) {
          delay(1000)
          if (session != callSessionId || !_uiState.value.isCallActive) break
          if (!_uiState.value.isPaused) {
            _uiState.update { it.copy(elapsedSeconds = it.elapsedSeconds + 1) }
          }
        }
      }
  }

  private fun scheduleNextDemoLine(session: Long, immediate: Boolean = false) {
    demoJob?.cancel()
    demoJob =
      viewModelScope.launch {
        if (!immediate) delay(2500)
        while (session == callSessionId && _uiState.value.isCallActive && !_uiState.value.isPaused) {
          val scenario = _uiState.value.scenarioId ?: break
          val scripts = Translations.demoScripts[scenario] ?: break
          val lang = _uiState.value.lang
          val enLines = scripts.getValue(AppLang.EN)
          val activeLines = scripts[lang] ?: enLines
          if (demoIndex >= activeLines.size) break

          val idx = demoIndex
          demoIndex += 1
          processCallerLine(
            rawText = activeLines[idx],
            speakLine = true,
            fallbackEnText = enLines.getOrElse(idx) { activeLines[idx] },
          )
          if (demoIndex >= activeLines.size) break
          delay(2500)
        }
      }
  }

  fun submitManualLine(text: String) {
    if (!_uiState.value.isCallActive) return
    val now = System.currentTimeMillis()
    val gap = if (lastManualLineAtMs > 0L) now - lastManualLineAtMs else null
    lastManualLineAtMs = now
    processCallerLine(text, speakLine = false, rapidSubmissionGapMs = gap)
  }

  private fun processCallerLine(
    rawText: String,
    speakLine: Boolean = false,
    fallbackEnText: String? = null,
    measuredDurationMs: Long? = null,
    peakVoiceEnergy: Float = _uiState.value.stressState.voiceEnergy,
    rapidSubmissionGapMs: Long? = null,
  ) {
    val text = rawText.trim()
    if (text.isEmpty() || !_uiState.value.isCallActive) return

    val state = _uiState.value
    if (!state.isGuardEnabled) {
      _uiState.update {
        it.copy(
          transcript = it.transcript + TranscriptBubble(text, emptyList()),
          interimSpeech = "",
        )
      }
      if (speakLine) {
        speech.speak(
          lang = state.lang,
          textInLang = text,
          fallbackEnText = fallbackEnText ?: text,
          isWarning = false,
          forceCancel = false,
        )
      }
      return
    }

    val matches = ScamDetector.analyzeLine(text)
    val updatedStress =
      StressAnalyzer.analyzeUtterance(
        text = text,
        matches = matches,
        previousState = state.stressState,
        measuredDurationMs = measuredDurationMs,
        peakVoiceEnergy = peakVoiceEnergy,
        rapidSubmissionGapMs = rapidSubmissionGapMs,
      )
    val updatedSignals = state.caughtSignals.toMutableMap()
    for (m in matches) {
      val existing = updatedSignals[m.category]
      if (existing == null) {
        updatedSignals[m.category] = CaughtSignal(m.category, listOf(m.phrase))
      } else if (existing.phrases.none { it.equals(m.phrase, ignoreCase = true) }) {
        updatedSignals[m.category] = existing.copy(phrases = existing.phrases + m.phrase)
      }
    }

    val newScore = updatedSignals.keys.sumOf { it.points }.coerceAtMost(100)
    val newLevel = ScamDetector.computeRiskLevel(newScore)

    var newOverlay: RiskLevel? = state.activeWarningOverlay
    var showFamily = state.showFamilyAlert
    var warningTriggered = false

    val lang = state.lang
    val s = Translations.get(lang)
    val en = Translations.get(AppLang.EN)

    if (!warningsMuted) {
      if (newLevel == RiskLevel.DANGER && !dangerShown) {
        dangerShown = true
        carefulShown = true
        warningTriggered = true
        newOverlay = RiskLevel.DANGER
        speech.speak(
          lang = lang,
          textInLang = s.dangerBody,
          fallbackEnText = en.dangerBody,
          isWarning = true,
          forceCancel = true,
        )
        if (!familyAlertShown) {
          familyAlertShown = true
          showFamily = true
        }
      } else if (newLevel == RiskLevel.CAREFUL && !carefulShown) {
        carefulShown = true
        warningTriggered = true
        newOverlay = RiskLevel.CAREFUL
        speech.speak(
          lang = lang,
          textInLang = s.carefulBody,
          fallbackEnText = en.carefulBody,
          isWarning = true,
          forceCancel = true,
        )
      }
    }

    _uiState.update {
      it.copy(
        score = newScore,
        riskLevel = newLevel,
        caughtSignals = updatedSignals,
        transcript = it.transcript + TranscriptBubble(text, matches),
        interimSpeech = "",
        activeWarningOverlay = newOverlay,
        showFamilyAlert = showFamily,
        stressState = updatedStress,
      )
    }

    if (!warningTriggered && speakLine) {
      speech.speak(
        lang = lang,
        textInLang = text,
        fallbackEnText = fallbackEnText ?: text,
        isWarning = false,
        forceCancel = false,
      )
    }
  }

  fun togglePauseResume(requestPermission: () -> Unit) {
    val state = _uiState.value
    if (!state.isCallActive) return
    val pausing = !state.isPaused
    _uiState.update { it.copy(isPaused = pausing) }

    if (pausing) {
      speech.cancelSpeech()
      demoJob?.cancel()
      shouldKeepLiveMic = false
      micRestartJob?.cancel()
      speech.stopListening()
      if (state.callMode == CallMode.MIC) {
        val s = Translations.get(state.lang)
        _uiState.update { it.copy(callMicNotice = s.pausedStatus, callMicIsError = false) }
      }
    } else {
      val session = callSessionId
      if (state.callMode == CallMode.DEMO) {
        scheduleNextDemoLine(session, immediate = true)
      } else if (state.callMode == CallMode.MIC) {
        if (hasRecordAudioPermission()) beginLiveMicLoop(session) else requestPermission()
      }
    }
  }

  fun speakVerdict() {
    val state = _uiState.value
    val s = Translations.get(state.lang)
    val en = Translations.get(AppLang.EN)
    if (!state.isCallActive) {
      _uiState.update { it.copy(homeVoiceFeedback = s.noActiveCall, homeVoiceError = false) }
      speech.speak(state.lang, textInLang = s.noActiveCall, fallbackEnText = en.noActiveCall)
      return
    }
    val verdict = s.verdicts.getValue(state.riskLevel)
    _uiState.update { it.copy(verdictBanner = verdict) }
    speech.speak(
      lang = state.lang,
      textInLang = verdict,
      fallbackEnText = en.verdicts.getValue(state.riskLevel),
      isWarning = false,
      forceCancel = true,
    )
  }

  fun muteFurtherWarnings() {
    warningsMuted = true
    speech.cancelSpeech()
    _uiState.update { it.copy(activeWarningOverlay = null) }
  }

  fun dismissFamilyAlert() {
    _uiState.update { it.copy(showFamilyAlert = false) }
  }

  fun readSummaryAloud() {
    val state = _uiState.value
    fun buildSummarySpeech(lang: AppLang): String {
      val t = Translations.get(lang)
      val sigText =
        if (state.caughtSignals.isEmpty()) t.noSignalsText
        else state.caughtSignals.keys.joinToString(", ") { t.categories.getValue(it) }
      return "${t.summaryTitle}. ${t.levels.getValue(state.riskLevel)}, ${state.score} / 100. ${t.signalsHeading}: $sigText. ${t.tipsHeading}: ${t.tips.joinToString(" ")}"
    }
    speech.speak(
      lang = state.lang,
      textInLang = buildSummarySpeech(state.lang),
      fallbackEnText = buildSummarySpeech(AppLang.EN),
    )
  }

  fun endCall(goToSummary: Boolean) {
    val wasActive = _uiState.value.isCallActive
    val finalLevel = _uiState.value.riskLevel
    cleanupCallResources()
    if (wasActive && goToSummary) {
      storage.saveCompletedCall(finalLevel)
      refreshHistoryAndStats()
    }
    _uiState.update {
      it.copy(
        isCallActive = false,
        currentScreen = if (goToSummary) AppScreen.SUMMARY else AppScreen.HOME,
        activeWarningOverlay = null,
        showFamilyAlert = false,
        sosStatusBanner = null,
        isTranscriptRevealed = false,
      )
    }
  }

  private fun cleanupCallResources() {
    callSessionId += 1
    demoJob?.cancel()
    demoJob = null
    clockJob?.cancel()
    clockJob = null
    micRestartJob?.cancel()
    micRestartJob = null
    shouldKeepLiveMic = false
    speech.stopListening()
    speech.cancelSpeech()
  }

  override fun onCleared() {
    super.onCleared()
    cleanupCallResources()
    cleanupTranscriptionResources()
    speech.shutdown()
  }
}
