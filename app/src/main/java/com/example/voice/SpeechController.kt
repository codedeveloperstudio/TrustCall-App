package com.example.voice

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.speech.RecognitionListener
import android.speech.RecognizerIntent
import android.speech.SpeechRecognizer
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import com.example.model.AppLang
import java.util.UUID

class SpeechController(
  private val context: Context,
  private val onMissingTtsLanguagesChanged: (Set<AppLang>) -> Unit,
) {
  private val mainHandler = Handler(Looper.getMainLooper())
  private var tts: TextToSpeech? = null
  private var ttsReady = false
  @Volatile private var availableLanguages: Set<AppLang> = AppLang.entries.toSet()
  @Volatile private var isSpeakingWarning = false
  @Volatile private var activeWarningUtteranceId: String? = null

  private var recognizer: SpeechRecognizer? = null

  init {
    try {
      tts =
        TextToSpeech(context.applicationContext) { status ->
          if (status == TextToSpeech.SUCCESS) {
            ttsReady = true
            checkLanguageSupport()
            tts?.setOnUtteranceProgressListener(
              object : UtteranceProgressListener() {
                override fun onStart(utteranceId: String?) {}

                override fun onDone(utteranceId: String?) {
                  if (utteranceId == activeWarningUtteranceId) {
                    isSpeakingWarning = false
                  }
                }

                @Deprecated("Deprecated in Java")
                override fun onError(utteranceId: String?) {
                  if (utteranceId == activeWarningUtteranceId) {
                    isSpeakingWarning = false
                  }
                }
              }
            )
          }
        }
    } catch (_: Exception) {
      ttsReady = false
    }
  }

  private fun checkLanguageSupport() {
    val engine = tts ?: return
    val supported = mutableSetOf(AppLang.EN)
    val missing = mutableSetOf<AppLang>()
    for (lang in AppLang.entries) {
      if (lang == AppLang.EN) continue
      val isAvail =
        try {
          val code = engine.isLanguageAvailable(lang.toJavaLocale())
          code != TextToSpeech.LANG_MISSING_DATA && code != TextToSpeech.LANG_NOT_SUPPORTED
        } catch (_: Exception) {
          false
        }
      if (isAvail) supported.add(lang) else missing.add(lang)
    }
    availableLanguages = supported
    mainHandler.post { onMissingTtsLanguagesChanged(missing) }
  }

  fun isLanguageVoiceMissing(lang: AppLang): Boolean =
    ttsReady && lang != AppLang.EN && lang !in availableLanguages

  fun speak(
    lang: AppLang,
    textInLang: String,
    fallbackEnText: String = textInLang,
    isWarning: Boolean = false,
    forceCancel: Boolean = true,
  ) {
    val engine = tts ?: return
    if (!ttsReady) return
    if (!forceCancel && isSpeakingWarning && engine.isSpeaking) return

    val useEnglishFallback = lang != AppLang.EN && lang !in availableLanguages
    val targetLocale =
      if (!useEnglishFallback) lang.toJavaLocale() else AppLang.EN.toJavaLocale()
    val textToSpeak =
      if (!useEnglishFallback) textInLang.ifBlank { fallbackEnText }
      else fallbackEnText.ifBlank { textInLang }

    if (textToSpeak.isBlank()) return

    val utteranceId = UUID.randomUUID().toString()
    if (isWarning) {
      isSpeakingWarning = true
      activeWarningUtteranceId = utteranceId
    } else if (forceCancel) {
      isSpeakingWarning = false
      activeWarningUtteranceId = null
    }

    try {
      engine.language = targetLocale
      val queueMode = if (forceCancel) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
      engine.speak(textToSpeak, queueMode, null, utteranceId)
    } catch (_: Exception) {
      isSpeakingWarning = false
    }
  }

  fun cancelSpeech() {
    isSpeakingWarning = false
    activeWarningUtteranceId = null
    try {
      tts?.stop()
    } catch (_: Exception) {}
  }

  fun isRecognitionAvailable(): Boolean =
    try {
      SpeechRecognizer.isRecognitionAvailable(context)
    } catch (_: Exception) {
      false
    }

  fun startListening(
    lang: AppLang,
    partialResults: Boolean,
    onPartial: (String) -> Unit,
    onFinal: (String) -> Unit,
    onError: (Int) -> Unit,
    onSpeechStart: () -> Unit = {},
    onRmsChanged: (Float) -> Unit = {},
  ) {
    mainHandler.post {
      stopListeningImmediate()
      if (!isRecognitionAvailable()) {
        onError(-1)
        return@post
      }

      try {
        val sr = SpeechRecognizer.createSpeechRecognizer(context.applicationContext)
        recognizer = sr
        sr.setRecognitionListener(
          object : RecognitionListener {
            override fun onReadyForSpeech(params: Bundle?) {}

            override fun onBeginningOfSpeech() {
              onSpeechStart()
            }

            override fun onRmsChanged(rmsdB: Float) {
              onRmsChanged(rmsdB)
            }

            override fun onBufferReceived(buffer: ByteArray?) {}

            override fun onEndOfSpeech() {}

            override fun onError(error: Int) {
              onError(error)
            }

            override fun onResults(results: Bundle?) {
              val text =
                results
                  ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                  ?.firstOrNull()
                  .orEmpty()
              onFinal(text)
            }

            override fun onPartialResults(partial: Bundle?) {
              val text =
                partial
                  ?.getStringArrayList(SpeechRecognizer.RESULTS_RECOGNITION)
                  ?.firstOrNull()
                  .orEmpty()
              onPartial(text)
            }

            override fun onEvent(eventType: Int, params: Bundle?) {}
          }
        )

        val intent =
          Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_MODEL, RecognizerIntent.LANGUAGE_MODEL_FREE_FORM)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE, lang.localeTag)
            putExtra(RecognizerIntent.EXTRA_LANGUAGE_PREFERENCE, lang.localeTag)
            putExtra(RecognizerIntent.EXTRA_PARTIAL_RESULTS, partialResults)
            putExtra(RecognizerIntent.EXTRA_MAX_RESULTS, 1)
          }
        sr.startListening(intent)
      } catch (_: Exception) {
        onError(-1)
      }
    }
  }

  fun stopListening() {
    mainHandler.post { stopListeningImmediate() }
  }

  private fun stopListeningImmediate() {
    try {
      recognizer?.cancel()
      recognizer?.destroy()
    } catch (_: Exception) {}
    recognizer = null
  }

  fun shutdown() {
    stopListeningImmediate()
    cancelSpeech()
    try {
      tts?.shutdown()
    } catch (_: Exception) {}
    tts = null
  }
}
