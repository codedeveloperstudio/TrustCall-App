package com.example.data.lang

import com.example.data.AppStrings
import com.example.data.ScenarioCopy
import com.example.data.VoiceCommandGuideItem
import com.example.model.AppLang
import com.example.model.RiskLevel
import com.example.model.ScamCategory
import com.example.model.ScenarioId
import com.example.model.StressLevel
import com.example.model.StressReason
import com.example.model.VoiceCommand

val mlStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "ഭാഷ",
    chooseLanguageTitle = "ഭാഷ തിരഞ്ഞെടുക്കുക",
    backToHome = "← ഹോമിലേക്ക് മടങ്ങുക",
    guardOnTitle = "സുരക്ഷ ഓണാണ്",
    guardOnSub = "കോളുകളിലെ തട്ടിപ്പുകൾ പരിശോധിക്കാൻ തയ്യാർ",
    guardOffTitle = "സുരക്ഷ ഓഫ് ആണ്",
    guardOffSub = "തട്ടിപ്പ് കോൾ സുരക്ഷ താൽക്കാലികമായി നിർത്തി",
    guardTurnOnBtn = "സുരക്ഷ ഓൺ ആക്കുക",
    startDemoCall = "ഡെമോ കോൾ തുടങ്ങുക",
    liveMicMode = "ലൈവ് മൈക്ക് മോഡ്",
    voiceCommandsBtn = "ശബ്ദ കമാൻഡുകൾ",
    voiceCommandsListening = "കേൾക്കുന്നു... കമാൻഡ് പറയൂ",
    voiceCommandsList =
      "പറയൂ: \"ഡിജിറ്റൽ അറസ്റ്റ്\", \"ബാങ്ക് കോൾ\", \"കൊറിയർ\", \"ഫാമിലി കോൾ\", \"ഫോൺ കട്ട് ചെയ്യൂ\", അല്ലെങ്കിൽ \"ഈ കോൾ ശരിയാണോ\".",
    seeVoiceCommandsBtn = "എല്ലാ ശബ്ദ കമാൻഡുകളും",
    voiceModalTitle = "ശബ്ദ കമാൻഡുകൾ",
    voiceModalSubtitle = "ഹോമിൽ \"ശബ്ദ കമാൻഡുകൾ\" അമർത്തുക അല്ലെങ്കിൽ കോളിൽ പറയുക:",
    voiceModalSpeakBtn = "കമാൻഡ് പറയുക",
    voiceModalCloseBtn = "അടയ്ക്കുക",
    voiceModalWhenAnytime = "ഹോമിൽ ഉപയോഗിക്കുക",
    voiceModalWhenInCall = "കോളിനിടയിൽ ഉപയോഗിക്കുക",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"ഡിജിറ്റൽ അറസ്റ്റ്\"",
          description = "ഡെമോ A: വ്യാജ സിബിഐ സൈബർ സെൽ ഭീഷണി",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"ബാങ്ക് കോൾ\" അല്ലെങ്കിൽ \"ബാങ്ക് കെവൈസി\"",
          description = "ഡെമോ B: അക്കൗണ്ട് ബ്ലോക്ക് & റിമോട്ട് ആപ്പ് തട്ടിപ്പ്",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"കൊറിയർ\"",
          description = "ഡെമോ C: കസ്റ്റംസ് പാഴ്സൽ & യുപിഐ പിഴ തട്ടിപ്പ്",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"ഫാമിലി കോൾ\"",
          description = "ഡെമോ D: മകനുമായുള്ള സുരക്ഷിത സംഭാഷണം",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"ഈ കോൾ ശരിയാണോ?\"",
          description = "ഇപ്പോഴത്തെ കോളിന്റെ അപകട നില ഉറക്കെ പറയും",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"ഫോൺ കട്ട് ചെയ്യൂ\" അല്ലെങ്കിൽ \"കോൾ നിർത്തൂ\"",
          description = "കോൾ അവസാനിപ്പിച്ച് സംഗ്രഹം തുറക്കും",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ഓഡിയോ നിങ്ങളുടെ ഫോണിൽ തന്നെ നിൽക്കും. ഒന്നും അപ്‌ലോഡ് ചെയ്യില്ല.",
    prototypeNote = "പ്രോട്ടോടൈപ്പ്: യഥാർത്ഥ ഫോണിൽ ഇത് കോളുകൾക്കിടയിൽ നേരിട്ട് പ്രവർത്തിക്കും.",
    chooseDemoTitle = "ഡെമോ കോൾ തിരഞ്ഞെടുക്കുക",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("ഡിജിറ്റൽ അറസ്റ്റ്", "വ്യാജ സിബിഐ സൈബർ സെൽ ഭീഷണി"),
        ScenarioId.B to ScenarioCopy("ബാങ്ക് കെവൈസി", "അക്കൗണ്ട് ബ്ലോക്ക് & ആപ്പ് കെണി"),
        ScenarioId.C to ScenarioCopy("കൊറിയർ പിഴ", "കസ്റ്റംസ് പാഴ്സൽ & യുപിഐ ആവശ്യം"),
        ScenarioId.D to ScenarioCopy("കുടുംബ കോൾ (സുരക്ഷിതം)", "മകനുമായുള്ള സാധാരണ സംസാരം"),
      ),
    liveCallDemoTitle = "ഡെമോ കോൾ",
    liveCallMicTitle = "ലൈവ് മൈക്ക് മോഡ്",
    listeningLiveStatus = "മൈക്ക് കേൾക്കുന്നു... വിളിക്കുന്നയാളെപ്പോലെ സംസാരിക്കുക.",
    pausedStatus = "കോൾ നിരീക്ഷണം താൽക്കാലികമായി നിർത്തി.",
    transcriptWaiting = "ശബ്ദത്തിനായി കാത്തിരിക്കുന്നു...",
    manualInputLabel = "വിളിച്ചയാൾ പറഞ്ഞത് ടൈപ്പ് ചെയ്യുക",
    manualInputPlaceholder = "ഉദാ: ഇപ്പോൾ തന്നെ ഒടിപി പറയൂ",
    manualSubmitBtn = "പരിശോധിക്കുക",
    pauseBtn = "നിർത്തുക",
    resumeBtn = "തുടരുക",
    endCallBtn = "കോൾ അവസാനിപ്പിക്കുക",
    isCallRealBtn = "ഈ കോൾ ശരിയാണോ?",
    stressLevelHeading = "സമ്മർദ്ദ നില",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "സാധാരണം",
        StressLevel.ELEVATED to "കൂടുതൽ",
        StressLevel.HIGH to "അമിത സമ്മർദ്ദം",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "ശാന്തമായ സംസാര വേഗത",
        StressReason.FAST_PACE to "അസാധാരണ വേഗത്തിൽ സംസാരിക്കുന്നു",
        StressReason.LOUD_TENSE to "ഉച്ചത്തിലുള്ള അല്ലെങ്കിൽ പിരിമുറുക്കമുള്ള ശബ്ദം",
        StressReason.PRESSURE_CADENCE to "ധൃതി / സമ്മർദ്ദ സ്വരം",
        StressReason.FAST_AND_STRESSED to "വേഗത്തിലുള്ള സംസാരവും സമ്മർദ്ദവും",
      ),
    stressPaceWaiting = "സംസാര വേഗത പരിശോധിക്കുന്നു...",
    stressPaceUnit = "വാക്ക്/മിനി",
    stressCalmAdvice = "വിളിക്കുന്നയാൾ ധൃതി കൂട്ടുന്നു — പരിഭ്രമിക്കരുത്.",
    levels =
      mapOf(
        RiskLevel.SAFE to "സുരക്ഷിതം",
        RiskLevel.CAREFUL to "ശ്രദ്ധിക്കുക",
        RiskLevel.DANGER to "അപകടം",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "രഹസ്യ കോഡ് (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "പണത്തിനായുള്ള ആവശ്യം",
        ScamCategory.REMOTE_ACCESS to "റിമോട്ട് ആക്സസ് ആപ്പ്",
        ScamCategory.SECRECY to "രഹസ്യമായി വെക്കാൻ സമ്മർദ്ദം",
        ScamCategory.URGENCY to "ധൃതി / ഭീഷണി",
        ScamCategory.FAKE_AUTHORITY to "വ്യാജ ഉദ്യോഗസ്ഥൻ",
      ),
    carefulTitle = "ശ്രദ്ധിക്കുക!",
    carefulBody = "ശ്രദ്ധിക്കുക. ഈ കോളിൽ തട്ടിപ്പിന്റെ ലക്ഷണങ്ങളുണ്ട്. ഒരു കോഡും നൽകരുത്.",
    dangerTitle = "അപകടം — തട്ടിപ്പ് മുന്നറിയിപ്പ്!",
    dangerBody =
      "നിർത്തുക. ഇതൊരു തട്ടിപ്പാണെന്ന് തോന്നുന്നു. ഒടിപി പറയരുത്. പണം അയക്കരുത്. ഉടൻ ഫോൺ കട്ട് ചെയ്യുക.",
    hangUpBtn = "ഫോൺ കട്ട് ചെയ്യുക",
    callHelpline1930Btn = "സൈബർ ക്രൈം ഹെൽപ്പ്‌ലൈൻ (1930) വിളിക്കുക",
    knowCallerBtn = "എനിക്ക് ഇയാളെ അറിയാം",
    familyAlertBadge = "കുടുംബത്തിന് അലർട്ട് അയച്ചു",
    familyAlertText =
      "രോഹന് സന്ദേശം: നിങ്ങളുടെ അമ്മ ഒരു തട്ടിപ്പ് കോളിലായിരിക്കാം. ദയവായി ഉടൻ വിളിക്കുക.",
    familyAlertDismiss = "ശരി",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "ഇതുവരെ തട്ടിപ്പ് ലക്ഷണങ്ങളില്ല, എങ്കിലും ഒടിപി ആർക്കും നൽകരുത്.",
        RiskLevel.CAREFUL to "ശ്രദ്ധിക്കുക. ഈ കോളിൽ ചില തട്ടിപ്പ് സൂചനകളുണ്ട്.",
        RiskLevel.DANGER to "ഇതൊരു തട്ടിപ്പാണെന്ന് തോന്നുന്നു. ഇപ്പോൾ തന്നെ ഫോൺ കട്ട് ചെയ്യുക.",
      ),
    summaryTitle = "കോൾ സംഗ്രഹം",
    readAloudBtn = "ഉറക്കെ വായിക്കുക",
    signalsHeading = "കണ്ടെത്തിയ സൂചനകൾ",
    noSignalsText = "ഈ കോളിൽ തട്ടിപ്പ് സൂചനകളൊന്നും കണ്ടെത്തിയില്ല.",
    phrasesLabel = "സംശയാസ്പദ വാക്കുകൾ: ",
    tipsHeading = "3 പ്രധാന സുരക്ഷാ നിയമങ്ങൾ",
    tips =
      listOf(
        "നിങ്ങളുടെ OTP, PIN, CVV അല്ലെങ്കിൽ പാസ്‌വേഡ് ആരുമായും പങ്കിടരുത്.",
        "പോലീസ്, സിബിഐ, കസ്റ്റംസ് അല്ലെങ്കിൽ ബാങ്കുകൾ കോളിലൂടെ പണം ചോദിക്കില്ല.",
        "ഭയമോ സമ്മർദ്ദമോ തോന്നിയാൽ ഉടൻ ഫോൺ വെച്ച് 1930-ൽ വിളിക്കുക.",
      ),
    recentCallsHeading = "സമീപകാല കോളുകൾ",
    noRecentCalls = "ഇതുവരെ കോളുകളൊന്നുമില്ല.",
    filterAll = "എല്ലാം",
    noFilteredCalls = "ഈ വിഭാഗത്തിൽ കോളുകളൊന്നുമില്ല.",
    statsHeading = "കഴിഞ്ഞ 30 ദിവസത്തെ സംഗ്രഹം",
    totalCallsLabel = "ആകെ കോളുകൾ",
    noStatsCalls = "കഴിഞ്ഞ 30 ദിവസത്തിൽ കോളുകളൊന്നും രേഖപ്പെടുത്തിയിട്ടില്ല.",
    themeLight = "ലൈറ്റ്",
    themeDark = "ഡാർക്ക്",
    micDenied =
      "മൈക്ക് അനുമതി നിഷേധിച്ചു. താഴെ ടൈപ്പ് ചെയ്യുകയോ ഡെമോ കോൾ പ്രവർത്തിപ്പിക്കുകയോ ചെയ്യാം.",
    micUnsupported =
      "ഈ ഉപകരണത്തിൽ വോയ്‌സ് റെക്കഗ്നിഷൻ ലഭ്യമല്ല. താഴെ ടൈപ്പ് ചെയ്ത് പരിശോധിക്കാം.",
    unclearSpeech = "ക്ഷമിക്കണം, വ്യക്തമായില്ല. ദയവായി വീണ്ടും പറയുക.",
    noActiveCall = "ഇപ്പോൾ സജീവമായ കോളുകളൊന്നുമില്ല.",
    voiceFallbackNotice =
      "ഈ ഉപകരണത്തിൽ മലയാളം ശബ്ദം ലഭ്യമല്ല — ഇംഗ്ലീഷ് ശബ്ദം ഉപയോഗിക്കുന്നു.",
    heardCommandPrefix = "കേട്ടത്: ",
    transcribeAudioBtn = "ഓഡിയോ എഴുത്താക്കുക",
    transcribeTitle = "ഓഡിയോ ട്രാൻസ്ക്രിപ്ഷൻ",
    transcribeSubtitle = "മൈക്കിലൂടെ സംസാരിച്ച് ടെക്സ്റ്റാക്കി മാറ്റുക.",
    transcribeModelBadge = "മോഡൽ: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "ലൈവ് Gemini AI ട്രാൻസ്ക്രിപ്ഷന് Firebase ആവശ്യമാണ്. താഴെ മാതൃക കാണാം.",
    transcribeStartBtn = "റെക്കോർഡിംഗ് തുടങ്ങുക",
    transcribeStopBtn = "നിർത്തി എഴുത്താക്കുക",
    transcribeClearBtn = "മായ്ക്കുക",
    transcribeRecordingStatus = "മൈക്കിൽ റെക്കോർഡ് ചെയ്യുന്നു... വ്യക്തമായി സംസാരിക്കുക.",
    transcribeLoadingStatus = "gemini-3.5-transcribe വഴി എഴുത്താക്കുന്നു...",
    transcribeIdleHint = "തുടങ്ങാൻ \"റെക്കോർഡിംഗ് തുടങ്ങുക\" അമർത്തുക.",
    transcribeResultHeading = "ട്രാൻസ്ക്രിപ്ഷൻ ഫലം",
    transcribeSampleNotice = "മാതൃകാ മറുപടി — ലൈവ് Gemini AI-ക്കായി Firebase ഓണാക്കുക.",
    transcribeEmptyAudioError = "ശബ്ദം ലഭിച്ചില്ല. കുറഞ്ഞത് 1 സെക്കൻഡ് സംസാരിക്കുക.",
    transcribeRecorderError = "ഈ ഉപകരണത്തിൽ മൈക്ക് റെക്കോർഡർ തുടങ്ങാനായില്ല.",
    transcribeScamCheckLabel = "ടെക്സ്റ്റിലെ തട്ടിപ്പ് പരിശോധന:",
    emergencySosBtn = "അടിയന്തര SOS",
    emergencySosSmsSub = "%s-ന് ഉടൻ SMS അയക്കുക",
    emergencySosCallSub = "%s-നെ ഇപ്പോൾ വിളിക്കുക",
    sosCardTitle = "അടിയന്തര SOS കോൺടാക്റ്റ്",
    sosEditBtn = "തിരുത്തുക",
    sosDialogTitle = "അടിയന്തര SOS ക്രമീകരണങ്ങൾ",
    sosNameLabel = "പേര്",
    sosPhoneLabel = "ഫോൺ നമ്പർ",
    sosActionLabel = "SOS നടപടി",
    sosActionSms = "SOS SMS അയക്കുക",
    sosActionCall = "കോൾ ചെയ്യുക",
    sosSaveBtn = "സേവ്",
    sosCancelBtn = "റദ്ദാക്കുക",
    sosTriggeredSms = "%s (%s)-ന് അടിയന്തര SOS SMS തയ്യാർ.",
    sosTriggeredCall = "%s (%s)-ലേക്ക് അടിയന്തര കോൾ തുറക്കുന്നു...",
    sosNoAppFallback = "%s (%s)-ന് SOS തയ്യാർ. SMS അല്ലെങ്കിൽ ഫോൺ ആപ്പ് ലഭ്യമല്ല.",
    sosMessageTemplate =
      "TrustCall SOS: ഒരു കോളിൽ എനിക്ക് സുരക്ഷിതത്വം തോന്നുന്നില്ല (നില: %s, %d/100). ദയവായി ഉടൻ വിളിക്കൂ!",
    sosInvalidPhoneError = "സാധുവായ ഒരു ഫോൺ നമ്പർ നൽകുക.",
    transcriptHeading = "ലൈവ് സംഭാഷണം",
    privacyModeBtn = "പ്രൈവസി മോഡ്",
    privacyModeOn = "പ്രൈവസി: ഓൺ",
    privacyModeOff = "പ്രൈവസി: ഓഫ്",
    privacyTapToReveal = "സ്വകാര്യതയ്ക്കായി മറച്ചിരിക്കുന്നു. കാണാൻ ടാപ്പ് ചെയ്യുക",
    privacyHideAgain = "വീണ്ടും മറയ്ക്കുക",
  )

val knStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "ಭಾಷೆ",
    chooseLanguageTitle = "ಭಾಷೆಯನ್ನು ಆಯ್ಕೆಮಾಡಿ",
    backToHome = "← ಮುಖಪುಟಕ್ಕೆ ಹಿಂತಿರುಗಿ",
    guardOnTitle = "ರಕ್ಷಣೆ ಆನ್ ಆಗಿದೆ",
    guardOnSub = "ಕರೆಗಳಲ್ಲಿ ವಂಚನೆಗಳನ್ನು ಪರಿಶೀಲಿಸಲು ಸಿದ್ಧ",
    guardOffTitle = "ರಕ್ಷಣೆ ಆಫ್ ಆಗಿದೆ",
    guardOffSub = "ವಂಚನೆ ಕರೆ ರಕ್ಷಣೆ ವಿರಾಮಗೊಳಿಸಲಾಗಿದೆ",
    guardTurnOnBtn = "ರಕ್ಷಣೆ ಆನ್ ಮಾಡಿ",
    startDemoCall = "ಡೆಮೊ ಕರೆ ಪ್ರಾರಂಭಿಸಿ",
    liveMicMode = "ಲೈವ್ ಮೈಕ್ ಮೋಡ್",
    voiceCommandsBtn = "ಧ್ವನಿ ಆಜ್ಞೆಗಳು",
    voiceCommandsListening = "ಕೇಳುತ್ತಿದ್ದೇನೆ... ಆಜ್ಞೆ ಹೇಳಿ",
    voiceCommandsList =
      "ಹೇಳಿ: \"ಡಿಜಿಟಲ್ ಅರೆಸ್ಟ್\", \"ಬ್ಯಾಂಕ್ ಕರೆ\", \"ಕೊರಿಯರ್\", \"ಕುಟುಂಬದ ಕರೆ\", \"ಫೋನ್ ಕಟ್ ಮಾಡು\", ಅಥವಾ \"ಈ ಕರೆ ನಿಜವೇ\".",
    seeVoiceCommandsBtn = "ಎಲ್ಲಾ ಧ್ವನಿ ಆಜ್ಞೆಗಳು",
    voiceModalTitle = "ಧ್ವನಿ ಆಜ್ಞೆಗಳು",
    voiceModalSubtitle = "ಮುಖಪುಟದಲ್ಲಿ \"ಧ್ವನಿ ಆಜ್ಞೆಗಳು\" ಒತ್ತಿ ಅಥವಾ ಕರೆಯಲ್ಲಿ ಮಾತನಾಡಿ:",
    voiceModalSpeakBtn = "ಆಜ್ಞೆ ಹೇಳಿ",
    voiceModalCloseBtn = "ಮುಚ್ಚಿ",
    voiceModalWhenAnytime = "ಮುಖಪುಟದಲ್ಲಿ ಬಳಸಿ",
    voiceModalWhenInCall = "ಕರೆಯ ಸಮಯದಲ್ಲಿ ಬಳಸಿ",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"ಡಿಜಿಟಲ್ ಅರೆಸ್ಟ್\"",
          description = "ಡೆಮೊ A: ನಕಲಿ ಸಿಬಿಐ ಸೈಬರ್ ಸೆಲ್ ಬೆದರಿಕೆ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"ಬ್ಯಾಂಕ್ ಕರೆ\" ಅಥವಾ \"ಬ್ಯಾಂಕ್ ಕೆವೈಸಿ\"",
          description = "ಡೆಮೊ B: ಖಾತೆ ಬ್ಲಾಕ್ & ರಿಮೋಟ್ ಆ್ಯಪ್ ವಂಚನೆ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"ಕೊರಿಯರ್\"",
          description = "ಡೆಮೊ C: ಕಸ್ಟಮ್ಸ್ ಪಾರ್ಸೆಲ್ & ಯುಪಿಐ ದಂಡ ವಂಚನೆ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"ಕುಟುಂಬದ ಕರೆ\"",
          description = "ಡೆಮೊ D: ಮಗನೊಂದಿಗೆ ಸುರಕ್ಷಿತ ಮಾತುಕತೆ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"ಈ ಕರೆ ನಿಜವೇ?\"",
          description = "ಪ್ರಸ್ತುತ ಕರೆಯ ಅಪಾಯದ ಸ್ಥಿತಿಯನ್ನು ಗಟ್ಟಿಯಾಗಿ ಹೇಳುತ್ತದೆ",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"ಫೋನ್ ಕಟ್ ಮಾಡು\" ಅಥವಾ \"ಕರೆ ನಿಲ್ಲಿಸು\"",
          description = "ಕರೆಯನ್ನು ಮುಗಿಸಿ ಸಾರಾಂಶವನ್ನು ತೆರೆಯುತ್ತದೆ",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ಆಡಿಯೋ ನಿಮ್ಮ ಫೋನಿನಲ್ಲೇ ಇರುತ್ತದೆ. ಏನನ್ನೂ ಸಂಗ್ರಹಿಸಲಾಗುವುದಿಲ್ಲ.",
    prototypeNote = "ಮಾದರಿ: ನಿಜವಾದ ಫೋನಿನಲ್ಲಿ ಇದು ಕರೆಗಳ ಸಮಯದಲ್ಲಿ ನೇರವಾಗಿ ಕಾರ್ಯನಿರ್ವಹಿಸುತ್ತದೆ.",
    chooseDemoTitle = "ಡೆಮೊ ಕರೆ ಆಯ್ಕೆಮಾಡಿ",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("ಡಿಜಿಟಲ್ ಅರೆಸ್ಟ್", "ನಕಲಿ ಸಿಬಿಐ ಸೈಬರ್ ಸೆಲ್ ಬೆದರಿಕೆ"),
        ScenarioId.B to ScenarioCopy("ಬ್ಯಾಂಕ್ ಕೆವೈಸಿ", "ಖಾತೆ ಬ್ಲಾಕ್ & ಆ್ಯಪ್ ವಂಚನೆ"),
        ScenarioId.C to ScenarioCopy("ಕೊರಿಯರ್ ದಂಡ", "ಕಸ್ಟಮ್ಸ್ ಪಾರ್ಸೆಲ್ & ಯುಪಿಐ ಬೇಡಿಕೆ"),
        ScenarioId.D to ScenarioCopy("ಕುಟುಂಬದ ಕರೆ (ಸುರಕ್ಷಿತ)", "ಮಗನೊಂದಿಗೆ ಸಾಮಾನ್ಯ ಮಾತುಕತೆ"),
      ),
    liveCallDemoTitle = "ಡೆಮೊ ಕರೆ",
    liveCallMicTitle = "ಲೈವ್ ಮೈಕ್ ಮೋಡ್",
    listeningLiveStatus = "ಮೈಕ್ ಕೇಳುತ್ತಿದೆ... ಕರೆ ಮಾಡುವವರಂತೆ ಮಾತನಾಡಿ.",
    pausedStatus = "ಕರೆ ಪರಿಶೀಲನೆ ವಿರಾಮಗೊಳಿಸಲಾಗಿದೆ.",
    transcriptWaiting = "ಮಾತಿಗಾಗಿ ಕಾಯುತ್ತಿದೆ...",
    manualInputLabel = "ಕರೆ ಮಾಡಿದವರು ಹೇಳಿದ್ದನ್ನು ಟೈಪ್ ಮಾಡಿ",
    manualInputPlaceholder = "ಉದಾ: ಈಗಲೇ ನಿಮ್ಮ ಓಟಿಪಿ ಹೇಳಿ",
    manualSubmitBtn = "ಪರಿಶೀಲಿಸಿ",
    pauseBtn = "ವಿರಾಮ",
    resumeBtn = "ಮುಂದುವರಿಸಿ",
    endCallBtn = "ಕರೆ ಮುಗಿಸಿ",
    isCallRealBtn = "ಈ ಕರೆ ನಿಜವೇ?",
    stressLevelHeading = "ಒತ್ತಡದ ಮಟ್ಟ",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "ಸಾಮಾನ್ಯ",
        StressLevel.ELEVATED to "ಹೆಚ್ಚಾಗಿದೆ",
        StressLevel.HIGH to "ಅಧಿಕ ಒತ್ತಡ",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "ಶಾಂತವಾದ ಮಾತಿನ ವೇಗ",
        StressReason.FAST_PACE to "ಅಸಾಮಾನ್ಯವಾಗಿ ವೇಗವಾಗಿ ಮಾತನಾಡುತ್ತಿದ್ದಾರೆ",
        StressReason.LOUD_TENSE to "ಜೋರಾದ ಅಥವಾ ಒತ್ತಡದ ಧ್ವನಿ",
        StressReason.PRESSURE_CADENCE to "ತುರ್ತು / ಒತ್ತಡದ ಸ್ವರ",
        StressReason.FAST_AND_STRESSED to "ವೇಗದ ಮಾತು & ಒತ್ತಡದ ಧ್ವನಿ",
      ),
    stressPaceWaiting = "ಧ್ವನಿಯ ವೇಗವನ್ನು ಪರಿಶೀಲಿಸುತ್ತಿದೆ...",
    stressPaceUnit = "ಪದ/ನಿಮಿ",
    stressCalmAdvice = "ಕರೆ ಮಾಡಿದವರು ಅವಸರ ಮಾಡುತ್ತಿದ್ದಾರೆ — ಗಾಬರಿಯಾಗಬೇಡಿ.",
    levels =
      mapOf(
        RiskLevel.SAFE to "ಸುರಕ್ಷಿತ",
        RiskLevel.CAREFUL to "ಎಚ್ಚರಿಕೆ",
        RiskLevel.DANGER to "ಅಪಾಯ",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "ರಹಸ್ಯ ಕೋಡ್ (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "ಹಣದ ಬೇಡಿಕೆ",
        ScamCategory.REMOTE_ACCESS to "ರಿಮೋಟ್ ಆ್ಯಪ್ ಅಪಾಯ",
        ScamCategory.SECRECY to "ರಹಸ್ಯವಾಗಿಡಲು ಒತ್ತಡ",
        ScamCategory.URGENCY to "ಅವಸರ / ಭಯ",
        ScamCategory.FAKE_AUTHORITY to "ನಕಲಿ ಅಧಿಕಾರಿ",
      ),
    carefulTitle = "ಎಚ್ಚರಿಕೆ!",
    carefulBody = "ಎಚ್ಚರಿಕೆ. ಈ ಕರೆಯಲ್ಲಿ ವಂಚನೆಯ ಲಕ್ಷಣಗಳಿವೆ. ಯಾವುದೇ ಕೋಡ್ ಹಂಚಿಕೊಳ್ಳಬೇಡಿ.",
    dangerTitle = "ಅಪಾಯ — ವಂಚನೆ ಎಚ್ಚರಿಕೆ!",
    dangerBody =
      "ನಿಲ್ಲಿಸಿ. ಇದು ವಂಚನೆ ಎನಿಸುತ್ತಿದೆ. ಓಟಿಪಿ ಹೇಳಬೇಡಿ. ಹಣ ಕಳುಹಿಸಬೇಡಿ. ಈಗಲೇ ಫೋನ್ ಕಟ್ ಮಾಡಿ.",
    hangUpBtn = "ಫೋನ್ ಕಟ್ ಮಾಡಿ",
    callHelpline1930Btn = "ಸೈಬರ್ ಕ್ರೈಮ್ ಸಹಾಯವಾಣಿ (1930) ಗೆ ಕರೆ ಮಾಡಿ",
    knowCallerBtn = "ನನಗೆ ಇವರು ಗೊತ್ತು",
    familyAlertBadge = "ಕುಟುಂಬಕ್ಕೆ ಎಚ್ಚರಿಕೆ ಕಳುಹಿಸಲಾಗಿದೆ",
    familyAlertText =
      "ರೋಹನ್‌ಗೆ ಸಂದೇಶ: ನಿಮ್ಮ ತಾಯಿ ವಂಚನೆ ಕರೆಯಲ್ಲಿರಬಹುದು. ದಯವಿಟ್ಟು ತಕ್ಷಣ ಕರೆ ಮಾಡಿ.",
    familyAlertDismiss = "ಸರಿ",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "ಇದುವರೆಗೆ ವಂಚನೆಯ ಲಕ್ಷಣ ಕಂಡಿಲ್ಲ, ಆದರೆ ಓಟಿಪಿ ಯಾರಿಗೂ ಹೇಳಬೇಡಿ.",
        RiskLevel.CAREFUL to "ಎಚ್ಚರಿಕೆ. ಈ ಕರೆಯಲ್ಲಿ ಕೆಲವು ವಂಚನೆ ಲಕ್ಷಣಗಳಿವೆ.",
        RiskLevel.DANGER to "ಇದು ವಂಚನೆಯಂತೆ ಕಾಣುತ್ತಿದೆ. ಈಗಲೇ ಫೋನ್ ಕಟ್ ಮಾಡಿ.",
      ),
    summaryTitle = "ಕರೆ ಸಾರಾಂಶ",
    readAloudBtn = "ಗಟ್ಟಿಯಾಗಿ ಓದಿ",
    signalsHeading = "ಪತ್ತೆಯಾದ ಲಕ್ಷಣಗಳು",
    noSignalsText = "ಈ ಕರೆಯಲ್ಲಿ ವಂಚನೆಯ ಲಕ್ಷಣಗಳು ಕಂಡುಬಂದಿಲ್ಲ.",
    phrasesLabel = "ಸಂಶಯಾಸ್ಪದ ಪದಗಳು: ",
    tipsHeading = "3 ಸುರಕ್ಷತಾ ನಿಯಮಗಳು",
    tips =
      listOf(
        "ನಿಮ್ಮ OTP, PIN, CVV ಅಥವಾ ಪಾಸ್‌ವರ್ಡ್ ಯಾರೊಂದಿಗೂ ಹಂಚಿಕೊಳ್ಳಬೇಡಿ.",
        "ಪೊಲೀಸ್, ಸಿಬಿಐ, ಕಸ್ಟಮ್ಸ್ ಅಥವಾ ಬ್ಯಾಂಕುಗಳು ಕರೆಯಲ್ಲಿ ಹಣ ಕೇಳುವುದಿಲ್ಲ.",
        "ಭಯ ಅಥವಾ ಒತ್ತಡವಾದರೆ ಫೋನ್ ಕಟ್ ಮಾಡಿ 1930ಕ್ಕೆ ಕರೆ ಮಾಡಿ.",
      ),
    recentCallsHeading = "ಇತ್ತೀಚಿನ ಕರೆಗಳು",
    noRecentCalls = "ಇನ್ನೂ ಯಾವುದೇ ಕರೆಗಳಿಲ್ಲ.",
    filterAll = "ಎಲ್ಲಾ",
    noFilteredCalls = "ಈ ವರ್ಗದಲ್ಲಿ ಕರೆಗಳಿಲ್ಲ.",
    statsHeading = "ಕಳೆದ 30 ದಿನಗಳ ಸಾರಾಂಶ",
    totalCallsLabel = "ಒಟ್ಟು ಕರೆಗಳು",
    noStatsCalls = "ಕಳೆದ 30 ದಿನಗಳಲ್ಲಿ ಯಾವುದೇ ಕರೆ ದಾಖಲಾಗಿಲ್ಲ.",
    themeLight = "ಲೈಟ್",
    themeDark = "ಡಾರ್ಕ್",
    micDenied =
      "ಮೈಕ್ ಅನುಮತಿ ನಿರಾಕರಿಸಲಾಗಿದೆ. ಕೆಳಗೆ ಟೈಪ್ ಮಾಡಬಹುದು ಅಥವಾ ಡೆಮೊ ಕರೆ ನಡೆಸಬಹುದು.",
    micUnsupported =
      "ಈ ಸಾಧನದಲ್ಲಿ ಧ್ವನಿ ಗುರುತಿಸುವಿಕೆ ಲಭ್ಯವಿಲ್ಲ. ಕೆಳಗೆ ಟೈಪ್ ಮಾಡಿ ಪರಿಶೀಲಿಸಿ.",
    unclearSpeech = "ಕ್ಷಮಿಸಿ, ಸ್ಪಷ್ಟವಾಗಿ ಕೇಳಿಸಲಿಲ್ಲ. ದಯವಿಟ್ಟು ಮತ್ತೆ ಹೇಳಿ.",
    noActiveCall = "ಪ್ರಸ್ತುತ ಯಾವುದೇ ಕರೆ ಸಕ್ರಿಯವಾಗಿಲ್ಲ.",
    voiceFallbackNotice =
      "ಈ ಸಾಧನದಲ್ಲಿ ಕನ್ನಡ ಧ್ವನಿ ಲಭ್ಯವಿಲ್ಲ — ಇಂಗ್ಲಿಷ್ ಧ್ವನಿಯನ್ನು ಬಳಸಲಾಗುತ್ತಿದೆ.",
    heardCommandPrefix = "ಕೇಳಿದ್ದು: ",
    transcribeAudioBtn = "ಆಡಿಯೋ ಲಿಪ್ಯಂತರ",
    transcribeTitle = "ಆಡಿಯೋ ಲಿಪ್ಯಂತರ",
    transcribeSubtitle = "ಮೈಕ್‌ನಿಂದ ಧ್ವನಿಯನ್ನು ರೆಕಾರ್ಡ್ ಮಾಡಿ ಪಠ್ಯವಾಗಿ ಪರಿವರ್ತಿಸಿ.",
    transcribeModelBadge = "ಮಾದರಿ: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "ಲೈವ್ Gemini AI ಆಡಿಯೋ ಲಿಪ್ಯಂತರಕ್ಕೆ Firebase ಅಗತ್ಯವಿದೆ. ಕೆಳಗೆ ಮಾದರಿ ತೋರಿಸಲಾಗಿದೆ.",
    transcribeStartBtn = "ರೆಕಾರ್ಡಿಂಗ್ ಪ್ರಾರಂಭಿಸಿ",
    transcribeStopBtn = "ನಿಲ್ಲಿಸಿ & ಲಿಪ್ಯಂತರ ಮಾಡಿ",
    transcribeClearBtn = "ತೆರವುಗೊಳಿಸಿ",
    transcribeRecordingStatus = "ಮೈಕ್‌ನಿಂದ ರೆಕಾರ್ಡ್ ಆಗುತ್ತಿದೆ... ಸ್ಪಷ್ಟವಾಗಿ ಮಾತನಾಡಿ.",
    transcribeLoadingStatus = "gemini-3.5-transcribe ಮೂಲಕ ಲಿಪ್ಯಂತರವಾಗುತ್ತಿದೆ...",
    transcribeIdleHint = "ಪ್ರಾರಂಭಿಸಲು \"ರೆಕಾರ್ಡಿಂಗ್ ಪ್ರಾರಂಭಿಸಿ\" ಒತ್ತಿ.",
    transcribeResultHeading = "ಲಿಪ್ಯಂತರ ಫಲಿತಾಂಶ",
    transcribeSampleNotice = "ಮಾದರಿ ಉತ್ತರ — ಲೈವ್ Gemini AI ಗಾಗಿ Firebase ಆನ್ ಮಾಡಿ.",
    transcribeEmptyAudioError = "ಧ್ವನಿ ರೆಕಾರ್ಡ್ ಆಗಲಿಲ್ಲ. ಕನಿಷ್ಠ 1 ಸೆಕೆಂಡ್ ಮಾತನಾಡಿ.",
    transcribeRecorderError = "ಈ ಸಾಧನದಲ್ಲಿ ಮೈಕ್ ರೆಕಾರ್ಡರ್ ಪ್ರಾರಂಭಿಸಲು ಸಾಧ್ಯವಾಗಲಿಲ್ಲ.",
    transcribeScamCheckLabel = "ಪಠ್ಯದಲ್ಲಿ ವಂಚನೆ ಪರಿಶೀಲನೆ:",
    emergencySosBtn = "ತುರ್ತು SOS",
    emergencySosSmsSub = "%s ಗೆ ತಕ್ಷಣ SMS ಕಳುಹಿಸಿ",
    emergencySosCallSub = "%s ಗೆ ಈಗಲೇ ಕರೆ ಮಾಡಿ",
    sosCardTitle = "ತುರ್ತು SOS ಸಂಪರ್ಕ",
    sosEditBtn = "ತಿದ್ದು",
    sosDialogTitle = "ತುರ್ತು SOS ಸೆಟ್ಟಿಂಗ್‌ಗಳು",
    sosNameLabel = "ಹೆಸರು",
    sosPhoneLabel = "ಫೋನ್ ಸಂಖ್ಯೆ",
    sosActionLabel = "SOS ಕ್ರಿಯೆ",
    sosActionSms = "SOS SMS ಕಳುಹಿಸಿ",
    sosActionCall = "ಕರೆ ಮಾಡಿ",
    sosSaveBtn = "ಉಳಿಸಿ",
    sosCancelBtn = "ರದ್ದು",
    sosTriggeredSms = "%s (%s) ಗೆ ತುರ್ತು SOS SMS ಸಿದ್ಧವಾಗಿದೆ.",
    sosTriggeredCall = "%s (%s) ಗೆ ತುರ್ತು ಕರೆ ತೆರೆಯಲಾಗುತ್ತಿದೆ...",
    sosNoAppFallback = "%s (%s) ಗೆ SOS ಸಿದ್ಧವಾಗಿದೆ. SMS ಅಥವಾ ಫೋನ್ ಆ್ಯಪ್ ಲಭ್ಯವಿಲ್ಲ.",
    sosMessageTemplate =
      "TrustCall SOS: ಕರೆಯಲ್ಲಿ ನನಗೆ ಅಸುರಕ್ಷಿತ ಎನಿಸುತ್ತಿದೆ (ಸ್ಥಿತಿ: %s, %d/100). ದಯವಿಟ್ಟು ತಕ್ಷಣ ಕರೆ ಮಾಡಿ!",
    sosInvalidPhoneError = "ದಯವಿಟ್ಟು ಸರಿಯಾದ ಫೋನ್ ಸಂಖ್ಯೆ ನಮೂದಿಸಿ.",
    transcriptHeading = "ಲೈವ್ ಸಂಭಾಷಣೆ",
    privacyModeBtn = "ಗೌಪ್ಯತೆ ಮೋಡ್",
    privacyModeOn = "ಗೌಪ್ಯತೆ: ಆನ್",
    privacyModeOff = "ಗೌಪ್ಯತೆ: ಆಫ್",
    privacyTapToReveal = "ಗೌಪ್ಯತೆಗಾಗಿ ಮರೆಮಾಡಲಾಗಿದೆ. ನೋಡಲು ಟ್ಯಾಪ್ ಮಾಡಿ",
    privacyHideAgain = "ಮತ್ತೆ ಮರೆಮಾಡಿ",
  )

val mlDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "നമസ്കാരം, ഞാൻ സിബിഐ സൈബർ സെല്ലിൽ നിന്നാണ് വിളിക്കുന്നത്.",
        "നിങ്ങളുടെ പേരിലുള്ള പാഴ്സലിൽ നിയമവിരുദ്ധ സാധനങ്ങൾ ഉണ്ട്. നിങ്ങൾ ഡിജിറ്റൽ അറസ്റ്റിലാണ്.",
        "ഫോൺ കട്ട് ചെയ്യരുത്, കുടുംബാംഗങ്ങളോട് പോലും ആരോടും പറയരുത്.",
        "ഉടൻ തന്നെ സുരക്ഷിത അക്കൗണ്ടിലേക്ക് പണം ട്രാൻസ്ഫർ ചെയ്യുക.",
        "ഇപ്പോൾ വന്ന ഒടിപി പറയൂ. ഇത് അവസാന മുന്നറിയിപ്പാണ്.",
      ),
    ScenarioId.B to
      listOf(
        "ഞാൻ ഹെഡ് ഓഫീസിൽ നിന്ന് ബാങ്ക് ഉദ്യോഗസ്ഥനാണ് വിളിക്കുന്നത്.",
        "നിങ്ങളുടെ കെവൈസി കാലാവധി കഴിഞ്ഞു, ഇന്നുതന്നെ അക്കൗണ്ട് ബ്ലോക്ക് ആകും.",
        "സഹായിക്കാനായി ഈ ക്വിക്ക് സപ്പോർട്ട് ആപ്പ് ഡൗൺലോഡ് ചെയ്യൂ.",
        "ഇപ്പോൾ നിങ്ങളുടെ ഒടിപിയും കാർഡ് പിന്നും പറയൂ.",
      ),
    ScenarioId.C to
      listOf(
        "ഇത് കൊറിയർ കമ്പനിയിൽ നിന്നാണ്. നിങ്ങളുടെ പാഴ്സൽ കസ്റ്റംസിൽ കുടുങ്ങിയിരിക്കുന്നു.",
        "ഇപ്പോൾ തന്നെ യുപിഐ വഴി 4,500 രൂപ പിഴ അടക്കണം.",
        "ഈ നമ്പറിലേക്ക് പണം അയക്കുക, ആരോടും പറയരുത്.",
      ),
    ScenarioId.D to
      listOf(
        "ഹലോ അമ്മേ, സുഖമാണോ?",
        "ഞാൻ ഞായറാഴ്ച വീട്ടിൽ വരും. രാത്രി ഭക്ഷണത്തിന് എന്താണ് ഉണ്ടാക്കേണ്ടത്?",
        "കടയിൽ നിന്ന് കുറച്ച് മധുരം വാങ്ങണേ. ശ്രദ്ധിക്കൂ, ബൈ.",
      ),
  )

val knDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "ನಮಸ್ಕಾರ, ನಾನು ಸಿಬಿಐ ಸೈಬರ್ ಸೆಲ್‌ನಿಂದ ಮಾತನಾಡುತ್ತಿದ್ದೇನೆ.",
        "ನಿಮ್ಮ ಹೆಸರಿನ ಪಾರ್ಸೆಲ್‌ನಲ್ಲಿ ಅಕ್ರಮ ವಸ್ತುಗಳಿವೆ. ನೀವು ಡಿಜಿಟಲ್ ಅರೆಸ್ಟ್‌ನಲ್ಲಿದ್ದೀರಿ.",
        "ಕರೆ ಕಟ್ ಮಾಡಬೇಡಿ ಮತ್ತು ಕುಟುಂಬಕ್ಕೂ ಯಾರಿಗೂ ಹೇಳಬೇಡಿ.",
        "ತಕ್ಷಣವೇ ಸುರಕ್ಷಿತ ಖಾತೆಗೆ ಹಣ ಟ್ರಾನ್ಸ್‌ಫರ್ ಮಾಡಿ.",
        "ಈಗ ಬಂದ ಓಟಿಪಿ ಹೇಳಿ. ಇದು ಕೊನೆಯ ಎಚ್ಚರಿಕೆ.",
      ),
    ScenarioId.B to
      listOf(
        "ನಾನು ಮುಖ್ಯ ಕಚೇರಿಯಿಂದ ಬ್ಯಾಂಕ್ ಅಧಿಕಾರಿ ಮಾತನಾಡುತ್ತಿದ್ದೇನೆ.",
        "ನಿಮ್ಮ ಕೆವೈಸಿ ಮುಗಿದಿದೆ, ಇಂದೇ ನಿಮ್ಮ ಖಾತೆ ಬ್ಲಾಕ್ ಆಗುತ್ತದೆ.",
        "ಸಹಾಯ ಮಾಡಲು ಈ ಕ್ವಿಕ್ ಸಪೋರ್ಟ್ ಆ್ಯಪ್ ಡೌನ್‌ಲೋಡ್ ಮಾಡಿ.",
        "ಈಗ ನಿಮ್ಮ ಓಟಿಪಿ ಮತ್ತು ಕಾರ್ಡ್ ಪಿನ್ ಹೇಳಿ.",
      ),
    ScenarioId.C to
      listOf(
        "ಇದು ಕೊರಿಯರ್ ಕಂಪನಿಯ ಕರೆ. ನಿಮ್ಮ ಪಾರ್ಸೆಲ್ ಕಸ್ಟಮ್ಸ್‌ನಲ್ಲಿ ಸಿಲುಕಿದೆ.",
        "ನೀವು ಈಗಲೇ ಯುಪಿಐ ಮೂಲಕ 4,500 ರೂಪಾಯಿ ದಂಡ ಕಟ್ಟಬೇಕು.",
        "ಈ ನಂಬರ್‌ಗೆ ಹಣ ಕಳುಹಿಸಿ ಮತ್ತು ಯಾರಿಗೂ ಹೇಳಬೇಡಿ.",
      ),
    ScenarioId.D to
      listOf(
        "ಹಲೋ ಅಮ್ಮಾ, ಹೇಗಿದ್ದೀಯಾ?",
        "ನಾನು ಭಾನುವಾರ ಮನೆಗೆ ಬರುತ್ತೇನೆ. ರಾತ್ರಿ ಊಟಕ್ಕೆ ಏನು ಮಾಡೋಣ?",
        "ಅಂಗಡಿಯಿಂದ ಸಿಹಿ ತೆಗೆದುಕೊಂಡು ಬಾ. ಹುಷಾರು, ಬೈ.",
      ),
  )

val mlKnStringsByLang: Map<AppLang, AppStrings> = mapOf(AppLang.ML to mlStrings, AppLang.KN to knStrings)
val mlKnScriptsByLang: Map<AppLang, Map<ScenarioId, List<String>>> =
  mapOf(AppLang.ML to mlDemoScripts, AppLang.KN to knDemoScripts)
