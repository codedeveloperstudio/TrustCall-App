package com.example.data

import com.example.data.lang.bnPaOrScriptsByLang
import com.example.data.lang.bnPaOrStringsByLang
import com.example.data.lang.enHiScriptsByLang
import com.example.data.lang.enHiStringsByLang
import com.example.data.lang.mlKnScriptsByLang
import com.example.data.lang.mlKnStringsByLang
import com.example.data.lang.mrGuScriptsByLang
import com.example.data.lang.mrGuStringsByLang
import com.example.data.lang.teTaScriptsByLang
import com.example.data.lang.teTaStringsByLang
import com.example.model.AppLang
import com.example.model.RiskLevel
import com.example.model.ScamCategory
import com.example.model.ScenarioId
import com.example.model.StressLevel
import com.example.model.StressReason
import com.example.model.VoiceCommand

data class ScenarioCopy(val title: String, val desc: String)

data class VoiceCommandGuideItem(
  val command: VoiceCommand,
  val phrase: String,
  val description: String,
  val duringCallOnly: Boolean = false,
)

data class AppStrings(
  val appName: String,
  val languageLabel: String,
  val chooseLanguageTitle: String,
  val backToHome: String,
  val guardOnTitle: String,
  val guardOnSub: String,
  val guardOffTitle: String,
  val guardOffSub: String,
  val guardTurnOnBtn: String,
  val startDemoCall: String,
  val liveMicMode: String,
  val voiceCommandsBtn: String,
  val voiceCommandsListening: String,
  val voiceCommandsList: String,
  val seeVoiceCommandsBtn: String,
  val voiceModalTitle: String,
  val voiceModalSubtitle: String,
  val voiceModalSpeakBtn: String,
  val voiceModalCloseBtn: String,
  val voiceModalWhenAnytime: String,
  val voiceModalWhenInCall: String,
  val voiceCommandGuide: List<VoiceCommandGuideItem>,
  val privacyBanner: String,
  val prototypeNote: String,
  val chooseDemoTitle: String,
  val scenarios: Map<ScenarioId, ScenarioCopy>,
  val liveCallDemoTitle: String,
  val liveCallMicTitle: String,
  val listeningLiveStatus: String,
  val pausedStatus: String,
  val transcriptWaiting: String,
  val manualInputLabel: String,
  val manualInputPlaceholder: String,
  val manualSubmitBtn: String,
  val pauseBtn: String,
  val resumeBtn: String,
  val endCallBtn: String,
  val isCallRealBtn: String,
  val stressLevelHeading: String,
  val stressLevels: Map<StressLevel, String>,
  val stressReasons: Map<StressReason, String>,
  val stressPaceWaiting: String,
  val stressPaceUnit: String,
  val stressCalmAdvice: String,
  val levels: Map<RiskLevel, String>,
  val categories: Map<ScamCategory, String>,
  val carefulTitle: String,
  val carefulBody: String,
  val dangerTitle: String,
  val dangerBody: String,
  val hangUpBtn: String,
  val callHelpline1930Btn: String,
  val knowCallerBtn: String,
  val familyAlertBadge: String,
  val familyAlertText: String,
  val familyAlertDismiss: String,
  val verdicts: Map<RiskLevel, String>,
  val summaryTitle: String,
  val readAloudBtn: String,
  val signalsHeading: String,
  val noSignalsText: String,
  val phrasesLabel: String,
  val tipsHeading: String,
  val tips: List<String>,
  val recentCallsHeading: String,
  val noRecentCalls: String,
  val filterAll: String,
  val noFilteredCalls: String,
  val statsHeading: String,
  val totalCallsLabel: String,
  val noStatsCalls: String,
  val themeLight: String,
  val themeDark: String,
  val micDenied: String,
  val micUnsupported: String,
  val unclearSpeech: String,
  val noActiveCall: String,
  val voiceFallbackNotice: String,
  val heardCommandPrefix: String,
  val transcribeAudioBtn: String,
  val transcribeTitle: String,
  val transcribeSubtitle: String,
  val transcribeModelBadge: String,
  val transcribeFirebaseNotice: String,
  val transcribeStartBtn: String,
  val transcribeStopBtn: String,
  val transcribeClearBtn: String,
  val transcribeRecordingStatus: String,
  val transcribeLoadingStatus: String,
  val transcribeIdleHint: String,
  val transcribeResultHeading: String,
  val transcribeSampleNotice: String,
  val transcribeEmptyAudioError: String,
  val transcribeRecorderError: String,
  val transcribeScamCheckLabel: String,
  val emergencySosBtn: String,
  val emergencySosSmsSub: String,
  val emergencySosCallSub: String,
  val sosCardTitle: String,
  val sosEditBtn: String,
  val sosDialogTitle: String,
  val sosNameLabel: String,
  val sosPhoneLabel: String,
  val sosActionLabel: String,
  val sosActionSms: String,
  val sosActionCall: String,
  val sosSaveBtn: String,
  val sosCancelBtn: String,
  val sosTriggeredSms: String,
  val sosTriggeredCall: String,
  val sosNoAppFallback: String,
  val sosMessageTemplate: String,
  val sosInvalidPhoneError: String,
  val transcriptHeading: String,
  val privacyModeBtn: String,
  val privacyModeOn: String,
  val privacyModeOff: String,
  val privacyTapToReveal: String,
  val privacyHideAgain: String,
)

object Translations {
  val byLang: Map<AppLang, AppStrings> =
    enHiStringsByLang +
      teTaStringsByLang +
      mlKnStringsByLang +
      mrGuStringsByLang +
      bnPaOrStringsByLang

  val demoScripts: Map<ScenarioId, Map<AppLang, List<String>>> =
    ScenarioId.entries.associateWith { scenarioId ->
      val combinedScripts =
        enHiScriptsByLang +
          teTaScriptsByLang +
          mlKnScriptsByLang +
          mrGuScriptsByLang +
          bnPaOrScriptsByLang
      AppLang.entries.associateWith { lang ->
        combinedScripts[lang]?.get(scenarioId)
          ?: enHiScriptsByLang.getValue(AppLang.EN).getValue(scenarioId)
      }
    }

  fun get(lang: AppLang): AppStrings = byLang[lang] ?: byLang.getValue(AppLang.EN)
}
