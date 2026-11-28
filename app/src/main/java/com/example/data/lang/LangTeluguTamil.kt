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

val teStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "భాష",
    chooseLanguageTitle = "భాషను ఎంచుకోండి",
    backToHome = "← హోమ్‌కు వెళ్ళండి",
    guardOnTitle = "రక్షణ ఆన్‌లో ఉంది",
    guardOnSub = "కాల్స్‌లో మోసాలను తనిఖీ చేయడానికి సిద్ధం",
    guardOffTitle = "రక్షణ ఆఫ్‌లో ఉంది",
    guardOffSub = "మోసపు కాల్ రక్షణ నిలిపివేయబడింది",
    guardTurnOnBtn = "రక్షణ ఆన్ చేయండి",
    startDemoCall = "డెమో కాల్ ప్రారంభించండి",
    liveMicMode = "లైవ్ మైక్ మోడ్",
    voiceCommandsBtn = "మాట్లాడి నడపండి",
    voiceCommandsListening = "వింటున్నాను... కమాండ్ చెప్పండి",
    voiceCommandsList =
      "చెప్పండి: \"డిజిటల్ అరెస్ట్\", \"బ్యాంక్ కాల్\", \"కొరియర్\", \"ఫ్యామిలీ కాల్\", \"ఫోన్ కట్ చెయ్యి\", లేదా \"ఈ కాల్ నిజమేనా\".",
    seeVoiceCommandsBtn = "అన్ని వాయిస్ కమాండ్లు చూడండి",
    voiceModalTitle = "వాయిస్ కమాండ్లు",
    voiceModalSubtitle = "హోమ్‌లో \"మాట్లాడి నడపండి\" నొక్కండి లేదా కాల్‌లో మాట్లాడండి:",
    voiceModalSpeakBtn = "కమాండ్ చెప్పండి",
    voiceModalCloseBtn = "మూసివేయండి",
    voiceModalWhenAnytime = "హోమ్‌లో వాడండి",
    voiceModalWhenInCall = "కాల్ సమయంలో వాడండి",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"డిజిటల్ అరెస్ట్\"",
          description = "డెమో A: నకిలీ సీబీఐ సైబర్ సెల్ బెదిరింపు",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"బ్యాంక్ కాల్\" లేదా \"బ్యాంక్ కేవైసీ\"",
          description = "డెమో B: ఖాతా బ్లాక్ & రిమోట్ యాప్ మోసం",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"కొరియర్\"",
          description = "డెమో C: కస్టమ్స్ పార్సెల్ & యూపీఐ జరిమానా మోసం",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"ఫ్యామిలీ కాల్\"",
          description = "డెమో D: కొడుకుతో సురక్షిత కుటుంబ సంభాషణ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"ఈ కాల్ నిజమేనా?\"",
          description = "ప్రస్తుత కాల్ ప్రమాద స్థితిని బిగ్గరగా చెబుతుంది",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"ఫోన్ కట్ చెయ్యి\" లేదా \"కాల్ కట్ చెయ్యి\"",
          description = "కాల్ ముగించి సారాంశాన్ని చూపిస్తుంది",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ఆడియో మీ ఫోన్‌లోనే ఉంటుంది. ఏదీ సేవ్ లేదా అప్‌లోడ్ కాదు.",
    prototypeNote = "ప్రోటోటైప్: అసలు ఫోన్‌లో ఇది కాల్స్ సమయంలో ఫోన్‌లోనే పనిచేస్తుంది.",
    chooseDemoTitle = "డెమో కాల్ ఎంచుకోండి",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("డిజిటల్ అరెస్ట్", "నకిలీ సీబీఐ సైబర్ సెల్ బెదిరింపు"),
        ScenarioId.B to ScenarioCopy("బ్యాంక్ కేవైసీ", "ఖాతా బ్లాక్ & రిమోట్ యాప్ ఉచ్చు"),
        ScenarioId.C to ScenarioCopy("కొరియర్ జరిమానా", "కస్టమ్స్ పార్సెల్ & యూపీఐ డిమాండ్"),
        ScenarioId.D to ScenarioCopy("కుటుంబ కాల్ (సురక్షితం)", "కొడుకుతో సాధారణ మాటలు"),
      ),
    liveCallDemoTitle = "డెమో కాల్",
    liveCallMicTitle = "లైవ్ మైక్ మోడ్",
    listeningLiveStatus = "మైక్ వింటోంది... కాలర్‌లా మాట్లాడండి.",
    pausedStatus = "కాల్ పర్యవేక్షణ ఆపబడింది.",
    transcriptWaiting = "మాటల కోసం వేచి ఉంది...",
    manualInputLabel = "కాలర్ చెప్పినది టైప్ చేయండి",
    manualInputPlaceholder = "ఉదా: ఇప్పుడే మీ ఓటీపీ చెప్పండి",
    manualSubmitBtn = "తనిఖీ చేయండి",
    pauseBtn = "ఆపండి",
    resumeBtn = "కొనసాగించండి",
    endCallBtn = "కాల్ ముగించండి",
    isCallRealBtn = "ఈ కాల్ నిజమేనా?",
    stressLevelHeading = "ఒత్తిడి స్థాయి",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "సాధారణం",
        StressLevel.ELEVATED to "ఎక్కువ",
        StressLevel.HIGH to "అధిక ఒత్తిడి",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "శాంతంగా మాట్లాడుతున్నారు",
        StressReason.FAST_PACE to "అసాధారణంగా వేగంగా మాట్లాడుతున్నారు",
        StressReason.LOUD_TENSE to "బిగ్గరగా లేదా ఒత్తిడితో కూడిన గొంతు",
        StressReason.PRESSURE_CADENCE to "తొందరపెట్టే / ఒత్తిడి ధోరణి",
        StressReason.FAST_AND_STRESSED to "వేగమైన మాటలు & ఒత్తిడి స్వరం",
      ),
    stressPaceWaiting = "మాటల వేగాన్ని పరిశీలిస్తోంది...",
    stressPaceUnit = "పదాలు/నిమి",
    stressCalmAdvice = "కాలర్ తొందరపెడుతున్నట్లు ఉన్నారు — కంగారుపడకండి.",
    levels =
      mapOf(
        RiskLevel.SAFE to "సురక్షితం",
        RiskLevel.CAREFUL to "జాగ్రత్త",
        RiskLevel.DANGER to "ప్రమాదం",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "రహస్య కోడ్ (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "డబ్బు డిమాండ్",
        ScamCategory.REMOTE_ACCESS to "రిమోట్ యాక్సెస్ యాప్",
        ScamCategory.SECRECY to "రహస్యంగా ఉంచమని ఒత్తిడి",
        ScamCategory.URGENCY to "తొందర / భయం",
        ScamCategory.FAKE_AUTHORITY to "నకిలీ అధికారి",
      ),
    carefulTitle = "జాగ్రత్త!",
    carefulBody = "జాగ్రత్త. ఈ కాల్‌లో మోసపు సంకేతాలు ఉన్నాయి. ఏ కోడ్ చెప్పకండి.",
    dangerTitle = "ప్రమాదం — మోసం హెచ్చరిక!",
    dangerBody =
      "ఆగండి. ఇది మోసంలా ఉంది. ఓటీపీ చెప్పకండి. డబ్బు పంపకండి. వెంటనే ఫోన్ కట్ చేయండి.",
    hangUpBtn = "ఫోన్ కట్ చేయండి",
    callHelpline1930Btn = "సైబర్ క్రైమ్ హెల్ప్‌లైన్ (1930)కు కాల్ చేయండి",
    knowCallerBtn = "ఈ కాలర్ నాకు తెలుసు",
    familyAlertBadge = "కుటుంబానికి అలర్ట్ పంపబడింది",
    familyAlertText =
      "రోహన్‌కు సందేశం: మీ అమ్మగారు మోసపూరిత కాల్‌లో ఉండవచ్చు. దయచేసి వెంటనే కాల్ చేయండి.",
    familyAlertDismiss = "సరే",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "ఇప్పటివరకు మోసపు సంకేతాలు కనిపించలేదు, కానీ ఓటీపీ ఎవరికీ చెప్పకండి.",
        RiskLevel.CAREFUL to "జాగ్రత్త. ఈ కాల్‌లో కొన్ని మోసపు సంకేతాలు ఉన్నాయి.",
        RiskLevel.DANGER to "ఇది మోసంలా ఉంది. ఇప్పుడే ఫోన్ కట్ చేయండి.",
      ),
    summaryTitle = "కాల్ సారాంశం",
    readAloudBtn = "బిగ్గరగా చదవండి",
    signalsHeading = "గుర్తించిన సంకేతాలు",
    noSignalsText = "ఈ కాల్‌లో మోసపు సంకేతాలు ఏవీ కనిపించలేదు.",
    phrasesLabel = "అనుమానాస్పద పదాలు: ",
    tipsHeading = "3 ముఖ్య భద్రతా నియమాలు",
    tips =
      listOf(
        "మీ OTP, PIN, CVV లేదా పాస్‌వర్డ్ ఎవరితోనూ పంచుకోకండి.",
        "పోలీసులు, సీబీఐ, కస్టమ్స్ లేదా బ్యాంకులు కాల్‌లో డబ్బు అడగరు.",
        "భయం లేదా ఒత్తిడి కలిగితే ఫోన్ కట్ చేసి 1930కు కాల్ చేయండి.",
      ),
    recentCallsHeading = "ఇటీవలి కాల్స్",
    noRecentCalls = "ఇంకా పూర్తయిన కాల్స్ లేవు.",
    filterAll = "అన్నీ",
    noFilteredCalls = "ఈ వర్గంలో కాల్స్ లేవు.",
    statsHeading = "గత 30 రోజుల సారాంశం",
    totalCallsLabel = "మొత్తం కాల్స్",
    noStatsCalls = "గత 30 రోజుల్లో కాల్స్ నమోదు కాలేదు.",
    themeLight = "లైట్",
    themeDark = "డార్క్",
    micDenied =
      "మైక్రోఫోన్ అనుమతి నిరాకరించబడింది. మీరు క్రింద టైప్ చేయవచ్చు లేదా డెమో కాల్ నడపవచ్చు.",
    micUnsupported =
      "ఈ పరికరంలో వాయిస్ గుర్తింపు అందుబాటులో లేదు. క్రింద టైప్ చేసి లేదా డెమో కాల్ ద్వారా తనిఖీ చేయండి.",
    unclearSpeech = "క్షమించండి, నాకు స్పష్టంగా వినపడలేదు. దయచేసి మళ్ళీ చెప్పండి.",
    noActiveCall = "ప్రస్తుతం ఏ కాల్ యాక్టివ్‌గా లేదు.",
    voiceFallbackNotice =
      "ఈ పరికరంలో తెలుగు వాయిస్ అందుబాటులో లేదు — ఇంగ్లీష్ వాయిస్ ఉపయోగించబడుతోంది.",
    heardCommandPrefix = "విన్నది: ",
    transcribeAudioBtn = "ఆడియో ట్రాన్స్‌క్రైబ్",
    transcribeTitle = "ఆడియో ట్రాన్స్‌క్రిప్షన్",
    transcribeSubtitle = "మైక్ నుండి మాటలను రికార్డ్ చేసి టెక్స్ట్‌గా మార్చండి.",
    transcribeModelBadge = "మోడల్: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "లైవ్ Gemini AI ఆడియో ట్రాన్స్‌క్రిప్షన్ కోసం Firebase అవసరం. క్రింద నమూనా ఫలితం చూపబడింది.",
    transcribeStartBtn = "రికార్డింగ్ ప్రారంభించండి",
    transcribeStopBtn = "ఆపి ట్రాన్స్‌క్రైబ్ చేయండి",
    transcribeClearBtn = "క్లియర్",
    transcribeRecordingStatus = "మైక్ నుండి రికార్డ్ అవుతోంది... స్పష్టంగా మాట్లాడండి.",
    transcribeLoadingStatus = "gemini-3.5-transcribe ద్వారా ట్రాన్స్‌క్రైబ్ అవుతోంది...",
    transcribeIdleHint = "రికార్డింగ్ ప్రారంభించడానికి \"రికార్డింగ్ ప్రారంభించండి\" నొక్కండి.",
    transcribeResultHeading = "ట్రాన్స్‌క్రిప్షన్ ఫలితం",
    transcribeSampleNotice = "నమూనా ప్రతిస్పందన — లైవ్ Gemini AI కోసం Firebase ఆన్ చేయండి.",
    transcribeEmptyAudioError = "ఆడియో రికార్డ్ కాలేదు. కనీసం 1 సెకను మాట్లాడండి.",
    transcribeRecorderError = "ఈ పరికరంలో మైక్రోఫోన్ రికార్డర్ ప్రారంభించలేకపోయాము.",
    transcribeScamCheckLabel = "టెక్స్ట్‌లో మోసం తనిఖీ:",
    emergencySosBtn = "అత్యవసర SOS",
    emergencySosSmsSub = "%sకు వెంటనే SMS పంపండి",
    emergencySosCallSub = "%sకు ఇప్పుడే కాల్ చేయండి",
    sosCardTitle = "అత్యవసర SOS పరిచయం",
    sosEditBtn = "మార్చండి",
    sosDialogTitle = "అత్యవసర SOS సెట్టింగ్‌లు",
    sosNameLabel = "పేరు",
    sosPhoneLabel = "ఫోన్ నంబర్",
    sosActionLabel = "SOS చర్య",
    sosActionSms = "SOS SMS పంపండి",
    sosActionCall = "ఫోన్ కాల్ చేయండి",
    sosSaveBtn = "సేవ్ చేయండి",
    sosCancelBtn = "రద్దు",
    sosTriggeredSms = "%s (%s)కు అత్యవసర SOS SMS సిద్ధమైంది.",
    sosTriggeredCall = "%s (%s)కు అత్యవసర కాల్ తెరుస్తోంది...",
    sosNoAppFallback = "%s (%s)కు SOS సిద్ధంగా ఉంది. SMS లేదా ఫోన్ యాప్ అందుబాటులో లేదు.",
    sosMessageTemplate =
      "TrustCall SOS: నాకు కాల్‌లో సురక్షితంగా అనిపించడం లేదు (స్థితి: %s, %d/100). దయచేసి వెంటనే కాల్ చేయండి!",
    sosInvalidPhoneError = "దయచేసి సరైన ఫోన్ నంబర్ నమోదు చేయండి.",
    transcriptHeading = "లైవ్ సంభాషణ",
    privacyModeBtn = "ప్రైవసీ మోడ్",
    privacyModeOn = "ప్రైవసీ మోడ్: ఆన్",
    privacyModeOff = "ప్రైవసీ మోడ్: ఆఫ్",
    privacyTapToReveal = "గోప్యత కోసం టెక్స్ట్ మసకగా ఉంది. చూడటానికి నొక్కండి",
    privacyHideAgain = "మళ్ళీ మసక చేయండి",
  )

val taStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "மொழி",
    chooseLanguageTitle = "மொழியைத் தேர்ந்தெடுக்கவும்",
    backToHome = "← முகப்புக்குச் செல்லவும்",
    guardOnTitle = "பாதுகாப்பு இயக்கத்தில் உள்ளது",
    guardOnSub = "அழைப்புகளில் மோசடிகளைச் சோதிக்கத் தயார்",
    guardOffTitle = "பாதுகாப்பு நிறுத்தப்பட்டுள்ளது",
    guardOffSub = "மோசடி அழைப்பு பாதுகாப்பு இடைநிறுத்தப்பட்டது",
    guardTurnOnBtn = "பாதுகாப்பை இயக்கு",
    startDemoCall = "டெமோ அழைப்பைத் தொடங்கு",
    liveMicMode = "நேரலை மைக் முறை",
    voiceCommandsBtn = "குரல் கட்டளைகள்",
    voiceCommandsListening = "கேட்கிறேன்... கட்டளையைச் சொல்லுங்கள்",
    voiceCommandsList =
      "சொல்லுங்கள்: \"டிஜிட்டல் அரெஸ்ட்\", \"வங்கி அழைப்பு\", \"கூரியர்\", \"குடும்ப அழைப்பு\", \"அழைப்பைத் துண்டி\", அல்லது \"இந்த அழைப்பு உண்மையா\".",
    seeVoiceCommandsBtn = "அனைத்து குரல் கட்டளைகளும்",
    voiceModalTitle = "குரல் கட்டளைகள்",
    voiceModalSubtitle = "முகப்பில் \"குரல் கட்டளைகள்\" தட்டவும் அல்லது அழைப்பில் பேசவும்:",
    voiceModalSpeakBtn = "கட்டளை சொல்லுங்கள்",
    voiceModalCloseBtn = "மூடு",
    voiceModalWhenAnytime = "முகப்பில் பயன்படுத்தவும்",
    voiceModalWhenInCall = "அழைப்பின் போது பயன்படுத்தவும்",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"டிஜிட்டல் அரெஸ்ட்\"",
          description = "டெமோ A: போலி சிபிஐ சைபர் பிரிவு மிரட்டல்",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"வங்கி அழைப்பு\" அல்லது \"வங்கி கேஒய்சி\"",
          description = "டெமோ B: கணக்கு முடக்கம் & ரிமோட் ஆப் மோசடி",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"கூரியர்\"",
          description = "டெமோ C: சுங்க பார்சல் & யூபிஐ அபராத மோசடி",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"குடும்ப அழைப்பு\"",
          description = "டெமோ D: மகனுடன் பாதுகாப்பான உரையாடல்",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"இந்த அழைப்பு உண்மையா?\"",
          description = "தற்போதைய அழைப்பின் அபாய நிலையை உரக்கச் சொல்லும்",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"அழைப்பைத் துண்டி\" அல்லது \"போனை கட் பண்ணு\"",
          description = "அழைப்பை முடித்து சுருக்கத்தைத் திறக்கும்",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ஒலி உங்கள் தொலைபேசியிலேயே இருக்கும். எதுவும் சேமிக்கப்படாது.",
    prototypeNote = "முன்மாதிரி: உண்மையான தொலைபேசியில் இது அழைப்புகளின் போது நேரடியாக இயங்கும்.",
    chooseDemoTitle = "டெமோ அழைப்பைத் தேர்ந்தெடுக்கவும்",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("டிஜிட்டல் அரெஸ்ட்", "போலி சிபிஐ சைபர் பிரிவு மிரட்டல்"),
        ScenarioId.B to ScenarioCopy("வங்கி கேஒய்சி", "கணக்கு முடக்கம் & ஆப் மோசடி வலை"),
        ScenarioId.C to ScenarioCopy("கூரியர் அபராதம்", "சுங்க பார்சல் & யூபிஐ பணம் கேட்டல்"),
        ScenarioId.D to ScenarioCopy("குடும்ப அழைப்பு (பாதுகாப்பு)", "மகனுடன் சாதாரண உரையாடல்"),
      ),
    liveCallDemoTitle = "டெமோ அழைப்பு",
    liveCallMicTitle = "நேரலை மைக் முறை",
    listeningLiveStatus = "மைக் கேட்கிறது... அழைப்பாளர் போலப் பேசுங்கள்.",
    pausedStatus = "அழைப்பு கண்காணிப்பு நிறுத்தப்பட்டது.",
    transcriptWaiting = "பேச்சுக்காகக் காத்திருக்கிறது...",
    manualInputLabel = "அழைப்பாளர் கூறியதைத் தட்டச்சு செய்க",
    manualInputPlaceholder = "எ.கா: உடனே உங்கள் ஓடிபி சொல்லுங்கள்",
    manualSubmitBtn = "சரிபார்",
    pauseBtn = "இடைநிறுத்து",
    resumeBtn = "தொடர்",
    endCallBtn = "அழைப்பை முடி",
    isCallRealBtn = "இந்த அழைப்பு உண்மையா?",
    stressLevelHeading = "அழுத்த நிலை",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "சாதாரணம்",
        StressLevel.ELEVATED to "அதிகரிப்பு",
        StressLevel.HIGH to "அதிக அழுத்தம்",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "அமைதியான பேச்சு வேகம்",
        StressReason.FAST_PACE to "அசாதாரணமாக வேகமாகப் பேசுகிறார்",
        StressReason.LOUD_TENSE to "உரத்த அல்லது பதட்டமான குரல்",
        StressReason.PRESSURE_CADENCE to "அவசர / அழுத்தமான தொனி",
        StressReason.FAST_AND_STRESSED to "வேகமான பேச்சு & அழுத்தமான குரல்",
      ),
    stressPaceWaiting = "குரல் வேகத்தைச் சோதிக்கிறது...",
    stressPaceUnit = "சொல்/நிமி",
    stressCalmAdvice = "அழைப்பாளர் அவசரப்படுத்துகிறார் — பதட்டப்படாதீர்கள்.",
    levels =
      mapOf(
        RiskLevel.SAFE to "பாதுகாப்பு",
        RiskLevel.CAREFUL to "கவனம்",
        RiskLevel.DANGER to "ஆபத்து",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "ரகசிய குறியீடு (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "பணம் கோரிக்கை",
        ScamCategory.REMOTE_ACCESS to "ரிமோட் ஆப் ஆபத்து",
        ScamCategory.SECRECY to "ரகசியமாக வைக்க அழுத்தம்",
        ScamCategory.URGENCY to "அவசரம் / பயமுறுத்தல்",
        ScamCategory.FAKE_AUTHORITY to "போலி அதிகாரி",
      ),
    carefulTitle = "கவனமாக இருங்கள்!",
    carefulBody = "கவனம். இந்த அழைப்பில் மோசடி அறிகுறிகள் உள்ளன. எந்தக் குறியீடும் சொல்லாதீர்கள்.",
    dangerTitle = "ஆபத்து — மோசடி எச்சரிக்கை!",
    dangerBody =
      "நிறுத்துங்கள். இது மோசடியாகத் தெரிகிறது. ஓடிபி சொல்லாதீர்கள். பணம் அனுப்பாதீர்கள். உடனே துண்டிக்கவும்.",
    hangUpBtn = "அழைப்பைத் துண்டி",
    callHelpline1930Btn = "சைபர் கிரைம் உதவி எண் (1930) அழைக்கவும்",
    knowCallerBtn = "இந்த அழைப்பாளரைத் தெரியும்",
    familyAlertBadge = "குடும்ப எச்சரிக்கை அனுப்பப்பட்டது",
    familyAlertText =
      "ரோஹனுக்குச் செய்தி: உங்கள் அம்மா மோசடி அழைப்பில் இருக்கலாம். உடனே அழைக்கவும்.",
    familyAlertDismiss = "சரி",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "இதுவரை மோசடி அறிகுறி இல்லை, ஆனால் ஓடிபி யாருக்கும் சொல்லாதீர்கள்.",
        RiskLevel.CAREFUL to "கவனம். இந்த அழைப்பில் சில மோசடி அறிகுறிகள் உள்ளன.",
        RiskLevel.DANGER to "இது மோசடியாகத் தெரிகிறது. உடனே அழைப்பைத் துண்டிக்கவும்.",
      ),
    summaryTitle = "அழைப்பு சுருக்கம்",
    readAloudBtn = "உரக்கப் படி",
    signalsHeading = "கண்டறிந்த அறிகுறிகள்",
    noSignalsText = "இந்த அழைப்பில் மோசடி அறிகுறிகள் எதுவும் இல்லை.",
    phrasesLabel = "சந்தேக சொற்கள்: ",
    tipsHeading = "3 பாதுகாப்பு விதிகள்",
    tips =
      listOf(
        "உங்கள் OTP, PIN, CVV அல்லது கடவுச்சொல்லை யாருக்கும் சொல்லாதீர்கள்.",
        "காவல்துறை, சிபிஐ, சுங்கம் அல்லது வங்கி ஒருபோதும் அழைப்பில் பணம் கேட்காது.",
        "பயம் அல்லது அழுத்தம் இருந்தால் அழைப்பைத் துண்டித்து 1930-க்கு அழைக்கவும்.",
      ),
    recentCallsHeading = "சமீபத்திய அழைப்புகள்",
    noRecentCalls = "இதுவரை அழைப்புகள் எதுவும் இல்லை.",
    filterAll = "அனைத்தும்",
    noFilteredCalls = "இந்த வகையில் அழைப்புகள் இல்லை.",
    statsHeading = "கடந்த 30 நாட்கள் சுருக்கம்",
    totalCallsLabel = "மொத்த அழைப்புகள்",
    noStatsCalls = "கடந்த 30 நாட்களில் அழைப்புகள் பதிவாகவில்லை.",
    themeLight = "வெளிச்சம்",
    themeDark = "இருள்",
    micDenied =
      "மைக் அனுமதி மறுக்கப்பட்டது. கீழே தட்டச்சு செய்யலாம் அல்லது டெமோ அழைப்பை இயக்கலாம்.",
    micUnsupported =
      "இந்த சாதனத்தில் குரல் அங்கீகாரம் இல்லை. கீழே தட்டச்சு செய்து அல்லது டெமோ அழைப்பில் சோதிக்கவும்.",
    unclearSpeech = "மன்னிக்கவும், சரியாகப் புரியவில்லை. மீண்டும் சொல்லுங்கள்.",
    noActiveCall = "தற்போது எந்த அழைப்பும் இயக்கத்தில் இல்லை.",
    voiceFallbackNotice =
      "இந்த சாதனத்தில் தமிழ் குரல் இல்லை — ஆங்கிலக் குரல் பயன்படுத்தப்படுகிறது.",
    heardCommandPrefix = "கேட்டது: ",
    transcribeAudioBtn = "ஆடியோ எழுத்தாக்கம்",
    transcribeTitle = "ஆடியோ எழுத்தாக்கம்",
    transcribeSubtitle = "மைக் மூலம் பேச்சைப் பதிவு செய்து உரையாக மாற்றவும்.",
    transcribeModelBadge = "மாதிரி: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "நேரலை Gemini AI எழுத்தாக்கத்திற்கு Firebase தேவை. கீழே மாதிரி வெளியீடு காட்டப்படுகிறது.",
    transcribeStartBtn = "பதிவைத் தொடங்கு",
    transcribeStopBtn = "நிறுத்தி எழுத்தாக்கு",
    transcribeClearBtn = "அழி",
    transcribeRecordingStatus = "மைக் மூலம் பதிவாகிறது... தெளிவாகப் பேசுங்கள்.",
    transcribeLoadingStatus = "gemini-3.5-transcribe மூலம் எழுத்தாக்கம் செய்யப்படுகிறது...",
    transcribeIdleHint = "பதிவு செய்ய \"பதிவைத் தொடங்கு\" என்பதைத் தட்டவும்.",
    transcribeResultHeading = "எழுத்தாக்க முடிவு",
    transcribeSampleNotice = "மாதிரி பதில் — நேரலை Gemini AI-க்கு Firebase ஐ இயக்கவும்.",
    transcribeEmptyAudioError = "ஒலி பதிவாகவில்லை. குறைந்தது 1 வினாடி பேசுங்கள்.",
    transcribeRecorderError = "இந்த சாதனத்தில் மைக் பதிவைத் தொடங்க முடியவில்லை.",
    transcribeScamCheckLabel = "உரையில் மோசடி சோதனை:",
    emergencySosBtn = "அவசர SOS",
    emergencySosSmsSub = "%s-க்கு உடனே SMS அனுப்பு",
    emergencySosCallSub = "%s-ஐ இப்போது அழைக்கவும்",
    sosCardTitle = "அவசர SOS தொடர்பு",
    sosEditBtn = "மாற்று",
    sosDialogTitle = "அவசர SOS அமைப்புகள்",
    sosNameLabel = "பெயர்",
    sosPhoneLabel = "தொலைபேசி எண்",
    sosActionLabel = "SOS செயல்",
    sosActionSms = "SOS SMS அனுப்பு",
    sosActionCall = "தொலைபேசி அழைப்பு",
    sosSaveBtn = "சேமி",
    sosCancelBtn = "ரத்து",
    sosTriggeredSms = "%s (%s) க்கு அவசர SOS SMS தயார்.",
    sosTriggeredCall = "%s (%s) க்கு அவசர அழைப்பு திறக்கப்படுகிறது...",
    sosNoAppFallback = "%s (%s) க்கு SOS தயார். SMS அல்லது அழைப்பு செயலி இல்லை.",
    sosMessageTemplate =
      "TrustCall SOS: அழைப்பில் பாதுகாப்பற்றதாக உணர்கிறேன் (நிலை: %s, %d/100). உடனே அழைக்கவும்!",
    sosInvalidPhoneError = "சரியான தொலைபேசி எண்ணை உள்ளிடவும்.",
    transcriptHeading = "நேரலை உரையாடல்",
    privacyModeBtn = "தனியுரிமை முறை",
    privacyModeOn = "தனியுரிமை: இயக்கம்",
    privacyModeOff = "தனியுரிமை: நிறுத்தம்",
    privacyTapToReveal = "தனியுரிமைக்காக மறைக்கப்பட்டுள்ளது. பார்க்கத் தட்டவும்",
    privacyHideAgain = "மீண்டும் மறை",
  )

val teDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "నమస్తే, నేను సీబీఐ సైబర్ సెల్ నుండి మాట్లాడుతున్నాను.",
        "మీ పేరుతో ఉన్న పార్సెల్‌లో అక్రమ వస్తువులు ఉన్నాయి. మీరు డిజిటల్ అరెస్ట్‌లో ఉన్నారు.",
        "కాల్ కట్ చేయవద్దు మరియు కుటుంబంతో సహా ఎవరికీ చెప్పవద్దు.",
        "మీ పేరు శుభ్రం చేసుకోవడానికి సురక్షిత ఖాతాకు డబ్బు ట్రాన్స్‌ఫర్ చేయండి.",
        "ఇప్పుడే వచ్చిన ఓటీపీ చెప్పండి. ఇది చివరి హెచ్చరిక.",
      ),
    ScenarioId.B to
      listOf(
        "నేను హెడ్ ఆఫీస్ నుండి బ్యాంక్ అధికారిని మాట్లాడుతున్నాను.",
        "మీ కేవైసీ గడువు ముగిసింది, ఈరోజే మీ ఖాతా బ్లాక్ అవుతుంది.",
        "నేను సహాయం చేయడానికి ఈ క్విక్ సపోర్ట్ యాప్ డౌన్‌లోడ్ చేయండి.",
        "ఇప్పుడు మీ ఓటీపీ మరియు కార్డ్ పిన్ చెప్పండి.",
      ),
    ScenarioId.C to
      listOf(
        "ఇది కొరియర్ కంపెనీ నుండి కాల్. మీ పార్సెల్ కస్టమ్స్‌లో ఆగింది.",
        "మీరు ఇప్పుడే యూపీఐ ద్వారా 4,500 రూపాయల జరిమానా చెల్లించాలి.",
        "ఈ నంబర్‌కు డబ్బు పంపండి మరియు ఎవరికీ చెప్పవద్దు.",
      ),
    ScenarioId.D to
      listOf(
        "హలో అమ్మా, ఎలా ఉన్నావు?",
        "నేను ఆదివారం ఇంటికి వస్తాను. రాత్రి భోజనానికి ఏం వండుదాం?",
        "బజారు నుండి మిఠాయిలు తీసుకురా. జాగ్రత్త, బై.",
      ),
  )

val taDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "வணக்கம், நான் சிபிஐ சைபர் பிரிவில் இருந்து பேசுகிறேன்.",
        "உங்கள் பெயரில் உள்ள பார்சலில் சட்டவிரோத பொருட்கள் உள்ளன. நீங்கள் டிஜிட்டல் அரெஸ்டில் உள்ளீர்கள்.",
        "அழைப்பைத் துண்டிக்காதீர்கள், குடும்பம் உட்பட யாரிடமும் சொல்லாதீர்கள்.",
        "உடனே பாதுகாப்பான கணக்கிற்கு பணம் மாற்றவும்.",
        "இப்போது வந்த ஓடிபி எண்ணைச் சொல்லுங்கள். இது கடைசி எச்சரிக்கை.",
      ),
    ScenarioId.B to
      listOf(
        "நான் தலைமை அலுவலகத்தில் இருந்து வங்கி அதிகாரி பேசுகிறேன்.",
        "உங்கள் கேஒய்சி முடிந்துவிட்டது, இன்றே உங்கள் கணக்கு முடக்கப்படும்.",
        "உதவி செய்ய இந்த குயிக் சப்போர்ட் ஆப்பை டவுன்லோட் செய்யுங்கள்.",
        "இப்போது உங்கள் ஓடிபி மற்றும் கார்டு பின் நம்பரைச் சொல்லுங்கள்.",
      ),
    ScenarioId.C to
      listOf(
        "இது கூரியர் நிறுவனம். உங்கள் பார்சல் சுங்கத்தில் சிக்கியுள்ளது.",
        "நீங்கள் உடனே யூபிஐ மூலம் 4,500 ரூபாய் அபராதம் செலுத்த வேண்டும்.",
        "இந்த எண்ணுக்கு பணம் அனுப்பவும், யாரிடமும் சொல்லாதீர்கள்.",
      ),
    ScenarioId.D to
      listOf(
        "ஹலோ அம்மா, எப்படி இருக்கிறாய்?",
        "நான் ஞாயிற்றுக்கிழமை வீட்டிற்கு வருகிறேன். இரவு சாப்பாட்டுக்கு என்ன செய்யலாம்?",
        "கடையிலிருந்து இனிப்பு வாங்கி வா. பத்திரம், பை.",
      ),
  )

val teTaStringsByLang: Map<AppLang, AppStrings> = mapOf(AppLang.TE to teStrings, AppLang.TA to taStrings)
val teTaScriptsByLang: Map<AppLang, Map<ScenarioId, List<String>>> =
  mapOf(AppLang.TE to teDemoScripts, AppLang.TA to taDemoScripts)
