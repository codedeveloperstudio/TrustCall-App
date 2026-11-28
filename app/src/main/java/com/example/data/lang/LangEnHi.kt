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

val enStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "Language",
    chooseLanguageTitle = "Choose Language",
    backToHome = "← Back to Home",
    guardOnTitle = "Guard is ON",
    guardOnSub = "Ready to check calls for scams",
    guardOffTitle = "Guard is OFF",
    guardOffSub = "Scam call protection is paused",
    guardTurnOnBtn = "Turn Guard ON",
    startDemoCall = "Start Demo Call",
    liveMicMode = "Live Mic Mode",
    voiceCommandsBtn = "Voice commands",
    voiceCommandsListening = "Listening... Say a command",
    voiceCommandsList =
      "Say: \"start digital arrest\", \"start bank call\", \"start courier\", \"family call\", \"hang up\", or \"is this call real\".",
    seeVoiceCommandsBtn = "See all voice commands",
    voiceModalTitle = "Supported Voice Commands",
    voiceModalSubtitle = "Tap \"Voice commands\" on Home or speak during a call:",
    voiceModalSpeakBtn = "Speak a Command",
    voiceModalCloseBtn = "Close",
    voiceModalWhenAnytime = "Use on Home",
    voiceModalWhenInCall = "Use during a call",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"Start digital arrest\"",
          description = "Starts Demo A: Fake CBI cyber cell threat",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"Start bank call\" or \"Bank KYC\"",
          description = "Starts Demo B: Account block & remote app scam",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"Start courier\"",
          description = "Starts Demo C: Customs parcel & UPI fine scam",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"Family call\"",
          description = "Starts Demo D: Safe chat with your son",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"Is this call real?\"",
          description = "Speaks the current call risk verdict aloud",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"Hang up\" or \"End call\"",
          description = "Ends the active call and opens the summary",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "Audio stays on your phone. Nothing is stored or uploaded.",
    prototypeNote = "Prototype: on a real phone this would run on-device during calls.",
    chooseDemoTitle = "Choose a Demo Call",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("Digital Arrest", "Fake CBI cyber cell threat"),
        ScenarioId.B to ScenarioCopy("Bank KYC", "Account block & remote app trap"),
        ScenarioId.C to ScenarioCopy("Courier Fine", "Customs parcel & UPI demand"),
        ScenarioId.D to ScenarioCopy("Family Call (safe)", "Normal chat with your son"),
      ),
    liveCallDemoTitle = "Demo Call",
    liveCallMicTitle = "Live Mic Mode",
    listeningLiveStatus = "Listening to microphone... Speak as the caller.",
    pausedStatus = "Call monitoring paused.",
    transcriptWaiting = "Waiting for speech...",
    manualInputLabel = "Type what the caller said",
    manualInputPlaceholder = "e.g. Tell me your OTP right now",
    manualSubmitBtn = "Check Line",
    pauseBtn = "Pause",
    resumeBtn = "Resume",
    endCallBtn = "End call",
    isCallRealBtn = "Is this call real?",
    stressLevelHeading = "Stress Level",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "Normal",
        StressLevel.ELEVATED to "Elevated",
        StressLevel.HIGH to "High Stress",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "Calm speaking pace",
        StressReason.FAST_PACE to "Speaking abnormally fast",
        StressReason.LOUD_TENSE to "Loud or tense voice detected",
        StressReason.PRESSURE_CADENCE to "Urgent / pressured tone",
        StressReason.FAST_AND_STRESSED to "Fast pace & stressed tone",
      ),
    stressPaceWaiting = "Listening to voice pace...",
    stressPaceUnit = "WPM",
    stressCalmAdvice = "Caller sounds rushed or pressured — take your time.",
    levels =
      mapOf(
        RiskLevel.SAFE to "Safe",
        RiskLevel.CAREFUL to "Careful",
        RiskLevel.DANGER to "Danger",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "Secret Code (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "Money Request",
        ScamCategory.REMOTE_ACCESS to "Remote Access App",
        ScamCategory.SECRECY to "Secrecy Pressure",
        ScamCategory.URGENCY to "Urgency / Fear",
        ScamCategory.FAKE_AUTHORITY to "Fake Authority",
      ),
    carefulTitle = "BE CAREFUL!",
    carefulBody = "Be careful. This call has scam signs. Do not share any code.",
    dangerTitle = "DANGER — SCAM ALERT!",
    dangerBody =
      "Stop. This sounds like a scam. Do not share your OTP. Do not send money. Hang up now.",
    hangUpBtn = "Hang up",
    callHelpline1930Btn = "Call Cyber Crime Helpline (1930)",
    knowCallerBtn = "I know this caller",
    familyAlertBadge = "Family Alert Sent",
    familyAlertText =
      "To Rohan: Your mother may be on a scam call. Please call her now. Alert sent.",
    familyAlertDismiss = "OK",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "I do not see scam signs so far, but never share your OTP.",
        RiskLevel.CAREFUL to "Be careful. This call has some scam signs.",
        RiskLevel.DANGER to "This looks like a scam. Hang up now.",
      ),
    summaryTitle = "Call Summary",
    readAloudBtn = "Read aloud",
    signalsHeading = "Caught Signals",
    noSignalsText = "No scam signals were detected in this call.",
    phrasesLabel = "Trigger words: ",
    tipsHeading = "3 Golden Safety Rules",
    tips =
      listOf(
        "Never share your OTP, PIN, CVV, or password with anyone.",
        "Police, CBI, customs, and banks never ask for money on a call.",
        "If pressured or scared, hang up and call helpline 1930.",
      ),
    recentCallsHeading = "Recent Calls",
    noRecentCalls = "No completed calls yet.",
    filterAll = "All",
    noFilteredCalls = "No matching calls for this risk level.",
    statsHeading = "Last 30 Days Summary",
    totalCallsLabel = "Total Calls",
    noStatsCalls = "No calls recorded in the last 30 days yet.",
    themeLight = "Light",
    themeDark = "Dark",
    micDenied =
      "Microphone permission was denied. You can still type what the caller said below or run a Demo Call.",
    micUnsupported =
      "Voice recognition is not available on this device. You can type what the caller said below or run a Demo Call.",
    unclearSpeech = "Sorry, I did not catch that. Please say it again.",
    noActiveCall = "No call is active right now.",
    voiceFallbackNotice =
      "Selected voice is not available on this device — using English voice.",
    heardCommandPrefix = "Heard: ",
    transcribeAudioBtn = "Transcribe Audio",
    transcribeTitle = "Transcribe Audio",
    transcribeSubtitle = "Record speech from your microphone and convert it to text.",
    transcribeModelBadge = "Model: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "Firebase is required for live Gemini AI audio transcription. Placeholder sample output is shown below.",
    transcribeStartBtn = "Start Recording",
    transcribeStopBtn = "Stop & Transcribe",
    transcribeClearBtn = "Clear",
    transcribeRecordingStatus = "Recording from microphone... Speak clearly.",
    transcribeLoadingStatus = "Transcribing audio with gemini-3.5-transcribe...",
    transcribeIdleHint = "Tap \"Start Recording\" to record audio from your microphone.",
    transcribeResultHeading = "Transcription Result",
    transcribeSampleNotice = "Sample placeholder response — enable Firebase to connect live Gemini AI.",
    transcribeEmptyAudioError = "No audio was captured. Please hold and speak for at least 1 second.",
    transcribeRecorderError = "Could not start the microphone recorder on this device.",
    transcribeScamCheckLabel = "Scam check on transcript:",
    emergencySosBtn = "Emergency SOS",
    emergencySosSmsSub = "SMS alert to %s",
    emergencySosCallSub = "Call %s now",
    sosCardTitle = "Emergency SOS Contact",
    sosEditBtn = "Edit",
    sosDialogTitle = "Emergency SOS Settings",
    sosNameLabel = "Contact Name",
    sosPhoneLabel = "Phone Number",
    sosActionLabel = "SOS Action",
    sosActionSms = "Send SOS SMS",
    sosActionCall = "Call Contact",
    sosSaveBtn = "Save Contact",
    sosCancelBtn = "Cancel",
    sosTriggeredSms = "Emergency SOS SMS prepared for %s (%s).",
    sosTriggeredCall = "Opening emergency call to %s (%s)...",
    sosNoAppFallback = "SOS alert ready for %s (%s). No SMS or phone app is available on this device.",
    sosMessageTemplate =
      "SOS from TrustCall: I feel unsafe on a call right now (Risk: %s, %d/100). Please call me immediately!",
    sosInvalidPhoneError = "Please enter a valid emergency phone number.",
    transcriptHeading = "Live Transcript",
    privacyModeBtn = "Privacy Mode",
    privacyModeOn = "Privacy Mode: ON",
    privacyModeOff = "Privacy Mode: OFF",
    privacyTapToReveal = "Transcript blurred for privacy. Tap to reveal",
    privacyHideAgain = "Blur again",
  )

val hiStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "भाषा",
    chooseLanguageTitle = "भाषा चुनें",
    backToHome = "← होम पर जाएँ",
    guardOnTitle = "सुरक्षा चालू है",
    guardOnSub = "कॉल में ठगी की जांच के लिए तैयार",
    guardOffTitle = "सुरक्षा बंद है",
    guardOffSub = "ठगी कॉल सुरक्षा रुकी हुई है",
    guardTurnOnBtn = "सुरक्षा चालू करें",
    startDemoCall = "डेमो कॉल शुरू करें",
    liveMicMode = "लाइव माइक मोड",
    voiceCommandsBtn = "बोलकर चलाएँ",
    voiceCommandsListening = "सुन रहा हूँ... कमांड बोलिए",
    voiceCommandsList =
      "बोलें: \"डिजिटल अरेस्ट\", \"बैंक कॉल\", \"कूरियर\", \"फैमिली कॉल\", \"फ़ोन काट दो\", या \"क्या यह कॉल सही है\"।",
    seeVoiceCommandsBtn = "सभी वॉइस कमांड देखें",
    voiceModalTitle = "सभी वॉइस कमांड",
    voiceModalSubtitle = "होम पर \"बोलकर चलाएँ\" दबाएँ या कॉल के दौरान बोलें:",
    voiceModalSpeakBtn = "माइक से बोलें",
    voiceModalCloseBtn = "बंद करें",
    voiceModalWhenAnytime = "होम पर बोलें",
    voiceModalWhenInCall = "कॉल के दौरान बोलें",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"डिजिटल अरेस्ट\"",
          description = "डेमो A: नकली सीबीआई धमकी कॉल शुरू करता है",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"बैंक कॉल\" या \"बैंक केवाईसी\"",
          description = "डेमो B: खाता बंद होने व ऐप डाउनलोड का जाल",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"कूरियर\"",
          description = "डेमो C: कस्टम पार्सल व यूपीआई जुर्माना कॉल",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"फैमिली कॉल\"",
          description = "डेमो D: बेटे के साथ सुरक्षित पारिवारिक कॉल",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"क्या यह कॉल सही है?\"",
          description = "कॉल के दौरान तुरंत सुरक्षा स्थिति बोलकर बताता है",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"फ़ोन काट दो\" या \"कॉल काट दो\"",
          description = "चालू कॉल बंद करके सारांश स्क्रीन खोलता है",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ऑडियो आपके फ़ोन में ही रहता है। कुछ भी सेव या अपलोड नहीं होता।",
    prototypeNote = "प्रोटोटाइप: असली फ़ोन में यह कॉल के दौरान सीधे फ़ोन पर चलेगा।",
    chooseDemoTitle = "डेमो कॉल चुनें",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("डिजिटल अरेस्ट", "नकली सीबीआई साइबर सेल की धमकी"),
        ScenarioId.B to ScenarioCopy("बैंक केवाईसी", "खाता बंद होने और ऐप डाउनलोड का जाल"),
        ScenarioId.C to ScenarioCopy("कूरियर जुर्माना", "कस्टम पार्सल और यूपीआई की मांग"),
        ScenarioId.D to ScenarioCopy("परिवार की कॉल (सुरक्षित)", "बेटे के साथ सामान्य बातचीत"),
      ),
    liveCallDemoTitle = "डेमो कॉल",
    liveCallMicTitle = "लाइव माइक मोड",
    listeningLiveStatus = "माइक सुन रहा है... कॉलर की तरह बोलें।",
    pausedStatus = "कॉल जांच रोकी गई है।",
    transcriptWaiting = "आवाज़ का इंतज़ार है...",
    manualInputLabel = "कॉलर ने जो कहा वह लिखें",
    manualInputPlaceholder = "जैसे: अभी अपना ओटीपी बताओ",
    manualSubmitBtn = "जाँचें",
    pauseBtn = "रोकें",
    resumeBtn = "जारी रखें",
    endCallBtn = "कॉल काटें",
    isCallRealBtn = "क्या यह कॉल सही है?",
    stressLevelHeading = "तनाव और गति",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "सामान्य",
        StressLevel.ELEVATED to "तेज़ / तनाव",
        StressLevel.HIGH to "बहुत तेज़ / दबाव",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "सामान्य बोलने की गति",
        StressReason.FAST_PACE to "कॉलर असामान्य रूप से तेज़ बोल रहा है",
        StressReason.LOUD_TENSE to "तेज़ आवाज़ या तनाव के संकेत",
        StressReason.PRESSURE_CADENCE to "जल्दबाज़ी और दबाव भरा लहजा",
        StressReason.FAST_AND_STRESSED to "तेज़ गति और तनावपूर्ण आवाज़",
      ),
    stressPaceWaiting = "आवाज़ की गति जाँची जा रही है...",
    stressPaceUnit = "शब्द/मिनट",
    stressCalmAdvice = "कॉलर जल्दबाज़ी या दबाव डाल रहा है — घबराएँ नहीं।",
    levels =
      mapOf(
        RiskLevel.SAFE to "सुरक्षित",
        RiskLevel.CAREFUL to "सावधान",
        RiskLevel.DANGER to "खतरा",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "गुप्त कोड (ओटीपी/पिन)",
        ScamCategory.MONEY_REQUEST to "पैसों की मांग",
        ScamCategory.REMOTE_ACCESS to "रिमोट कंट्रोल ऐप",
        ScamCategory.SECRECY to "बात छुपाने का दबाव",
        ScamCategory.URGENCY to "जल्दबाज़ी / डर",
        ScamCategory.FAKE_AUTHORITY to "नकली अधिकारी",
      ),
    carefulTitle = "सावधान!",
    carefulBody = "सावधान। इस कॉल में ठगी के संकेत हैं। कोई कोड मत बताइए।",
    dangerTitle = "खतरा — ठगी की चेतावनी!",
    dangerBody =
      "रुकिए। यह ठगी लगती है। ओटीपी मत बताइए। पैसे मत भेजिए। फ़ोन काट दीजिए।",
    hangUpBtn = "फ़ोन काटें",
    callHelpline1930Btn = "साइबर क्राइम हेल्पलाइन (1930) पर कॉल करें",
    knowCallerBtn = "मैं इस कॉलर को जानता हूँ",
    familyAlertBadge = "परिवार को अलर्ट भेजा गया",
    familyAlertText =
      "रोहन को संदेश: आपकी माँ शायद किसी ठगी की कॉल पर हैं। कृपया उन्हें अभी फ़ोन करें। अलर्ट भेज दिया गया है।",
    familyAlertDismiss = "ठीक है",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "अभी तक ठगी के संकेत नहीं दिखे हैं, लेकिन कभी अपना ओटीपी मत बताइए।",
        RiskLevel.CAREFUL to "सावधान। इस कॉल में ठगी के कुछ संकेत हैं।",
        RiskLevel.DANGER to "यह ठगी लगती है। अभी फ़ोन काट दीजिए।",
      ),
    summaryTitle = "कॉल का सारांश",
    readAloudBtn = "ज़ोर से पढ़ें",
    signalsHeading = "पकड़े गए संकेत",
    noSignalsText = "इस कॉल में ठगी का कोई संकेत नहीं मिला।",
    phrasesLabel = "संदिग्ध शब्द: ",
    tipsHeading = "सुरक्षा के 3 नियम",
    tips =
      listOf(
        "कभी भी अपना ओटीपी, पिन, सीवीवी या पासवर्ड किसी को न बताएं।",
        "पुलिस, सीबीआई, कस्टम या बैंक कभी भी कॉल पर पैसे नहीं मांगते।",
        "डर या दबाव लगे तो तुरंत फ़ोन काटें और 1930 पर कॉल करें।",
      ),
    recentCallsHeading = "पिछली कॉल",
    noRecentCalls = "अभी तक कोई कॉल दर्ज नहीं हुई है।",
    filterAll = "सभी",
    noFilteredCalls = "इस श्रेणी में कोई कॉल नहीं मिली।",
    statsHeading = "पिछले 30 दिनों का सारांश",
    totalCallsLabel = "कुल कॉल",
    noStatsCalls = "पिछले 30 दिनों में कोई कॉल दर्ज नहीं हुई है।",
    themeLight = "लाइट",
    themeDark = "डार्क",
    micDenied =
      "माइक की अनुमति नहीं मिली। आप नीचे कॉलर की बात लिख सकते हैं या डेमो कॉल चला सकते हैं।",
    micUnsupported =
      "इस डिवाइस पर वॉइस पहचान उपलब्ध नहीं है। आप नीचे लिखकर या डेमो कॉल से जांच कर सकते हैं।",
    unclearSpeech = "माफ़ कीजिए, मैं समझ नहीं पाया। कृपया फिर से बोलिए।",
    noActiveCall = "अभी कोई कॉल चालू नहीं है।",
    voiceFallbackNotice =
      "इस डिवाइस पर हिंदी आवाज़ उपलब्ध नहीं है — अंग्रेज़ी आवाज़ का उपयोग हो रहा है।",
    heardCommandPrefix = "सुना गया: ",
    transcribeAudioBtn = "ऑडियो लिखें (Transcribe)",
    transcribeTitle = "ऑडियो ट्रांसक्रिप्शन",
    transcribeSubtitle = "माइक से आवाज़ रिकॉर्ड करें और उसे शब्दों में बदलें।",
    transcribeModelBadge = "मॉडल: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "लाइव Gemini AI ऑडियो ट्रांसक्रिप्शन के लिए Firebase ज़रूरी है। अभी नीचे नमूना उत्तर दिखाया जा रहा है।",
    transcribeStartBtn = "रिकॉर्डिंग शुरू करें",
    transcribeStopBtn = "रोकें और लिखें",
    transcribeClearBtn = "साफ़ करें",
    transcribeRecordingStatus = "माइक से रिकॉर्डिंग चालू है... साफ़ बोलें।",
    transcribeLoadingStatus = "gemini-3.5-transcribe से ऑडियो लिखा जा रहा है...",
    transcribeIdleHint = "माइक से आवाज़ रिकॉर्ड करने के लिए \"रिकॉर्डिंग शुरू करें\" दबाएँ।",
    transcribeResultHeading = "लिखा गया ऑडियो",
    transcribeSampleNotice = "यह नमूना उत्तर है — लाइव Gemini AI के लिए Firebase चालू करें।",
    transcribeEmptyAudioError = "कोई आवाज़ रिकॉर्ड नहीं हुई। कृपया कम से कम 1 सेकंड बोलें।",
    transcribeRecorderError = "इस डिवाइस पर माइक्रोफ़ोन रिकॉर्डिंग शुरू नहीं हो सकी।",
    transcribeScamCheckLabel = "टेक्स्ट में ठगी की जाँच:",
    emergencySosBtn = "आपातकालीन SOS",
    emergencySosSmsSub = "%s को तुरंत SMS भेजें",
    emergencySosCallSub = "%s को अभी कॉल करें",
    sosCardTitle = "आपातकालीन SOS संपर्क",
    sosEditBtn = "बदलें",
    sosDialogTitle = "आपातकालीन SOS सेटिंग्स",
    sosNameLabel = "संपर्क का नाम",
    sosPhoneLabel = "फ़ोन नंबर",
    sosActionLabel = "SOS कार्रवाई",
    sosActionSms = "SOS SMS भेजें",
    sosActionCall = "फ़ोन कॉल करें",
    sosSaveBtn = "सहेजें",
    sosCancelBtn = "रद्द करें",
    sosTriggeredSms = "%s (%s) के लिए आपातकालीन SOS SMS तैयार है।",
    sosTriggeredCall = "%s (%s) को आपातकालीन कॉल खोली जा रही है...",
    sosNoAppFallback = "%s (%s) के लिए SOS तैयार है। इस डिवाइस पर SMS या फ़ोन ऐप उपलब्ध नहीं है।",
    sosMessageTemplate =
      "TrustCall SOS: मुझे अभी एक कॉल पर असुरक्षित लग रहा है (स्थिति: %s, %d/100)। कृपया मुझे तुरंत फ़ोन करें!",
    sosInvalidPhoneError = "कृपया एक मान्य आपातकालीन फ़ोन नंबर लिखें।",
    transcriptHeading = "लाइव बातचीत",
    privacyModeBtn = "प्राइवेसी मोड",
    privacyModeOn = "प्राइवेसी मोड: चालू",
    privacyModeOff = "प्राइवेसी मोड: बंद",
    privacyTapToReveal = "गोपनीयता के लिए टेक्स्ट धुंधला है। देखने के लिए टैप करें",
    privacyHideAgain = "फिर धुंधला करें",
  )

val enDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "Hello, I am calling from the CBI cyber cell.",
        "A parcel in your name has illegal items. You are under digital arrest.",
        "Do not disconnect the call and do not tell anyone, even your family.",
        "Transfer a verification amount to a safe account immediately.",
        "Tell me the OTP you just received. This is your last warning.",
      ),
    ScenarioId.B to
      listOf(
        "I am a bank officer calling from head office.",
        "Your KYC has expired and your account will be blocked today.",
        "Please install this quick support app so I can help you.",
        "Now tell me the OTP and your card PIN.",
      ),
    ScenarioId.C to
      listOf(
        "This is the courier company. Your parcel is stuck at customs.",
        "You must pay the fine of 4,500 rupees by UPI right now.",
        "Send money to this number and keep this confidential.",
      ),
    ScenarioId.D to
      listOf(
        "Hello Mummy, how are you?",
        "I will come home on Sunday. What should we cook for dinner?",
        "Bring some sweets from the market. Take care, bye.",
      ),
  )

val hiDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "नमस्ते, मैं सीबीआई साइबर सेल से बोल रहा हूँ।",
        "आपके नाम के पार्सल में गैरकानूनी सामान मिला है। आप डिजिटल अरेस्ट में हैं।",
        "कॉल मत काटना और किसी को नहीं बताना, परिवार को भी नहीं।",
        "अपना नाम साफ़ करने के लिए सुरक्षित खाता में पैसे ट्रांसफर करो।",
        "जो ओटीपी आया है वो बताओ, यह आखिरी चेतावनी है।",
      ),
    ScenarioId.B to
      listOf(
        "नमस्ते, मैं बैंक अधिकारी बोल रहा हूँ, हेड ऑफिस से।",
        "आपका केवाईसी खत्म हो गया है, आपका खाता बंद हो जाएगा, आज ही।",
        "यह क्विक सपोर्ट ऐप डाउनलोड कीजिए ताकि मैं मदद कर सकूँ।",
        "अब ओटीपी और कार्ड का पिन बताइए।",
      ),
    ScenarioId.C to
      listOf(
        "यह कूरियर कंपनी से कॉल है। आपका पार्सल कस्टम में फँसा है।",
        "आपको अभी यूपीआई से जुर्माना भरना होगा, साढ़े चार हज़ार रुपये।",
        "इस नंबर पर पैसे भेजो और किसी को मत बताना।",
      ),
    ScenarioId.D to
      listOf(
        "हेलो मम्मी, कैसी हो?",
        "मैं रविवार को घर आऊँगा। रात के खाने में क्या बनाएँ?",
        "बाज़ार से मिठाई ले आना। अपना ध्यान रखना, बाय।",
      ),
  )

val enHiStringsByLang: Map<AppLang, AppStrings> = mapOf(AppLang.EN to enStrings, AppLang.HI to hiStrings)
val enHiScriptsByLang: Map<AppLang, Map<ScenarioId, List<String>>> =
  mapOf(AppLang.EN to enDemoScripts, AppLang.HI to hiDemoScripts)
