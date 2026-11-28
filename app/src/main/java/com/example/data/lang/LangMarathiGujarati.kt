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

val mrStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "भाषा",
    chooseLanguageTitle = "भाषा निवडा",
    backToHome = "← होमवर जा",
    guardOnTitle = "संरक्षण चालू आहे",
    guardOnSub = "कॉलमधील फसवणूक तपासण्यासाठी तयार",
    guardOffTitle = "सुरक्षा बंद आहे",
    guardOffSub = "फसवणूक कॉल सुरक्षा थांबवली आहे",
    guardTurnOnBtn = "सुरक्षा सुरू करा",
    startDemoCall = "डेमो कॉल सुरू करा",
    liveMicMode = "लाइव्ह माइक मोड",
    voiceCommandsBtn = "बोलून चालवा",
    voiceCommandsListening = "ऐकत आहे... कमांड बोला",
    voiceCommandsList =
      "बोला: \"डिजिटल अरेस्ट\", \"बँक कॉल\", \"कुरिअर\", \"फॅमिली कॉल\", \"फोन बंद करा\", किंवा \"हा कॉल खरा आहे का\".",
    seeVoiceCommandsBtn = "सर्व व्हॉइस कमांड पहा",
    voiceModalTitle = "व्हॉइस कमांड्स",
    voiceModalSubtitle = "होमवर \"बोलून चालवा\" दाबा किंवा कॉल दरम्यान बोला:",
    voiceModalSpeakBtn = "कमांड बोला",
    voiceModalCloseBtn = "बंद करा",
    voiceModalWhenAnytime = "होमवर वापरा",
    voiceModalWhenInCall = "कॉल दरम्यान वापरा",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"डिजिटल अरेस्ट\"",
          description = "डेमो A: बनावट सीबीआय सायबर सेल धमकी",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"बँक कॉल\" किंवा \"बँक केवायसी\"",
          description = "डेमो B: खाते बंद & रिमोट अ‍ॅप फसवणूक",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"कुरिअर\"",
          description = "डेमो C: कस्टम पार्सल & यूपीआय दंड फसवणूक",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"फॅमिली कॉल\"",
          description = "डेमो D: मुलाशी सुरक्षित कौटुंबिक संवाद",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"हा कॉल खरा आहे का?\"",
          description = "सध्याच्या कॉलचा धोका मोठ्याने सांगतो",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"फोन बंद करा\" किंवा \"कॉल बंद करा\"",
          description = "कॉल बंद करून सारांश स्क्रीन उघडतो",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ऑडिओ तुमच्या फोनवरच राहतो. काहीही सेव्ह किंवा अपलोड होत नाही.",
    prototypeNote = "प्रोटोटाइप: खऱ्या फोनवर हे कॉल दरम्यान थेट फोनवर चालते.",
    chooseDemoTitle = "डेमो कॉल निवडा",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("डिजिटल अरेस्ट", "बनावट सीबीआय सायबर सेलची धमकी"),
        ScenarioId.B to ScenarioCopy("बँक केवायसी", "खाते बंद होण्याची & अ‍ॅपची फसवणूक"),
        ScenarioId.C to ScenarioCopy("कुरिअर दंड", "कस्टम पार्सल & यूपीआय पैशांची मागणी"),
        ScenarioId.D to ScenarioCopy("कौटुंबिक कॉल (सुरक्षित)", "मुलाशी सामान्य बोलणे"),
      ),
    liveCallDemoTitle = "डेमो कॉल",
    liveCallMicTitle = "लाइव्ह माइक मोड",
    listeningLiveStatus = "माइक ऐकत आहे... कॉलरसारखे बोला.",
    pausedStatus = "कॉल तपासणी थांबवली आहे.",
    transcriptWaiting = "बोलण्याची वाट पाहत आहे...",
    manualInputLabel = "कॉलर जे बोलला ते टाइप करा",
    manualInputPlaceholder = "उदा: आत्ताच तुमचा ओटीपी सांगा",
    manualSubmitBtn = "तपासा",
    pauseBtn = "थांबवा",
    resumeBtn = "पुढे सुरू ठेवा",
    endCallBtn = "कॉल बंद करा",
    isCallRealBtn = "हा कॉल खरा आहे का?",
    stressLevelHeading = "तणाव पातळी",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "सामान्य",
        StressLevel.ELEVATED to "वाढलेला",
        StressLevel.HIGH to "जास्त तणाव",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "शांत बोलण्याचा वेग",
        StressReason.FAST_PACE to "कॉलर खूप वेगाने बोलत आहे",
        StressReason.LOUD_TENSE to "मोठा किंवा तणावपूर्ण आवाज",
        StressReason.PRESSURE_CADENCE to "घाई आणि दबावाचा सूर",
        StressReason.FAST_AND_STRESSED to "वेगवान बोलणे व तणावपूर्ण आवाज",
      ),
    stressPaceWaiting = "आवाजाचा वेग तपासत आहे...",
    stressPaceUnit = "शब्द/मि",
    stressCalmAdvice = "कॉलर घाई किंवा दबाव टाकत आहे — घाबरू नका.",
    levels =
      mapOf(
        RiskLevel.SAFE to "सुरक्षित",
        RiskLevel.CAREFUL to "सावध",
        RiskLevel.DANGER to "धोका",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "गोपनीय कोड (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "पैशांची मागणी",
        ScamCategory.REMOTE_ACCESS to "रिमोट अ‍ॅक्सेस अ‍ॅप",
        ScamCategory.SECRECY to "गुपित ठेवण्याचा दबाव",
        ScamCategory.URGENCY to "घाई / भीती",
        ScamCategory.FAKE_AUTHORITY to "बनावट अधिकारी",
      ),
    carefulTitle = "सावध रहा!",
    carefulBody = "सावध रहा. या कॉलमध्ये फसवणुकीची लक्षणे आहेत. कोणताही कोड सांगू नका.",
    dangerTitle = "धोका — फसवणुकीचा इशारा!",
    dangerBody =
      "थांबा. ही फसवणूक वाटते. ओटीपी सांगू नका. पैसे पाठवू नका. ताबडतोब फोन बंद करा.",
    hangUpBtn = "फोन बंद करा",
    callHelpline1930Btn = "सायबर क्राइम हेल्पलाइन (1930) वर कॉल करा",
    knowCallerBtn = "मी या कॉलरला ओळखतो",
    familyAlertBadge = "कुटुंबाला अलर्ट पाठवला",
    familyAlertText =
      "रोहनला संदेश: तुमची आई फसवणुकीच्या कॉलवर असू शकते. कृपया तिला आत्ताच फोन करा.",
    familyAlertDismiss = "ठीक आहे",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "आतापर्यंत फसवणुकीचे संकेत दिसले नाहीत, पण ओटीपी कोणालाही देऊ नका.",
        RiskLevel.CAREFUL to "सावध रहा. या कॉलमध्ये फसवणुकीची काही लक्षणे आहेत.",
        RiskLevel.DANGER to "ही फसवणूक वाटते. आत्ताच फोन बंद करा.",
      ),
    summaryTitle = "कॉल सारांश",
    readAloudBtn = "मोठ्याने वाचा",
    signalsHeading = "सापडलेले संकेत",
    noSignalsText = "या कॉलमध्ये फसवणुकीचा कोणताही संकेत आढळला नाही.",
    phrasesLabel = "संशयास्पद शब्द: ",
    tipsHeading = "सुरक्षेचे 3 महत्त्वाचे नियम",
    tips =
      listOf(
        "तुमचा OTP, PIN, CVV किंवा पासवर्ड कोणालाही सांगू नका.",
        "पोलीस, सीबीआय, कस्टम किंवा बँक कधीही कॉलवर पैसे मागत नाहीत.",
        "भीती किंवा दबाव वाटल्यास फोन बंद करा आणि 1930 वर कॉल करा.",
      ),
    recentCallsHeading = "अलीकडील कॉल",
    noRecentCalls = "अद्याप कोणतेही कॉल नाहीत.",
    filterAll = "सर्व",
    noFilteredCalls = "या प्रकारात कोणतेही कॉल नाहीत.",
    statsHeading = "मागील 30 दिवसांचा सारांश",
    totalCallsLabel = "एकूण कॉल",
    noStatsCalls = "मागील 30 दिवसांत कोणताही कॉल नोंदवला गेला नाही.",
    themeLight = "लाइट",
    themeDark = "डार्क",
    micDenied =
      "माइक परवानगी नाकारली आहे. तुम्ही खाली टाइप करू शकता किंवा डेमो कॉल चालवू शकता.",
    micUnsupported =
      "या डिव्हाइसवर व्हॉइस ओळख उपलब्ध नाही. खाली टाइप करून किंवा डेमो कॉलने तपासा.",
    unclearSpeech = "माफ करा, मला स्पष्ट ऐकू आले नाही. कृपया पुन्हा बोला.",
    noActiveCall = "सध्या कोणताही कॉल सुरू नाही.",
    voiceFallbackNotice =
      "या डिव्हाइसवर मराठी आवाज उपलब्ध नाही — इंग्रजी आवाज वापरला जात आहे.",
    heardCommandPrefix = "ऐकले: ",
    transcribeAudioBtn = "ऑडिओ लिहा",
    transcribeTitle = "ऑडिओ ट्रान्स्क्रिप्शन",
    transcribeSubtitle = "माइकवरून आवाज रेकॉर्ड करा आणि मजकुरात बदला.",
    transcribeModelBadge = "मॉडेल: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "लाइव्ह Gemini AI ऑडिओ ट्रान्स्क्रिप्शनसाठी Firebase आवश्यक आहे. खाली नमुना दाखवला आहे.",
    transcribeStartBtn = "रेकॉर्डिंग सुरू करा",
    transcribeStopBtn = "थांबवा आणि लिहा",
    transcribeClearBtn = "साफ करा",
    transcribeRecordingStatus = "माइकवरून रेकॉर्डिंग सुरू आहे... स्पष्ट बोला.",
    transcribeLoadingStatus = "gemini-3.5-transcribe द्वारे ऑडिओ लिहिला जात आहे...",
    transcribeIdleHint = "रेकॉर्डिंग सुरू करण्यासाठी \"रेकॉर्डिंग सुरू करा\" दाबा.",
    transcribeResultHeading = "ट्रान्स्क्रिप्शन निकाल",
    transcribeSampleNotice = "नमुना उत्तर — लाइव्ह Gemini AI साठी Firebase सुरू करा.",
    transcribeEmptyAudioError = "आवाज रेकॉर्ड झाला नाही. कृपया किमान 1 सेकंद बोला.",
    transcribeRecorderError = "या डिव्हाइसवर माइक रेकॉर्डर सुरू करता आला नाही.",
    transcribeScamCheckLabel = "मजकुरात फसवणूक तपासणी:",
    emergencySosBtn = "तातडीचा SOS",
    emergencySosSmsSub = "%s ला त्वरित SMS पाठवा",
    emergencySosCallSub = "%s ला आत्ताच कॉल करा",
    sosCardTitle = "तातडीचा SOS संपर्क",
    sosEditBtn = "बदला",
    sosDialogTitle = "तातडीचा SOS सेटिंग्ज",
    sosNameLabel = "संपर्काचे नाव",
    sosPhoneLabel = "फोन नंबर",
    sosActionLabel = "SOS कृती",
    sosActionSms = "SOS SMS पाठवा",
    sosActionCall = "कॉल करा",
    sosSaveBtn = "जतन करा",
    sosCancelBtn = "रद्द करा",
    sosTriggeredSms = "%s (%s) साठी तातडीचा SOS SMS तयार आहे.",
    sosTriggeredCall = "%s (%s) ला तातडीचा कॉल उघडत आहे...",
    sosNoAppFallback = "%s (%s) साठी SOS तयार आहे. SMS किंवा फोन अ‍ॅप उपलब्ध नाही.",
    sosMessageTemplate =
      "TrustCall SOS: मला कॉलवर असुरक्षित वाटत आहे (स्थिती: %s, %d/100). कृपया तातडीने फोन करा!",
    sosInvalidPhoneError = "कृपया वैध फोन नंबर टाका.",
    transcriptHeading = "लाइव्ह संभाषण",
    privacyModeBtn = "प्रायव्हसी मोड",
    privacyModeOn = "प्रायव्हसी: चालू",
    privacyModeOff = "प्रायव्हसी: बंद",
    privacyTapToReveal = "गोपनीयतेसाठी मजकूर अस्पष्ट आहे. पाहण्यासाठी टॅप करा",
    privacyHideAgain = "पुन्हा अस्पष्ट करा",
  )

val guStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "ભાષા",
    chooseLanguageTitle = "ભાષા પસંદ કરો",
    backToHome = "← હોમ પર જાઓ",
    guardOnTitle = "સુરક્ષા ચાલુ છે",
    guardOnSub = "કોલ્સમાં છેતરપિંડી તપાસવા માટે તૈયાર",
    guardOffTitle = "સુરક્ષા બંધ છે",
    guardOffSub = "છેતરપિંડી કોલ સુરક્ષા રોકાયેલી છે",
    guardTurnOnBtn = "સુરક્ષા ચાલુ કરો",
    startDemoCall = "ડેમો કોલ શરૂ કરો",
    liveMicMode = "લાઇવ માઇક મોડ",
    voiceCommandsBtn = "બોલીને ચલાવો",
    voiceCommandsListening = "સાંભળું છું... આદેશ બોલો",
    voiceCommandsList =
      "બોલો: \"ડિજિટલ અરેસ્ટ\", \"બેંક કોલ\", \"કુરિયર\", \"ફેમિલી કોલ\", \"ફોન કાપો\", અથવા \"શું આ કોલ સાચો છે\".",
    seeVoiceCommandsBtn = "બધા વોઇસ આદેશો જુઓ",
    voiceModalTitle = "વોઇસ આદેશો",
    voiceModalSubtitle = "હોમ પર \"બોલીને ચલાવો\" દબાવો અથવા કોલ દરમિયાન બોલો:",
    voiceModalSpeakBtn = "આદેશ બોલો",
    voiceModalCloseBtn = "બંધ કરો",
    voiceModalWhenAnytime = "હોમ પર વાપરો",
    voiceModalWhenInCall = "કોલ દરમિયાન વાપરો",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"ડિજિટલ અરેસ્ટ\"",
          description = "ડેમો A: નકલી સીબીઆઈ સાયબર સેલની ધમકી",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"બેંક કોલ\" અથવા \"બેંક કેવાયસી\"",
          description = "ડેમો B: ખાતું બંધ અને રિમોટ એપ છેતરપિંડી",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"કુરિયર\"",
          description = "ડેમો C: કસ્ટમ્સ પાર્સલ અને યુપીઆઈ દંડ છેતરપિંડી",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"ફેમિલી કોલ\"",
          description = "ડેમો D: દીકરા સાથે સુરક્ષિત વાતચીત",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"શું આ કોલ સાચો છે?\"",
          description = "હાલના કોલનું જોખમ મોટેથી જણાવે છે",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"ફોન કાપો\" અથવા \"કોલ બંધ કરો\"",
          description = "કોલ બંધ કરીને સારાંશ સ્ક્રીન ખોલે છે",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ઓડિયો તમારા ફોનમાં જ રહે છે. કંઈ પણ અપલોડ થતું નથી.",
    prototypeNote = "પ્રોટોટાઇપ: અસલી ફોનમાં આ કોલ દરમિયાન સીધું ફોન પર ચાલશે.",
    chooseDemoTitle = "ડેમો કોલ પસંદ કરો",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("ડિજિટલ અરેસ્ટ", "નકલી સીબીઆઈ સાયબર સેલની ધમકી"),
        ScenarioId.B to ScenarioCopy("બેંક કેવાયસી", "ખાતું બંધ થવાની અને એપની જાળ"),
        ScenarioId.C to ScenarioCopy("કુરિયર દંડ", "કસ્ટમ્સ પાર્સલ અને યુપીઆઈની માંગ"),
        ScenarioId.D to ScenarioCopy("પરિવારનો કોલ (સુરક્ષિત)", "દીકરા સાથે સામાન્ય વાતચીત"),
      ),
    liveCallDemoTitle = "ડેમો કોલ",
    liveCallMicTitle = "લાઇવ માઇક મોડ",
    listeningLiveStatus = "માઇક સાંભળે છે... કોલરની જેમ બોલો.",
    pausedStatus = "કોલ તપાસ અટકાવાઈ છે.",
    transcriptWaiting = "અવાજની રાહ જોઈ રહ્યા છીએ...",
    manualInputLabel = "કોલરે જે કહ્યું તે લખો",
    manualInputPlaceholder = "દા.ત. અત્યારે જ તમારો ઓટીપી જણાવો",
    manualSubmitBtn = "તપાસો",
    pauseBtn = "રોકો",
    resumeBtn = "ચાલુ રાખો",
    endCallBtn = "કોલ બંધ કરો",
    isCallRealBtn = "શું આ કોલ સાચો છે?",
    stressLevelHeading = "તણાવ સ્તર",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "સામાન્ય",
        StressLevel.ELEVATED to "વધુ",
        StressLevel.HIGH to "ભારે તણાવ",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "શાંત બોલવાની ગતિ",
        StressReason.FAST_PACE to "સામાન્ય કરતાં વધુ ઝડપથી બોલે છે",
        StressReason.LOUD_TENSE to "મોટો અથવા તણાવભર્યો અવાજ",
        StressReason.PRESSURE_CADENCE to "ઉતાવળ અને દબાણભર્યો સૂર",
        StressReason.FAST_AND_STRESSED to "ઝડપી ગતિ અને તણાવભર્યો અવાજ",
      ),
    stressPaceWaiting = "અવાજની ગતિ તપાસી રહ્યા છીએ...",
    stressPaceUnit = "શબ્દ/મિ",
    stressCalmAdvice = "કોલર ઉતાવળ કે દબાણ કરી રહ્યો છે — ગભરાશો નહીં.",
    levels =
      mapOf(
        RiskLevel.SAFE to "સુરક્ષિત",
        RiskLevel.CAREFUL to "સાવધાન",
        RiskLevel.DANGER to "ખતરો",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "ગુપ્ત કોડ (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "પૈસાની માંગણી",
        ScamCategory.REMOTE_ACCESS to "રિમોટ એક્સેસ એપ",
        ScamCategory.SECRECY to "વાત છુપાવવાનું દબાણ",
        ScamCategory.URGENCY to "ઉતાવળ / ડર",
        ScamCategory.FAKE_AUTHORITY to "નકલી અધિકારી",
      ),
    carefulTitle = "સાવધાન રહો!",
    carefulBody = "સાવધાન. આ કોલમાં છેતરપિંડીના સંકેત છે. કોઈ પણ કોડ ન આપો.",
    dangerTitle = "ખતરો — છેતરપિંડીની ચેતવણી!",
    dangerBody =
      "થોભો. આ છેતરપિંડી લાગે છે. ઓટીપી ન આપો. પૈસા ન મોકલો. હમણાં જ ફોન કાપો.",
    hangUpBtn = "ફોન કાપો",
    callHelpline1930Btn = "સાયબર ક્રાઇમ હેલ્પલાઇન (1930) પર કૉલ કરો",
    knowCallerBtn = "હું આ કોલરને ઓળખું છું",
    familyAlertBadge = "પરિવારને એલર્ટ મોકલાયો",
    familyAlertText =
      "રોહનને સંદેશ: તમારા મમ્મી છેતરપિંડીના કોલ પર હોઈ શકે છે. કૃપા કરીને તરત ફોન કરો.",
    familyAlertDismiss = "બરાબર",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "અત્યાર સુધી છેતરપિંડીના સંકેત નથી, પણ ઓટીપી કોઈને ન આપો.",
        RiskLevel.CAREFUL to "સાવધાન. આ કોલમાં છેતરપિંડીના કેટલાક સંકેત છે.",
        RiskLevel.DANGER to "આ છેતરપિંડી લાગે છે. અત્યારે જ ફોન કાપી નાખો.",
      ),
    summaryTitle = "કોલ સારાંશ",
    readAloudBtn = "મોટેથી વાંચો",
    signalsHeading = "પકડાયેલા સંકેતો",
    noSignalsText = "આ કોલમાં છેતરપિંડીનો કોઈ સંકેત મળ્યો નથી.",
    phrasesLabel = "શંકાસ્પદ શબ્દો: ",
    tipsHeading = "સુરક્ષાના 3 મુખ્ય નિયમો",
    tips =
      listOf(
        "તમારો OTP, PIN, CVV કે પાસવર્ડ ક્યારેય કોઈને ન જણાવો.",
        "પોલીસ, સીબીઆઈ, કસ્ટમ્સ કે બેંક ક્યારેય કોલ પર પૈસા નથી માંગતા.",
        "ડર કે દબાણ લાગે તો તરત ફોન કાપીને 1930 પર કોલ કરો.",
      ),
    recentCallsHeading = "તાજેતરના કોલ્સ",
    noRecentCalls = "હજુ સુધી કોઈ કોલ નોંધાયેલ નથી.",
    filterAll = "બધા",
    noFilteredCalls = "આ શ્રેણીમાં કોઈ કોલ નથી.",
    statsHeading = "છેલ્લા 30 દિવસનો સારાંશ",
    totalCallsLabel = "કુલ કોલ્સ",
    noStatsCalls = "છેલ્લા 30 દિવસમાં કોઈ કોલ નોંધાયો નથી.",
    themeLight = "લાઇટ",
    themeDark = "ડાર્ક",
    micDenied =
      "માઇકની પરવાનગી નથી. તમે નીચે ટાઇપ કરી શકો છો અથવા ડેમો કોલ ચલાવી શકો છો.",
    micUnsupported =
      "આ ઉપકરણમાં વોઇસ ઓળખ ઉપલબ્ધ નથી. નીચે ટાઇપ કરીને અથવા ડેમો કોલથી તપાસો.",
    unclearSpeech = "માફ કરશો, હું સમજી શક્યો નહીં. કૃપા કરીને ફરી બોલો.",
    noActiveCall = "હાલમાં કોઈ કોલ ચાલુ નથી.",
    voiceFallbackNotice =
      "આ ઉપકરણમાં ગુજરાતી અવાજ ઉપલબ્ધ નથી — અંગ્રેજી અવાજ વપરાઈ રહ્યો છે.",
    heardCommandPrefix = "સાંભળ્યું: ",
    transcribeAudioBtn = "ઓડિયો લખો",
    transcribeTitle = "ઓડિયો ટ્રાન્સક્રિપ્શન",
    transcribeSubtitle = "માઇકથી અવાજ રેકોર્ડ કરીને લખાણમાં ફેરવો.",
    transcribeModelBadge = "મોડેલ: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "લાઇવ Gemini AI ઓડિયો ટ્રાન્સક્રિપ્શન માટે Firebase જરૂરી છે. નીચે નમૂનો બતાવેલ છે.",
    transcribeStartBtn = "રેકોર્ડિંગ શરૂ કરો",
    transcribeStopBtn = "રોકો અને લખો",
    transcribeClearBtn = "સાફ કરો",
    transcribeRecordingStatus = "માઇકથી રેકોર્ડિંગ ચાલુ છે... સ્પષ્ટ બોલો.",
    transcribeLoadingStatus = "gemini-3.5-transcribe વડે લખાઈ રહ્યું છે...",
    transcribeIdleHint = "શરૂ કરવા \"રેકોર્ડિંગ શરૂ કરો\" દબાવો.",
    transcribeResultHeading = "ટ્રાન્સક્રિપ્શન પરિણામ",
    transcribeSampleNotice = "નમૂના જવાબ — લાઇવ Gemini AI માટે Firebase ચાલુ કરો.",
    transcribeEmptyAudioError = "કોઈ અવાજ રેકોર્ડ થયો નથી. ઓછામાં ઓછું 1 સેકન્ડ બોલો.",
    transcribeRecorderError = "આ ઉપકરણમાં માઇક રેકોર્ડર શરૂ થઈ શક્યું નહીં.",
    transcribeScamCheckLabel = "લખાણમાં છેતરપિંડી તપાસ:",
    emergencySosBtn = "તાત્કાલિક SOS",
    emergencySosSmsSub = "%s ને તરત SMS મોકલો",
    emergencySosCallSub = "%s ને અત્યારે કોલ કરો",
    sosCardTitle = "તાત્કાલિક SOS સંપર્ક",
    sosEditBtn = "બદલો",
    sosDialogTitle = "તાત્કાલિક SOS સેટિંગ્સ",
    sosNameLabel = "નામ",
    sosPhoneLabel = "ફોન નંબર",
    sosActionLabel = "SOS ક્રિયા",
    sosActionSms = "SOS SMS મોકલો",
    sosActionCall = "ફોન કોલ કરો",
    sosSaveBtn = "સાચવો",
    sosCancelBtn = "રદ કરો",
    sosTriggeredSms = "%s (%s) માટે તાત્કાલિક SOS SMS તૈયાર છે.",
    sosTriggeredCall = "%s (%s) ને તાત્કાલિક કોલ ખોલી રહ્યા છીએ...",
    sosNoAppFallback = "%s (%s) માટે SOS તૈયાર છે. SMS કે ફોન એપ ઉપલબ્ધ નથી.",
    sosMessageTemplate =
      "TrustCall SOS: મને કોલ પર અસુરક્ષિત લાગે છે (સ્થિતિ: %s, %d/100). કૃપા કરીને તરત ફોન કરો!",
    sosInvalidPhoneError = "કૃપા કરીને માન્ય ફોન નંબર દાખલ કરો.",
    transcriptHeading = "લાઇવ વાતચીત",
    privacyModeBtn = "પ્રાઇવસી મોડ",
    privacyModeOn = "પ્રાઇવસી: ચાલુ",
    privacyModeOff = "પ્રાઇવસી: બંધ",
    privacyTapToReveal = "ગોપનીયતા માટે લખાણ ઝાંખું છે. જોવા માટે ટેપ કરો",
    privacyHideAgain = "ફરી ઝાંખું કરો",
  )

val mrDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "नमस्कार, मी सीबीआय सायबर सेल मधून बोलत आहे.",
        "तुमच्या नावाच्या पार्सलमध्ये बेकायदेशीर वस्तू आहेत. तुम्ही डिजिटल अरेस्ट मध्ये आहात.",
        "कॉल बंद करू नका आणि कुटुंबालाही कोणाला सांगू नका.",
        "ताबडतोब सुरक्षित खात्यात पैसे ट्रान्सफर करा.",
        "आत्ता आलेला ओटीपी सांगा. ही शेवटची चेतावणी आहे.",
      ),
    ScenarioId.B to
      listOf(
        "मी मुख्य कार्यालयातून बँक अधिकारी बोलत आहे.",
        "तुमचे केवायसी संपले आहे, आजच तुमचे खाते बंद होईल.",
        "मदत करण्यासाठी हे क्विक सपोर्ट अ‍ॅप डाउनलोड करा.",
        "आता तुमचा ओटीपी आणि कार्ड पिन सांगा.",
      ),
    ScenarioId.C to
      listOf(
        "हा कुरिअर कंपनीतून कॉल आहे. तुमचे पार्सल कस्टम मध्ये अडकले आहे.",
        "तुम्हाला आत्ताच यूपीआय ने 4,500 रुपये दंड भरावा लागेल.",
        "या नंबरवर पैसे पाठवा आणि कोणाला सांगू नका.",
      ),
    ScenarioId.D to
      listOf(
        "हॅलो आई, कशी आहेस?",
        "मी रविवारी घरी येईन. रात्रीच्या जेवणात काय बनवायचे?",
        "बाजारातून मिठाई घेऊन ये. काळजी घे, बाय.",
      ),
  )

val guDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "નમસ્તે, હું સીબીઆઈ સાયબર સેલમાંથી બોલું છું.",
        "તમારા નામના પાર્સલમાં ગેરકાયદેસર સામાન છે. તમે ડિજિટલ અરેસ્ટમાં છો.",
        "કોલ કાપશો નહીં અને પરિવારને પણ કોઈને કહેશો નહીં.",
        "તરત જ સુરક્ષિત ખાતામાં પૈસા ટ્રાન્સફર કરો.",
        "હમણાં આવેલો ઓટીપી જણાવો. આ છેલ્લી ચેતવણી છે.",
      ),
    ScenarioId.B to
      listOf(
        "હું હેડ ઓફિસથી બેંક અધિકારી બોલું છું.",
        "તમારું કેવાયસી પૂરું થઈ ગયું છે, આજે જ તમારું ખાતું બંધ થઈ જશે.",
        "મદદ માટે આ ક્વિક સપોર્ટ એપ ડાઉનલોડ કરો.",
        "હવે તમારો ઓટીપી અને કાર્ડ પિન જણાવો.",
      ),
    ScenarioId.C to
      listOf(
        "આ કુરિયર કંપનીમાંથી કોલ છે. તમારું પાર્સલ કસ્ટમ્સમાં ફસાયું છે.",
        "તમારે અત્યારે જ યુપીઆઈ દ્વારા 4,500 રૂપિયા દંડ ભરવો પડશે.",
        "આ નંબર પર પૈસા મોકલો અને કોઈને કહેશો નહીં.",
      ),
    ScenarioId.D to
      listOf(
        "હેલો મમ્મી, કેમ છો?",
        "હું રવિવારે ઘરે આવીશ. રાત્રે જમવામાં શું બનાવીશું?",
        "બજારમાંથી મીઠાઈ લઈ આવજો. ધ્યાન રાખજો, બાય.",
      ),
  )

val mrGuStringsByLang: Map<AppLang, AppStrings> = mapOf(AppLang.MR to mrStrings, AppLang.GU to guStrings)
val mrGuScriptsByLang: Map<AppLang, Map<ScenarioId, List<String>>> =
  mapOf(AppLang.MR to mrDemoScripts, AppLang.GU to guDemoScripts)
