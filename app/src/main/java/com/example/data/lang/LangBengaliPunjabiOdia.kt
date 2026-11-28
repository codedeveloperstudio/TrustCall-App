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

val bnStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "ভাষা",
    chooseLanguageTitle = "ভাষা নির্বাচন করুন",
    backToHome = "← হোমে ফিরে যান",
    guardOnTitle = "সুরক্ষা চালু আছে",
    guardOnSub = "কলে প্রতারণা যাচাই করতে প্রস্তুত",
    guardOffTitle = "সুরক্ষা বন্ধ আছে",
    guardOffSub = "প্রতারণা কল সুরক্ষা সাময়িক বন্ধ আছে",
    guardTurnOnBtn = "সুরক্ষা চালু করুন",
    startDemoCall = "ডেমো কল শুরু করুন",
    liveMicMode = "লাইভ মাইক মোড",
    voiceCommandsBtn = "ভয়েস কমান্ড",
    voiceCommandsListening = "শুনছি... কমান্ড বলুন",
    voiceCommandsList =
      "বলুন: \"ডিজিটাল অ্যারেস্ট\", \"ব্যাংক কল\", \"কুরিয়ার\", \"ফ্যামিলি কল\", \"ফোন কাটো\", বা \"এই কল কি আসল\".",
    seeVoiceCommandsBtn = "সব ভয়েস কমান্ড দেখুন",
    voiceModalTitle = "ভয়েস কমান্ডসমূহ",
    voiceModalSubtitle = "হোমে \"ভয়েস কমান্ড\" চাপুন বা কলের সময় বলুন:",
    voiceModalSpeakBtn = "কমান্ড বলুন",
    voiceModalCloseBtn = "বন্ধ করুন",
    voiceModalWhenAnytime = "হোমে ব্যবহার করুন",
    voiceModalWhenInCall = "কলের সময় ব্যবহার করুন",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"ডিজিটাল অ্যারেস্ট\"",
          description = "ডেমো A: ভুয়া সিবিআই সাইবার সেলের হুমকি",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"ব্যাংক কল\" বা \"ব্যাংক কেওয়াইসি\"",
          description = "ডেমো B: অ্যাকাউন্ট ব্লক ও রিমোট অ্যাপ ফাঁদ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"কুরিয়ার\"",
          description = "ডেমো C: কাস্টমস পার্সেল ও ইউপিআই জরিমানা",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"ফ্যামিলি কল\"",
          description = "ডেমো D: ছেলের সাথে নিরাপদ কথোপকথন",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"এই কল কি আসল?\"",
          description = "বর্তমান কলের ঝুঁকি জোরে পড়ে শোনায়",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"ফোন কাটো\" বা \"কল বন্ধ করো\"",
          description = "কল শেষ করে সারাংশ স্ক্রিন খোলে",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "অডিও আপনার ফোনেই থাকে। কিছুই সংরক্ষণ বা আপলোড হয় না।",
    prototypeNote = "প্রোটোটাইপ: আসল ফোনে এটি কলের সময় সরাসরি ডিভাইসে কাজ করবে।",
    chooseDemoTitle = "একটি ডেমো কল বেছে নিন",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("ডিজিটাল অ্যারেস্ট", "ভুয়া সিবিআই সাইবার সেলের হুমকি"),
        ScenarioId.B to ScenarioCopy("ব্যাংক কেওয়াইসি", "অ্যাকাউন্ট বন্ধ ও অ্যাপ ফাঁদ"),
        ScenarioId.C to ScenarioCopy("কুরিয়ার জরিমানা", "কাস্টমস পার্সেল ও ইউপিআই দাবি"),
        ScenarioId.D to ScenarioCopy("পারিবারিক কল (নিরাপদ)", "ছেলের সাথে সাধারণ কথা"),
      ),
    liveCallDemoTitle = "ডেমো কল",
    liveCallMicTitle = "লাইভ মাইক মোড",
    listeningLiveStatus = "মাইক শুনছে... কলারের মতো কথা বলুন।",
    pausedStatus = "কল পর্যবেক্ষণ থামানো হয়েছে।",
    transcriptWaiting = "কথার জন্য অপেক্ষা করা হচ্ছে...",
    manualInputLabel = "কলার যা বলেছে তা লিখুন",
    manualInputPlaceholder = "যেমন: এখনই আপনার ওটিপি বলুন",
    manualSubmitBtn = "যাচাই করুন",
    pauseBtn = "বিরতি",
    resumeBtn = "চালু করুন",
    endCallBtn = "কল শেষ করুন",
    isCallRealBtn = "এই কল কি আসল?",
    stressLevelHeading = "চাপের মাত্রা",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "স্বাভাবিক",
        StressLevel.ELEVATED to "বেশি",
        StressLevel.HIGH to "উচ্চ চাপ",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "শান্তভাবে কথা বলছেন",
        StressReason.FAST_PACE to "অস্বাভাবিক দ্রুত কথা বলছেন",
        StressReason.LOUD_TENSE to "উচ্চ বা উত্তেজিত কণ্ঠস্বর",
        StressReason.PRESSURE_CADENCE to "তাড়াহুড়ো ও চাপের সুর",
        StressReason.FAST_AND_STRESSED to "দ্রুত কথা ও চাপে ভরা কণ্ঠ",
      ),
    stressPaceWaiting = "কথার গতি পরীক্ষা করা হচ্ছে...",
    stressPaceUnit = "শব্দ/মি",
    stressCalmAdvice = "কলার তাড়াহুড়ো বা চাপ দিচ্ছেন — ভয় পাবেন না।",
    levels =
      mapOf(
        RiskLevel.SAFE to "নিরাপদ",
        RiskLevel.CAREFUL to "সতর্ক",
        RiskLevel.DANGER to "বিপদ",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "গোপন কোড (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "টাকার দাবি",
        ScamCategory.REMOTE_ACCESS to "রিমোট অ্যাক্সেস অ্যাপ",
        ScamCategory.SECRECY to "গোপন রাখার চাপ",
        ScamCategory.URGENCY to "তাড়াহুড়ো / ভয়",
        ScamCategory.FAKE_AUTHORITY to "ভুয়া কর্মকর্তা",
      ),
    carefulTitle = "সতর্ক থাকুন!",
    carefulBody = "সতর্ক হন। এই কলে প্রতারণার লক্ষণ আছে। কোনো কোড দেবেন না।",
    dangerTitle = "বিপদ — প্রতারণা সতর্কতা!",
    dangerBody =
      "থামুন। এটি প্রতারণা মনে হচ্ছে। ওটিপি বলবেন না। টাকা পাঠাবেন না। এখনই ফোন কাটুন।",
    hangUpBtn = "ফোন কাটুন",
    callHelpline1930Btn = "সাইবার ক্রাইম হেল্পলাইন (1930)-এ কল করুন",
    knowCallerBtn = "আমি এই কলারকে চিনি",
    familyAlertBadge = "পরিবারকে সতর্কতা পাঠানো হয়েছে",
    familyAlertText =
      "রোহনকে বার্তা: আপনার মা হয়তো প্রতারণার কলে আছেন। অনুগ্রহ করে এখনই কল করুন।",
    familyAlertDismiss = "ঠিক আছে",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "এখনও প্রতারণার লক্ষণ দেখা যায়নি, তবে ওটিপি কাউকে দেবেন না।",
        RiskLevel.CAREFUL to "সতর্ক হন। এই কলে প্রতারণার কিছু লক্ষণ রয়েছে।",
        RiskLevel.DANGER to "এটি প্রতারণা বলে মনে হচ্ছে। এখনই ফোন কাটুন।",
      ),
    summaryTitle = "কলের সারাংশ",
    readAloudBtn = "জোরে পড়ুন",
    signalsHeading = "ধরা পড়া লক্ষণ",
    noSignalsText = "এই কলে কোনো প্রতারণার লক্ষণ পাওয়া যায়নি।",
    phrasesLabel = "সন্দেহজনক শব্দ: ",
    tipsHeading = "সুরক্ষার ৩টি নিয়ম",
    tips =
      listOf(
        "কখনোই আপনার OTP, PIN, CVV বা পাসওয়ার্ড কাউকে বলবেন না।",
        "পুলিশ, সিবিআই, কাস্টমস বা ব্যাংক কখনো কলে টাকা চায় না।",
        "ভয় বা চাপ মনে হলে ফোন কেটে ১৯৩০ নম্বরে কল করুন।",
      ),
    recentCallsHeading = "সাম্প্রতিক কল",
    noRecentCalls = "এখনো কোনো কল সম্পন্ন হয়নি।",
    filterAll = "সব",
    noFilteredCalls = "এই বিভাগে কোনো কল নেই।",
    statsHeading = "গত ৩০ দিনের সারাংশ",
    totalCallsLabel = "মোট কল",
    noStatsCalls = "গত ৩০ দিনে কোনো কল রেকর্ড হয়নি।",
    themeLight = "লাইট",
    themeDark = "ডার্ক",
    micDenied =
      "মাইক্রোফোন অনুমতি দেওয়া হয়নি। আপনি নিচে লিখতে পারেন বা ডেমো কল চালাতে পারেন।",
    micUnsupported =
      "এই ডিভাইসে ভয়েস শনাক্তকরণ নেই। নিচে লিখে বা ডেমো কল চালিয়ে দেখুন।",
    unclearSpeech = "দুঃখিত, বুঝতে পারিনি। অনুগ্রহ করে আবার বলুন।",
    noActiveCall = "এখন কোনো কল চালু নেই।",
    voiceFallbackNotice =
      "এই ডিভাইসে বাংলা কণ্ঠ উপলব্ধ নয় — ইংরেজি কণ্ঠ ব্যবহার করা হচ্ছে।",
    heardCommandPrefix = "শোনা গেছে: ",
    transcribeAudioBtn = "অডিও লিখুন",
    transcribeTitle = "অডিও ট্রান্সক্রিপশন",
    transcribeSubtitle = "মাইক থেকে কথা রেকর্ড করে লেখায় রূপান্তর করুন।",
    transcribeModelBadge = "মডেল: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "লাইভ Gemini AI অডিও ট্রান্সক্রিপশনের জন্য Firebase প্রয়োজন। নিচে নমুনা দেখানো হয়েছে।",
    transcribeStartBtn = "রেকর্ডিং শুরু করুন",
    transcribeStopBtn = "থামিয়ে লিখুন",
    transcribeClearBtn = "মুছুন",
    transcribeRecordingStatus = "মাইকে রেকর্ড হচ্ছে... পরিষ্কারভাবে বলুন।",
    transcribeLoadingStatus = "gemini-3.5-transcribe দিয়ে লেখা হচ্ছে...",
    transcribeIdleHint = "শুরু করতে \"রেকর্ডিং শুরু করুন\" চাপুন।",
    transcribeResultHeading = "ট্রান্সক্রিপশন ফলাফল",
    transcribeSampleNotice = "নমুনা উত্তর — লাইভ Gemini AI এর জন্য Firebase চালু করুন।",
    transcribeEmptyAudioError = "কোনো অডিও রেকর্ড হয়নি। কমপক্ষে ১ সেকেন্ড কথা বলুন।",
    transcribeRecorderError = "এই ডিভাইসে মাইক রেকর্ডার চালু করা যায়নি।",
    transcribeScamCheckLabel = "লেখায় প্রতারণা যাচাই:",
    emergencySosBtn = "জরুরি SOS",
    emergencySosSmsSub = "%s-কে এখনই SMS পাঠান",
    emergencySosCallSub = "%s-কে এখনই কল করুন",
    sosCardTitle = "জরুরি SOS যোগাযোগ",
    sosEditBtn = "পরিবর্তন",
    sosDialogTitle = "জরুরি SOS সেটিংস",
    sosNameLabel = "নাম",
    sosPhoneLabel = "ফোন নম্বর",
    sosActionLabel = "SOS ব্যবস্থা",
    sosActionSms = "SOS SMS পাঠান",
    sosActionCall = "ফোন কল করুন",
    sosSaveBtn = "সংরক্ষণ",
    sosCancelBtn = "বাতিল",
    sosTriggeredSms = "%s (%s)-এর জন্য জরুরি SOS SMS প্রস্তুত।",
    sosTriggeredCall = "%s (%s)-কে জরুরি কল খোলা হচ্ছে...",
    sosNoAppFallback = "%s (%s)-এর জন্য SOS প্রস্তুত। SMS বা ফোন অ্যাপ নেই।",
    sosMessageTemplate =
      "TrustCall SOS: আমি একটি কলে অনিরাপদ বোধ করছি (ঝুঁকি: %s, %d/100)। অনুগ্রহ করে এখনই কল করুন!",
    sosInvalidPhoneError = "অনুগ্রহ করে একটি সঠিক ফোন নম্বর লিখুন।",
    transcriptHeading = "লাইভ কথোপকথন",
    privacyModeBtn = "প্রাইভেসি মোড",
    privacyModeOn = "প্রাইভেসি: চালু",
    privacyModeOff = "প্রাইভেসি: বন্ধ",
    privacyTapToReveal = "গোপনীয়তার জন্য লেখা ঝাপসা করা হয়েছে। দেখতে ট্যাপ করুন",
    privacyHideAgain = "আবার ঝাপসা করুন",
  )

val paStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "ਭਾਸ਼ਾ",
    chooseLanguageTitle = "ਭਾਸ਼ਾ ਚੁਣੋ",
    backToHome = "← ਹੋਮ 'ਤੇ ਜਾਓ",
    guardOnTitle = "ਸੁਰੱਖਿਆ ਚਾਲੂ ਹੈ",
    guardOnSub = "ਕਾਲਾਂ ਵਿੱਚ ਧੋਖਾਧੜੀ ਦੀ ਜਾਂਚ ਲਈ ਤਿਆਰ",
    guardOffTitle = "ਸੁਰੱਖਿਆ ਬੰਦ ਹੈ",
    guardOffSub = "ਧੋਖਾਧੜੀ ਕਾਲ ਸੁਰੱਖਿਆ ਰੁਕੀ ਹੋਈ ਹੈ",
    guardTurnOnBtn = "ਸੁਰੱਖਿਆ ਚਾਲੂ ਕਰੋ",
    startDemoCall = "ਡੈਮੋ ਕਾਲ ਸ਼ੁਰੂ ਕਰੋ",
    liveMicMode = "ਲਾਈਵ ਮਾਈਕ ਮੋਡ",
    voiceCommandsBtn = "ਬੋਲ ਕੇ ਚਲਾਓ",
    voiceCommandsListening = "ਸੁਣ ਰਿਹਾ ਹਾਂ... ਕਮਾਂਡ ਬੋਲੋ",
    voiceCommandsList =
      "ਬੋਲੋ: \"ਡਿਜੀਟਲ ਅਰੈਸਟ\", \"ਬੈਂਕ ਕਾਲ\", \"ਕੂਰੀਅਰ\", \"ਫੈਮਿਲੀ ਕਾਲ\", \"ਫੋਨ ਕੱਟੋ\", ਜਾਂ \"ਕੀ ਇਹ ਕਾਲ ਸਹੀ ਹੈ\".",
    seeVoiceCommandsBtn = "ਸਾਰੀਆਂ ਵੌਇਸ ਕਮਾਂਡਾਂ",
    voiceModalTitle = "ਵੌਇਸ ਕਮਾਂਡਾਂ",
    voiceModalSubtitle = "ਹੋਮ 'ਤੇ \"ਬੋਲ ਕੇ ਚਲਾਓ\" ਦਬਾਓ ਜਾਂ ਕਾਲ ਦੌਰਾਨ ਬੋਲੋ:",
    voiceModalSpeakBtn = "ਕਮਾਂਡ ਬੋਲੋ",
    voiceModalCloseBtn = "ਬੰਦ ਕਰੋ",
    voiceModalWhenAnytime = "ਹੋਮ 'ਤੇ ਵਰਤੋ",
    voiceModalWhenInCall = "ਕਾਲ ਦੌਰਾਨ ਵਰਤੋ",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"ਡਿਜੀਟਲ ਅਰੈਸਟ\"",
          description = "ਡੈਮੋ A: ਨਕਲੀ ਸੀਬੀਆਈ ਸਾਈਬਰ ਸੈੱਲ ਧਮਕੀ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"ਬੈਂਕ ਕਾਲ\" ਜਾਂ \"ਬੈਂਕ ਕੇਵਾਈਸੀ\"",
          description = "ਡੈਮੋ B: ਖਾਤਾ ਬੰਦ ਅਤੇ ਰਿਮੋਟ ਐਪ ਧੋਖਾਧੜੀ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"ਕੂਰੀਅਰ\"",
          description = "ਡੈਮੋ C: ਕਸਟਮ ਪਾਰਸਲ ਅਤੇ ਯੂਪੀਆਈ ਜੁਰਮਾਨਾ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"ਫੈਮਿਲੀ ਕਾਲ\"",
          description = "ਡੈਮੋ D: ਪੁੱਤਰ ਨਾਲ ਸੁਰੱਖਿਅਤ ਗੱਲਬਾਤ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"ਕੀ ਇਹ ਕਾਲ ਸਹੀ ਹੈ?\"",
          description = "ਮੌਜੂਦਾ ਕਾਲ ਦਾ ਖ਼ਤਰਾ ਉੱਚੀ ਬੋਲ ਕੇ ਦੱਸਦਾ ਹੈ",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"ਫੋਨ ਕੱਟੋ\" ਜਾਂ \"ਕਾਲ ਬੰਦ ਕਰੋ\"",
          description = "ਕਾਲ ਬੰਦ ਕਰਕੇ ਸਾਰਾਂਸ਼ ਖੋਲ੍ਹਦਾ ਹੈ",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ਆਡੀਓ ਤੁਹਾਡੇ ਫੋਨ ਵਿੱਚ ਹੀ ਰਹਿੰਦਾ ਹੈ। ਕੁਝ ਵੀ ਅਪਲੋਡ ਨਹੀਂ ਹੁੰਦਾ।",
    prototypeNote = "ਪ੍ਰੋਟੋਟਾਈਪ: ਅਸਲੀ ਫੋਨ ਵਿੱਚ ਇਹ ਕਾਲ ਦੌਰਾਨ ਸਿੱਧਾ ਚੱਲੇਗਾ।",
    chooseDemoTitle = "ਡੈਮੋ ਕਾਲ ਚੁਣੋ",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("ਡਿਜੀਟਲ ਅਰੈਸਟ", "ਨਕਲੀ ਸੀਬੀਆਈ ਸਾਈਬਰ ਸੈੱਲ ਧਮਕੀ"),
        ScenarioId.B to ScenarioCopy("ਬੈਂਕ ਕੇਵਾਈਸੀ", "ਖਾਤਾ ਬੰਦ ਅਤੇ ਐਪ ਜਾਲ"),
        ScenarioId.C to ScenarioCopy("ਕੂਰੀਅਰ ਜੁਰਮਾਨਾ", "ਕਸਟਮ ਪਾਰਸਲ ਅਤੇ ਯੂਪੀਆਈ ਮੰਗ"),
        ScenarioId.D to ScenarioCopy("ਪਰਿਵਾਰ ਦੀ ਕਾਲ (ਸੁਰੱਖਿਅਤ)", "ਪੁੱਤਰ ਨਾਲ ਆਮ ਗੱਲਬਾਤ"),
      ),
    liveCallDemoTitle = "ਡੈਮੋ ਕਾਲ",
    liveCallMicTitle = "ਲਾਈਵ ਮਾਈਕ ਮੋਡ",
    listeningLiveStatus = "ਮਾਈਕ ਸੁਣ ਰਿਹਾ ਹੈ... ਕਾਲਰ ਵਾਂਗ ਬੋਲੋ।",
    pausedStatus = "ਕਾਲ ਜਾਂਚ ਰੋਕੀ ਗਈ ਹੈ।",
    transcriptWaiting = "ਆਵਾਜ਼ ਦੀ ਉਡੀਕ ਹੈ...",
    manualInputLabel = "ਕਾਲਰ ਨੇ ਜੋ ਕਿਹਾ ਉਹ ਲਿਖੋ",
    manualInputPlaceholder = "ਜਿਵੇਂ: ਹੁਣੇ ਆਪਣਾ ਓਟੀਪੀ ਦੱਸੋ",
    manualSubmitBtn = "ਜਾਂਚ ਕਰੋ",
    pauseBtn = "ਰੋਕੋ",
    resumeBtn = "ਜਾਰੀ ਰੱਖੋ",
    endCallBtn = "ਕਾਲ ਬੰਦ ਕਰੋ",
    isCallRealBtn = "ਕੀ ਇਹ ਕਾਲ ਸਹੀ ਹੈ?",
    stressLevelHeading = "ਤਣਾਅ ਪੱਧਰ",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "ਆਮ",
        StressLevel.ELEVATED to "ਵੱਧ",
        StressLevel.HIGH to "ਬਹੁਤ ਤਣਾਅ",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "ਸ਼ਾਂਤ ਬੋਲਣ ਦੀ ਗਤੀ",
        StressReason.FAST_PACE to "ਬਹੁਤ ਤੇਜ਼ ਬੋਲ ਰਿਹਾ ਹੈ",
        StressReason.LOUD_TENSE to "ਉੱਚੀ ਜਾਂ ਤਣਾਅ ਭਰੀ ਆਵਾਜ਼",
        StressReason.PRESSURE_CADENCE to "ਕਾਹਲੀ ਅਤੇ ਦਬਾਅ ਵਾਲਾ ਲਹਿਜ਼ਾ",
        StressReason.FAST_AND_STRESSED to "ਤੇਜ਼ ਗਤੀ ਅਤੇ ਤਣਾਅ ਭਰੀ ਆਵਾਜ਼",
      ),
    stressPaceWaiting = "ਆਵਾਜ਼ ਦੀ ਗਤੀ ਜਾਂਚੀ ਜਾ ਰਹੀ ਹੈ...",
    stressPaceUnit = "ਸ਼ਬਦ/ਮਿੰਟ",
    stressCalmAdvice = "ਕਾਲਰ ਕਾਹਲੀ ਜਾਂ ਦਬਾਅ ਪਾ ਰਿਹਾ ਹੈ — ਘਬਰਾਓ ਨਾ।",
    levels =
      mapOf(
        RiskLevel.SAFE to "ਸੁਰੱਖਿਅਤ",
        RiskLevel.CAREFUL to "ਸਾਵਧਾਨ",
        RiskLevel.DANGER to "ਖ਼ਤਰਾ",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "ਗੁਪਤ ਕੋਡ (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "ਪੈਸਿਆਂ ਦੀ ਮੰਗ",
        ScamCategory.REMOTE_ACCESS to "ਰਿਮੋਟ ਐਕਸੈੱਸ ਐਪ",
        ScamCategory.SECRECY to "ਗੱਲ ਲੁਕਾਉਣ ਦਾ ਦਬਾਅ",
        ScamCategory.URGENCY to "ਕਾਹਲੀ / ਡਰ",
        ScamCategory.FAKE_AUTHORITY to "ਨਕਲੀ ਅਧਿਕਾਰੀ",
      ),
    carefulTitle = "ਸਾਵਧਾਨ!",
    carefulBody = "ਸਾਵਧਾਨ। ਇਸ ਕਾਲ ਵਿੱਚ ਧੋਖਾਧੜੀ ਦੇ ਸੰਕੇਤ ਹਨ। ਕੋਈ ਕੋਡ ਨਾ ਦੱਸੋ।",
    dangerTitle = "ਖ਼ਤਰਾ — ਧੋਖਾਧੜੀ ਚੇਤਾਵਨੀ!",
    dangerBody =
      "ਰੁਕੋ। ਇਹ ਧੋਖਾਧੜੀ ਲੱਗਦੀ ਹੈ। ਓਟੀਪੀ ਨਾ ਦੱਸੋ। ਪੈਸੇ ਨਾ ਭੇਜੋ। ਹੁਣੇ ਫੋਨ ਕੱਟ ਦਿਓ।",
    hangUpBtn = "ਫੋਨ ਕੱਟੋ",
    callHelpline1930Btn = "ਸਾਈਬਰ ਕ੍ਰਾਈਮ ਹੈਲਪਲਾਈਨ (1930) 'ਤੇ ਕਾਲ ਕਰੋ",
    knowCallerBtn = "ਮੈਂ ਇਸ ਕਾਲਰ ਨੂੰ ਜਾਣਦਾ ਹਾਂ",
    familyAlertBadge = "ਪਰਿਵਾਰ ਨੂੰ ਅਲਰਟ ਭੇਜਿਆ",
    familyAlertText =
      "ਰੋਹਨ ਨੂੰ ਸੁਨੇਹਾ: ਤੁਹਾਡੀ ਮਾਤਾ ਜੀ ਸ਼ਾਇਦ ਧੋਖਾਧੜੀ ਵਾਲੀ ਕਾਲ 'ਤੇ ਹਨ। ਕਿਰਪਾ ਕਰਕੇ ਹੁਣੇ ਫੋਨ ਕਰੋ।",
    familyAlertDismiss = "ਠੀਕ ਹੈ",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "ਹਾਲੇ ਤੱਕ ਧੋਖਾਧੜੀ ਦੇ ਸੰਕੇਤ ਨਹੀਂ ਮਿਲੇ, ਪਰ ਓਟੀਪੀ ਕਿਸੇ ਨੂੰ ਨਾ ਦੱਸੋ।",
        RiskLevel.CAREFUL to "ਸਾਵਧਾਨ। ਇਸ ਕਾਲ ਵਿੱਚ ਧੋਖਾਧੜੀ ਦੇ ਕੁਝ ਸੰਕੇਤ ਹਨ।",
        RiskLevel.DANGER to "ਇਹ ਧੋਖਾਧੜੀ ਲੱਗਦੀ ਹੈ। ਹੁਣੇ ਫੋਨ ਕੱਟ ਦਿਓ।",
      ),
    summaryTitle = "ਕਾਲ ਸਾਰਾਂਸ਼",
    readAloudBtn = "ਉੱਚੀ ਪੜ੍ਹੋ",
    signalsHeading = "ਫੜੇ ਗਏ ਸੰਕੇਤ",
    noSignalsText = "ਇਸ ਕਾਲ ਵਿੱਚ ਧੋਖਾਧੜੀ ਦਾ ਕੋਈ ਸੰਕੇਤ ਨਹੀਂ ਮਿਲਿਆ।",
    phrasesLabel = "ਸ਼ੱਕੀ ਸ਼ਬਦ: ",
    tipsHeading = "ਸੁਰੱਖਿਆ ਦੇ 3 ਨਿਯਮ",
    tips =
      listOf(
        "ਕਦੇ ਵੀ ਆਪਣਾ OTP, PIN, CVV ਜਾਂ ਪਾਸਵਰਡ ਕਿਸੇ ਨੂੰ ਨਾ ਦੱਸੋ।",
        "ਪੁਲਿਸ, ਸੀਬੀਆਈ, ਕਸਟਮ ਜਾਂ ਬੈਂਕ ਕਦੇ ਕਾਲ 'ਤੇ ਪੈਸੇ ਨਹੀਂ ਮੰਗਦੇ।",
        "ਡਰ ਜਾਂ ਦਬਾਅ ਲੱਗੇ ਤਾਂ ਫੋਨ ਕੱਟ ਕੇ 1930 'ਤੇ ਕਾਲ ਕਰੋ।",
      ),
    recentCallsHeading = "ਹਾਲੀਆ ਕਾਲਾਂ",
    noRecentCalls = "ਅਜੇ ਤੱਕ ਕੋਈ ਕਾਲ ਨਹੀਂ ਹੋਈ।",
    filterAll = "ਸਭ",
    noFilteredCalls = "ਇਸ ਸ਼੍ਰੇਣੀ ਵਿੱਚ ਕੋਈ ਕਾਲ ਨਹੀਂ।",
    statsHeading = "ਪਿਛਲੇ 30 ਦਿਨਾਂ ਦਾ ਸਾਰਾਂਸ਼",
    totalCallsLabel = "ਕੁੱਲ ਕਾਲਾਂ",
    noStatsCalls = "ਪਿਛਲੇ 30 ਦਿਨਾਂ ਵਿੱਚ ਕੋਈ ਕਾਲ ਦਰਜ ਨਹੀਂ ਹੋਈ।",
    themeLight = "ਲਾਈਟ",
    themeDark = "ਡਾਰਕ",
    micDenied =
      "ਮਾਈਕ ਦੀ ਇਜਾਜ਼ਤ ਨਹੀਂ ਮਿਲੀ। ਤੁਸੀਂ ਹੇਠਾਂ ਲਿਖ ਸਕਦੇ ਹੋ ਜਾਂ ਡੈਮੋ ਕਾਲ ਚਲਾ ਸਕਦੇ ਹੋ।",
    micUnsupported =
      "ਇਸ ਡਿਵਾਈਸ 'ਤੇ ਵੌਇਸ ਪਛਾਣ ਉਪਲਬਧ ਨਹੀਂ ਹੈ। ਹੇਠਾਂ ਲਿਖ ਕੇ ਜਾਂ ਡੈਮੋ ਕਾਲ ਨਾਲ ਜਾਂਚ ਕਰੋ।",
    unclearSpeech = "ਮਾਫ਼ ਕਰਨਾ, ਸਮਝ ਨਹੀਂ ਆਇਆ। ਕਿਰਪਾ ਕਰਕੇ ਦੁਬਾਰਾ ਬੋਲੋ।",
    noActiveCall = "ਇਸ ਵੇਲੇ ਕੋਈ ਕਾਲ ਚਾਲੂ ਨਹੀਂ ਹੈ।",
    voiceFallbackNotice =
      "ਇਸ ਡਿਵਾਈਸ 'ਤੇ ਪੰਜਾਬੀ ਆਵਾਜ਼ ਉਪਲਬਧ ਨਹੀਂ — ਅੰਗਰੇਜ਼ੀ ਆਵਾਜ਼ ਵਰਤੀ ਜਾ ਰਹੀ ਹੈ।",
    heardCommandPrefix = "ਸੁਣਿਆ: ",
    transcribeAudioBtn = "ਆਡੀਓ ਲਿਖੋ",
    transcribeTitle = "ਆਡੀਓ ਟ੍ਰਾਂਸਕ੍ਰਿਪਸ਼ਨ",
    transcribeSubtitle = "ਮਾਈਕ ਤੋਂ ਆਵਾਜ਼ ਰਿਕਾਰਡ ਕਰਕੇ ਲਿਖਤ ਵਿੱਚ ਬਦਲੋ।",
    transcribeModelBadge = "ਮਾਡਲ: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "ਲਾਈਵ Gemini AI ਲਈ Firebase ਲੋੜੀਂਦਾ ਹੈ। ਹੇਠਾਂ ਨਮੂਨਾ ਦਿਖਾਇਆ ਗਿਆ ਹੈ।",
    transcribeStartBtn = "ਰਿਕਾਰਡਿੰਗ ਸ਼ੁਰੂ ਕਰੋ",
    transcribeStopBtn = "ਰੋਕੋ ਅਤੇ ਲਿਖੋ",
    transcribeClearBtn = "ਸਾਫ਼ ਕਰੋ",
    transcribeRecordingStatus = "ਮਾਈਕ ਤੋਂ ਰਿਕਾਰਡ ਹੋ ਰਿਹਾ ਹੈ... ਸਾਫ਼ ਬੋਲੋ।",
    transcribeLoadingStatus = "gemini-3.5-transcribe ਨਾਲ ਲਿਖਿਆ ਜਾ ਰਿਹਾ ਹੈ...",
    transcribeIdleHint = "ਸ਼ੁਰੂ ਕਰਨ ਲਈ \"ਰਿਕਾਰਡਿੰਗ ਸ਼ੁਰੂ ਕਰੋ\" ਦਬਾਓ।",
    transcribeResultHeading = "ਟ੍ਰਾਂਸਕ੍ਰਿਪਸ਼ਨ ਨਤੀਜਾ",
    transcribeSampleNotice = "ਨਮੂਨਾ ਜਵਾਬ — ਲਾਈਵ Gemini AI ਲਈ Firebase ਚਾਲੂ ਕਰੋ।",
    transcribeEmptyAudioError = "ਕੋਈ ਆਵਾਜ਼ ਰਿਕਾਰਡ ਨਹੀਂ ਹੋਈ। ਘੱਟੋ-ਘੱਟ 1 ਸਕਿੰਟ ਬੋਲੋ।",
    transcribeRecorderError = "ਇਸ ਡਿਵਾਈਸ 'ਤੇ ਮਾਈਕ ਰਿਕਾਰਡਰ ਸ਼ੁਰੂ ਨਹੀਂ ਹੋ ਸਕਿਆ।",
    transcribeScamCheckLabel = "ਲਿਖਤ ਵਿੱਚ ਧੋਖਾਧੜੀ ਜਾਂਚ:",
    emergencySosBtn = "ਐਮਰਜੈਂਸੀ SOS",
    emergencySosSmsSub = "%s ਨੂੰ ਤੁਰੰਤ SMS ਭੇਜੋ",
    emergencySosCallSub = "%s ਨੂੰ ਹੁਣੇ ਕਾਲ ਕਰੋ",
    sosCardTitle = "ਐਮਰਜੈਂਸੀ SOS ਸੰਪਰਕ",
    sosEditBtn = "ਬਦਲੋ",
    sosDialogTitle = "ਐਮਰਜੈਂਸੀ SOS ਸੈਟਿੰਗਾਂ",
    sosNameLabel = "ਨਾਂ",
    sosPhoneLabel = "ਫੋਨ ਨੰਬਰ",
    sosActionLabel = "SOS ਕਾਰਵਾਈ",
    sosActionSms = "SOS SMS ਭੇਜੋ",
    sosActionCall = "ਫੋਨ ਕਾਲ ਕਰੋ",
    sosSaveBtn = "ਸੇਵ ਕਰੋ",
    sosCancelBtn = "ਰੱਦ ਕਰੋ",
    sosTriggeredSms = "%s (%s) ਲਈ ਐਮਰਜੈਂਸੀ SOS SMS ਤਿਆਰ ਹੈ।",
    sosTriggeredCall = "%s (%s) ਨੂੰ ਐਮਰਜੈਂਸੀ ਕਾਲ ਖੋਲ੍ਹੀ ਜਾ ਰਹੀ ਹੈ...",
    sosNoAppFallback = "%s (%s) ਲਈ SOS ਤਿਆਰ ਹੈ। SMS ਜਾਂ ਫੋਨ ਐਪ ਉਪਲਬਧ ਨਹੀਂ ਹੈ।",
    sosMessageTemplate =
      "TrustCall SOS: ਮੈਨੂੰ ਕਾਲ 'ਤੇ ਅਸੁਰੱਖਿਅਤ ਲੱਗ ਰਿਹਾ ਹੈ (ਸਥਿਤੀ: %s, %d/100)। ਕਿਰਪਾ ਕਰਕੇ ਤੁਰੰਤ ਫੋਨ ਕਰੋ!",
    sosInvalidPhoneError = "ਕਿਰਪਾ ਕਰਕੇ ਸਹੀ ਫੋਨ ਨੰਬਰ ਲਿਖੋ।",
    transcriptHeading = "ਲਾਈਵ ਗੱਲਬਾਤ",
    privacyModeBtn = "ਪ੍ਰਾਈਵੇਸੀ ਮੋਡ",
    privacyModeOn = "ਪ੍ਰਾਈਵੇਸੀ: ਚਾਲੂ",
    privacyModeOff = "ਪ੍ਰਾਈਵੇਸੀ: ਬੰਦ",
    privacyTapToReveal = "ਗੋਪਨੀਯਤਾ ਲਈ ਲਿਖਤ ਧੁੰਦਲੀ ਹੈ। ਦੇਖਣ ਲਈ ਟੈਪ ਕਰੋ",
    privacyHideAgain = "ਮੁੜ ਧੁੰਦਲਾ ਕਰੋ",
  )

val orStrings =
  AppStrings(
    appName = "TrustCall",
    languageLabel = "ଭାଷା",
    chooseLanguageTitle = "ଭାଷା ବାଛନ୍ତୁ",
    backToHome = "← ହୋମକୁ ଫେରନ୍ତୁ",
    guardOnTitle = "ସୁରକ୍ଷା ଚାଲୁ ଅଛି",
    guardOnSub = "କଲ୍‌ରେ ଠକେଇ ଯାଞ୍ଚ କରିବାକୁ ପ୍ରସ୍ତୁତ",
    guardOffTitle = "ସୁରକ୍ଷା ବନ୍ଦ ଅଛି",
    guardOffSub = "ଠକେଇ କଲ୍ ସୁରକ୍ଷା ବର୍ତ୍ତମାନ ବନ୍ଦ ଅଛି",
    guardTurnOnBtn = "ସୁରକ୍ଷା ଚାଲୁ କରନ୍ତୁ",
    startDemoCall = "ଡେମୋ କଲ୍ ଆରମ୍ଭ କରନ୍ତୁ",
    liveMicMode = "ଲାଇଭ୍ ମାଇକ୍ ମୋଡ୍",
    voiceCommandsBtn = "ଭଏସ୍ କମାଣ୍ଡ",
    voiceCommandsListening = "ଶୁଣୁଛି... କମାଣ୍ଡ କୁହନ୍ତୁ",
    voiceCommandsList =
      "କୁହନ୍ତୁ: \"ଡିଜିଟାଲ୍ ଆରେଷ୍ଟ\", \"ବ୍ୟାଙ୍କ କଲ୍\", \"କୁରିଅର୍\", \"ଫ୍ୟାମିଲି କଲ୍\", \"ଫୋନ୍ କାଟ\", କିମ୍ବା \"ଏହି କଲ୍ ସତ କି\".",
    seeVoiceCommandsBtn = "ସବୁ ଭଏସ୍ କମାଣ୍ଡ ଦେଖନ୍ତୁ",
    voiceModalTitle = "ଭଏସ୍ କମାଣ୍ଡଗୁଡ଼ିକ",
    voiceModalSubtitle = "ହୋମ୍‌ରେ \"ଭଏସ୍ କମାଣ୍ଡ\" ଦବାନ୍ତୁ କିମ୍ବା କଲ୍ ସମୟରେ କୁହନ୍ତୁ:",
    voiceModalSpeakBtn = "କମାଣ୍ଡ କୁହନ୍ତୁ",
    voiceModalCloseBtn = "ବନ୍ଦ କରନ୍ତୁ",
    voiceModalWhenAnytime = "ହୋମ୍‌ରେ ବ୍ୟବହାର କରନ୍ତୁ",
    voiceModalWhenInCall = "କଲ୍ ସମୟରେ ବ୍ୟବହାର କରନ୍ତୁ",
    voiceCommandGuide =
      listOf(
        VoiceCommandGuideItem(
          command = VoiceCommand.START_A,
          phrase = "\"ଡିଜିଟାଲ୍ ଆରେଷ୍ଟ\"",
          description = "ଡେମୋ A: ନକଲି ସିବିଆଇ ସାଇବର ସେଲ୍ ଧମକ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_B,
          phrase = "\"ବ୍ୟାଙ୍କ କଲ୍\" କିମ୍ବା \"ବ୍ୟାଙ୍କ କେୱାଇସି\"",
          description = "ଡେମୋ B: ଆକାଉଣ୍ଟ ବନ୍ଦ ଓ ରିମୋଟ୍ ଆପ୍ ଠକେଇ",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_C,
          phrase = "\"କୁରିଅର୍\"",
          description = "ଡେମୋ C: କଷ୍ଟମ୍ସ ପାର୍ସଲ୍ ଓ ୟୁପିଆଇ ଜରିମାନା",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.START_D,
          phrase = "\"ଫ୍ୟାମିଲି କଲ୍\"",
          description = "ଡେମୋ D: ପୁଅ ସହିତ ସୁରକ୍ଷିତ କଥାବାର୍ତ୍ତା",
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.IS_REAL,
          phrase = "\"ଏହି କଲ୍ ସତ କି?\"",
          description = "ବର୍ତ୍ତମାନ କଲ୍‌ର ବିପଦ ସ୍ତର ବଡ଼ ପାଟିରେ କୁହେ",
          duringCallOnly = true,
        ),
        VoiceCommandGuideItem(
          command = VoiceCommand.HANG_UP,
          phrase = "\"ଫୋନ୍ କାଟ\" କିମ୍ବା \"କଲ୍ ବନ୍ଦ କର\"",
          description = "କଲ୍ ବନ୍ଦ କରି ସାରାଂଶ ସ୍କ୍ରିନ୍ ଖୋଲେ",
          duringCallOnly = true,
        ),
      ),
    privacyBanner = "ଅଡିଓ ଆପଣଙ୍କ ଫୋନ୍‌ରେ ହିଁ ରହେ। କିଛି ବି ଅପଲୋଡ୍ ହୁଏ ନାହିଁ।",
    prototypeNote = "ପ୍ରୋଟୋଟାଇପ୍: ଅସଲ ଫୋନ୍‌ରେ ଏହା କଲ୍ ସମୟରେ ସିଧାସଳଖ କାମ କରିବ।",
    chooseDemoTitle = "ଡେମୋ କଲ୍ ବାଛନ୍ତୁ",
    scenarios =
      mapOf(
        ScenarioId.A to ScenarioCopy("ଡିଜିଟାଲ୍ ଆରେଷ୍ଟ", "ନକଲି ସିବିଆଇ ସାଇବର ସେଲ୍ ଧମକ"),
        ScenarioId.B to ScenarioCopy("ବ୍ୟାଙ୍କ କେୱାଇସି", "ଆକାଉଣ୍ଟ ବନ୍ଦ ଓ ଆପ୍ ଜାଲ"),
        ScenarioId.C to ScenarioCopy("କୁରିଅର୍ ଜରିମାନା", "କଷ୍ଟମ୍ସ ପାର୍ସଲ୍ ଓ ୟୁପିଆଇ ଦାବି"),
        ScenarioId.D to ScenarioCopy("ପରିବାର କଲ୍ (ସୁରକ୍ଷିତ)", "ପୁଅ ସହିତ ସାଧାରଣ କଥା"),
      ),
    liveCallDemoTitle = "ଡେମୋ କଲ୍",
    liveCallMicTitle = "ଲାଇଭ୍ ମାଇକ୍ ମୋଡ୍",
    listeningLiveStatus = "ମାଇକ୍ ଶୁଣୁଛି... କଲର୍ ଭଳି କୁହନ୍ତୁ।",
    pausedStatus = "କଲ୍ ଯାଞ୍ଚ ଅଟକାଯାଇଛି।",
    transcriptWaiting = "କଥା ପାଇଁ ଅପେକ୍ଷା କରାଯାଉଛି...",
    manualInputLabel = "କଲର୍ ଯାହା କହିଲେ ତାହା ଲେଖନ୍ତୁ",
    manualInputPlaceholder = "ଉଦା: ଏବେ ହିଁ ଆପଣଙ୍କ ଓଟିପି କୁହନ୍ତୁ",
    manualSubmitBtn = "ଯାଞ୍ଚ କରନ୍ତୁ",
    pauseBtn = "ଅଟକାନ୍ତୁ",
    resumeBtn = "ଚାଲୁ ରଖନ୍ତୁ",
    endCallBtn = "କଲ୍ ବନ୍ଦ କରନ୍ତୁ",
    isCallRealBtn = "ଏହି କଲ୍ ସତ କି?",
    stressLevelHeading = "ଚାପ ସ୍ତର",
    stressLevels =
      mapOf(
        StressLevel.NORMAL to "ସାଧାରଣ",
        StressLevel.ELEVATED to "ଅଧିକ",
        StressLevel.HIGH to "ଅତ୍ୟଧିକ ଚାପ",
      ),
    stressReasons =
      mapOf(
        StressReason.NONE to "ଶାନ୍ତ କଥାବାର୍ତ୍ତା ଗତି",
        StressReason.FAST_PACE to "ଅସ୍ୱାଭାବିକ ଭାବେ ଦ୍ରୁତ କହୁଛନ୍ତି",
        StressReason.LOUD_TENSE to "ଉଚ୍ଚ କିମ୍ବା ଚାପଗ୍ରସ୍ତ ସ୍ୱର",
        StressReason.PRESSURE_CADENCE to "ତରତର ଓ ଚାପପୂର୍ଣ୍ଣ ସ୍ୱର",
        StressReason.FAST_AND_STRESSED to "ଦ୍ରୁତ ଗତି ଓ ଚାପଗ୍ରସ୍ତ ସ୍ୱର",
      ),
    stressPaceWaiting = "ସ୍ୱର ଗତି ଯାଞ୍ଚ ହେଉଛି...",
    stressPaceUnit = "ଶବ୍ଦ/ମି",
    stressCalmAdvice = "କଲର୍ ତରତର ବା ଚାପ ପକାଉଛନ୍ତି — ଭୟ କରନ୍ତୁ ନାହିଁ।",
    levels =
      mapOf(
        RiskLevel.SAFE to "ସୁରକ୍ଷିତ",
        RiskLevel.CAREFUL to "ସାବଧାନ",
        RiskLevel.DANGER to "ବିପଦ",
      ),
    categories =
      mapOf(
        ScamCategory.SECRET_CODE to "ଗୁପ୍ତ କୋଡ୍ (OTP/PIN)",
        ScamCategory.MONEY_REQUEST to "ଟଙ୍କା ଦାବି",
        ScamCategory.REMOTE_ACCESS to "ରିମୋଟ୍ ଆକ୍ସେସ୍ ଆପ୍",
        ScamCategory.SECRECY to "ଲୁଚାଇ ରଖିବାକୁ ଚାପ",
        ScamCategory.URGENCY to "ତରତର / ଭୟ",
        ScamCategory.FAKE_AUTHORITY to "ନକଲି ଅଧିକାରୀ",
      ),
    carefulTitle = "ସାବଧାନ!",
    carefulBody = "ସାବଧାନ। ଏହି କଲ୍‌ରେ ଠକେଇର ଲକ୍ଷଣ ଅଛି। କୌଣସି କୋଡ୍ ଦିଅନ୍ତୁ ନାହିଁ।",
    dangerTitle = "ବିପଦ — ଠକେଇ ସତର୍କତା!",
    dangerBody =
      "ଅଟକନ୍ତୁ। ଏହା ଠକେଇ ଭଳି ଲାଗୁଛି। ଓଟିପି କୁହନ୍ତୁ ନାହିଁ। ଟଙ୍କା ପଠାନ୍ତୁ ନାହିଁ। ଏବେ ହିଁ ଫୋନ୍ କାଟନ୍ତୁ।",
    hangUpBtn = "ଫୋନ୍ କାଟନ୍ତୁ",
    callHelpline1930Btn = "ସାଇବର କ୍ରାଇମ୍ ହେଲ୍ପଲାଇନ୍ (1930) କୁ କଲ୍ କରନ୍ତୁ",
    knowCallerBtn = "ମୁଁ ଏହି କଲର୍‌ଙ୍କୁ ଜାଣେ",
    familyAlertBadge = "ପରିବାରକୁ ଆଲର୍ଟ ପଠାଗଲା",
    familyAlertText =
      "ରୋହନଙ୍କୁ ବାର୍ତ୍ତା: ଆପଣଙ୍କ ମାଆ ଠକେଇ କଲ୍‌ରେ ଥାଇପାରନ୍ତି। ଦୟାକରି ଏବେ ହିଁ ଫୋନ୍ କରନ୍ତୁ।",
    familyAlertDismiss = "ଠିକ୍ ଅଛି",
    verdicts =
      mapOf(
        RiskLevel.SAFE to "ଏପର୍ଯ୍ୟନ୍ତ ଠକେଇର ଲକ୍ଷଣ ଦେଖାଯାଇ ନାହିଁ, କିନ୍ତୁ ଓଟିପି କାହାକୁ ଦିଅନ୍ତୁ ନାହିଁ।",
        RiskLevel.CAREFUL to "ସାବଧାନ। ଏହି କଲ୍‌ରେ କିଛି ଠକେଇର ଲକ୍ଷଣ ଅଛି।",
        RiskLevel.DANGER to "ଏହା ଠକେଇ ଭଳି ଲାଗୁଛି। ଏବେ ହିଁ ଫୋନ୍ କାଟନ୍ତୁ।",
      ),
    summaryTitle = "କଲ୍ ସାରାଂଶ",
    readAloudBtn = "ବଡ଼ ପାଟିରେ ପଢ଼ନ୍ତୁ",
    signalsHeading = "ଧରାପଡ଼ିଥିବା ସଙ୍କେତ",
    noSignalsText = "ଏହି କଲ୍‌ରେ କୌଣସି ଠକେଇ ସଙ୍କେତ ମିଳିନାହିଁ।",
    phrasesLabel = "ସନ୍ଦେହଜନକ ଶବ୍ଦ: ",
    tipsHeading = "ସୁରକ୍ଷାର ୩ଟି ନିୟମ",
    tips =
      listOf(
        "କେବେ ବି ଆପଣଙ୍କ OTP, PIN, CVV କିମ୍ବା ପାସୱାର୍ଡ କାହାକୁ କୁହନ୍ତୁ ନାହିଁ।",
        "ପୋଲିସ୍, ସିବିଆଇ, କଷ୍ଟମ୍ସ ବା ବ୍ୟାଙ୍କ କେବେ କଲ୍‌ରେ ଟଙ୍କା ମାଗନ୍ତି ନାହିଁ।",
        "ଭୟ ବା ଚାପ ଲାଗିଲେ ଫୋନ୍ କାଟି ୧୯୩୦ରେ କଲ୍ କରନ୍ତୁ।",
      ),
    recentCallsHeading = "ସାମ୍ପ୍ରତିକ କଲ୍",
    noRecentCalls = "ଏପର୍ଯ୍ୟନ୍ତ କୌଣସି କଲ୍ ନାହିଁ।",
    filterAll = "ସବୁ",
    noFilteredCalls = "ଏହି ବର୍ଗରେ କୌଣସି କଲ୍ ନାହିଁ।",
    statsHeading = "ଗତ ୩୦ ଦିନର ସାରାଂଶ",
    totalCallsLabel = "ମୋଟ କଲ୍",
    noStatsCalls = "ଗତ ୩୦ ଦିନରେ କୌଣସି କଲ୍ ରେକର୍ଡ ହୋଇନାହିଁ।",
    themeLight = "ଲାଇଟ୍",
    themeDark = "ଡାର୍କ",
    micDenied =
      "ମାଇକ୍ ଅନୁମତି ଦିଆଯାଇ ନାହିଁ। ଆପଣ ତଳେ ଲେଖିପାରିବେ କିମ୍ବା ଡେମୋ କଲ୍ ଚଳାଇପାରିବେ।",
    micUnsupported =
      "ଏହି ଡିଭାଇସ୍‌ରେ ଭଏସ୍ ଚିହ୍ନଟ ଉପଲବ୍ଧ ନାହିଁ। ତଳେ ଲେଖି କିମ୍ବା ଡେମୋ କଲ୍‌ରେ ଯାଞ୍ଚ କରନ୍ତୁ।",
    unclearSpeech = "କ୍ଷମା କରିବେ, ସ୍ପଷ୍ଟ ଶୁଣାଗଲା ନାହିଁ। ଦୟାକରି ପୁଣି କୁହନ୍ତୁ।",
    noActiveCall = "ବର୍ତ୍ତମାନ କୌଣସି କଲ୍ ଚାଲୁ ନାହିଁ।",
    voiceFallbackNotice =
      "ଏହି ଡିଭାଇସ୍‌ରେ ଓଡ଼ିଆ ସ୍ୱର ଉପଲବ୍ଧ ନାହିଁ — ଇଂରାଜୀ ସ୍ୱର ବ୍ୟବହାର ହେଉଛି।",
    heardCommandPrefix = "ଶୁଣାଗଲା: ",
    transcribeAudioBtn = "ଅଡିଓ ଲେଖନ୍ତୁ",
    transcribeTitle = "ଅଡିଓ ଟ୍ରାନ୍ସକ୍ରିପସନ୍",
    transcribeSubtitle = "ମାଇକ୍‌ରୁ କଥା ରେକର୍ଡ କରି ଲେଖାରେ ପରିଣତ କରନ୍ତୁ।",
    transcribeModelBadge = "ମଡେଲ୍: gemini-3.5-transcribe",
    transcribeFirebaseNotice =
      "ଲାଇଭ୍ Gemini AI ପାଇଁ Firebase ଆବଶ୍ୟକ। ତଳେ ନମୁନା ଦେଖାଯାଇଛି।",
    transcribeStartBtn = "ରେକର୍ଡିଂ ଆରମ୍ଭ କରନ୍ତୁ",
    transcribeStopBtn = "ଅଟକାଇ ଲେଖନ୍ତୁ",
    transcribeClearBtn = "ସଫା କରନ୍ତୁ",
    transcribeRecordingStatus = "ମାଇକ୍‌ରୁ ରେକର୍ଡ ହେଉଛି... ସ୍ପଷ୍ଟ କୁହନ୍ତୁ।",
    transcribeLoadingStatus = "gemini-3.5-transcribe ଦ୍ୱାରା ଲେଖାଯାଉଛି...",
    transcribeIdleHint = "ଆରମ୍ଭ କରିବାକୁ \"ରେକର୍ଡିଂ ଆରମ୍ଭ କରନ୍ତୁ\" ଦବାନ୍ତୁ।",
    transcribeResultHeading = "ଟ୍ରାନ୍ସକ୍ରିପସନ୍ ଫଳାଫଳ",
    transcribeSampleNotice = "ନମୁନା ଉତ୍ତର — ଲାଇଭ୍ Gemini AI ପାଇଁ Firebase ଚାଲୁ କରନ୍ତୁ।",
    transcribeEmptyAudioError = "କୌଣସି ଅଡିଓ ରେକର୍ଡ ହୋଇନାହିଁ। ଅତିକମରେ ୧ ସେକେଣ୍ଡ କୁହନ୍ତୁ।",
    transcribeRecorderError = "ଏହି ଡିଭାଇସ୍‌ରେ ମାଇକ୍ ରେକର୍ଡର ଆରମ୍ଭ ହୋଇପାରିଲା ନାହିଁ।",
    transcribeScamCheckLabel = "ଲେଖାରେ ଠକେଇ ଯାଞ୍ଚ:",
    emergencySosBtn = "ଜରୁରୀ SOS",
    emergencySosSmsSub = "%sଙ୍କୁ ତୁରନ୍ତ SMS ପଠାନ୍ତୁ",
    emergencySosCallSub = "%sଙ୍କୁ ଏବେ କଲ୍ କରନ୍ତୁ",
    sosCardTitle = "ଜରୁରୀ SOS ଯୋଗାଯୋଗ",
    sosEditBtn = "ବଦଳାନ୍ତୁ",
    sosDialogTitle = "ଜରୁରୀ SOS ସେଟିଂସ୍",
    sosNameLabel = "ନାମ",
    sosPhoneLabel = "ଫୋନ୍ ନମ୍ବର",
    sosActionLabel = "SOS ପଦକ୍ଷେପ",
    sosActionSms = "SOS SMS ପଠାନ୍ତୁ",
    sosActionCall = "ଫୋନ୍ କଲ୍ କରନ୍ତୁ",
    sosSaveBtn = "ସେଭ୍",
    sosCancelBtn = "ବାତିଲ୍",
    sosTriggeredSms = "%s (%s) ପାଇଁ ଜରୁରୀ SOS SMS ପ୍ରସ୍ତୁତ।",
    sosTriggeredCall = "%s (%s)ଙ୍କୁ ଜରୁରୀ କଲ୍ ଖୋଲାଯାଉଛି...",
    sosNoAppFallback = "%s (%s) ପାଇଁ SOS ପ୍ରସ୍ତୁତ। SMS କିମ୍ବା ଫୋନ୍ ଆପ୍ ନାହିଁ।",
    sosMessageTemplate =
      "TrustCall SOS: ମୋତେ ଏକ କଲ୍‌ରେ ଅସୁରକ୍ଷିତ ଲାଗୁଛି (ସ୍ଥିତି: %s, %d/100)। ଦୟାକରି ତୁରନ୍ତ ଫୋନ୍ କରନ୍ତୁ!",
    sosInvalidPhoneError = "ଦୟାକରି ଏକ ସଠିକ୍ ଫୋନ୍ ନମ୍ବର ଦିଅନ୍ତୁ।",
    transcriptHeading = "ଲାଇଭ୍ କଥାବାର୍ତ୍ତା",
    privacyModeBtn = "ପ୍ରାଇଭେସି ମୋଡ୍",
    privacyModeOn = "ପ୍ରାଇଭେସି: ଚାଲୁ",
    privacyModeOff = "ପ୍ରାଇଭେସି: ବନ୍ଦ",
    privacyTapToReveal = "ଗୋପନୀୟତା ପାଇଁ ଲେଖା ଅସ୍ପଷ୍ଟ ଅଛି। ଦେଖିବାକୁ ଟ୍ୟାପ୍ କରନ୍ତୁ",
    privacyHideAgain = "ପୁଣି ଅସ୍ପଷ୍ଟ କରନ୍ତୁ",
  )

val bnDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "নমস্কার, আমি সিবিআই সাইবার সেল থেকে বলছি।",
        "আপনার নামের পার্সেলে বেআইনি জিনিস পাওয়া গেছে। আপনি ডিজিটাল অ্যারেস্টে আছেন।",
        "ফোন কাটবেন না এবং পরিবারকেও কাউকে বলবেন না।",
        "অবিলম্বে নিরাপদ অ্যাকাউন্টে টাকা ট্রান্সফার করুন।",
        "এখনই আসা ওটিপি বলুন। এটি শেষ সতর্কতা।",
      ),
    ScenarioId.B to
      listOf(
        "আমি হেড অফিস থেকে ব্যাংক অফিসার বলছি।",
        "আপনার কেওয়াইসি শেষ হয়ে গেছে, আজই আপনার অ্যাকাউন্ট বন্ধ হয়ে যাবে।",
        "সাহায্যের জন্য এই কুইক সাপোর্ট অ্যাপ ডাউনলোড করুন।",
        "এখন আপনার ওটিপি এবং কার্ড পিন বলুন।",
      ),
    ScenarioId.C to
      listOf(
        "এটি কুরিয়ার কোম্পানি থেকে কল। আপনার পার্সেল কাস্টমসে আটকে আছে।",
        "আপনাকে এখনই ইউপিআই দিয়ে ৪,৫০০ টাকা জরিমানা দিতে হবে।",
        "এই নম্বরে টাকা পাঠান এবং কাউকে বলবেন না।",
      ),
    ScenarioId.D to
      listOf(
        "হ্যালো মা, কেমন আছো?",
        "আমি রবিবার বাড়ি আসব। রাতের খাবারে কী রান্না করব?",
        "বাজার থেকে মিষ্টি নিয়ে এসো। সাবধানে থেকো, বাই।",
      ),
  )

val paDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "ਸਤ ਸ੍ਰੀ ਅਕਾਲ, ਮੈਂ ਸੀਬੀਆਈ ਸਾਈਬਰ ਸੈੱਲ ਤੋਂ ਬੋਲ ਰਿਹਾ ਹਾਂ।",
        "ਤੁਹਾਡੇ ਨਾਮ ਦੇ ਪਾਰਸਲ ਵਿੱਚ ਗੈਰ-ਕਾਨੂੰਨੀ ਸਮਾਨ ਹੈ। ਤੁਸੀਂ ਡਿਜੀਟਲ ਅਰੈਸਟ ਵਿੱਚ ਹੋ।",
        "ਫੋਨ ਨਾ ਕੱਟੋ ਅਤੇ ਪਰਿਵਾਰ ਨੂੰ ਵੀ ਕਿਸੇ ਨੂੰ ਨਾ ਦੱਸੋ।",
        "ਤੁਰੰਤ ਸੁਰੱਖਿਅਤ ਖਾਤੇ ਵਿੱਚ ਪੈਸੇ ਟ੍ਰਾਂਸਫਰ ਕਰੋ।",
        "ਹੁਣੇ ਆਇਆ ਓਟੀਪੀ ਦੱਸੋ। ਇਹ ਆਖਰੀ ਚੇਤਾਵਨੀ ਹੈ।",
      ),
    ScenarioId.B to
      listOf(
        "ਮੈਂ ਹੈੱਡ ਆਫਿਸ ਤੋਂ ਬੈਂਕ ਅਧਿਕਾਰੀ ਬੋਲ ਰਿਹਾ ਹਾਂ।",
        "ਤੁਹਾਡਾ ਕੇਵਾਈਸੀ ਖਤਮ ਹੋ ਗਿਆ ਹੈ, ਅੱਜ ਹੀ ਤੁਹਾਡਾ ਖਾਤਾ ਬੰਦ ਹੋ ਜਾਵੇਗਾ।",
        "ਮਦਦ ਲਈ ਇਹ ਕੁਇੱਕ ਸਪੋਰਟ ਐਪ ਡਾਊਨਲੋਡ ਕਰੋ।",
        "ਹੁਣ ਆਪਣਾ ਓਟੀਪੀ ਅਤੇ ਕਾਰਡ ਪਿੰਨ ਦੱਸੋ।",
      ),
    ScenarioId.C to
      listOf(
        "ਇਹ ਕੂਰੀਅਰ ਕੰਪਨੀ ਤੋਂ ਕਾਲ ਹੈ। ਤੁਹਾਡਾ ਪਾਰਸਲ ਕਸਟਮ ਵਿੱਚ ਫਸਿਆ ਹੋਇਆ ਹੈ।",
        "ਤੁਹਾਨੂੰ ਹੁਣੇ ਯੂਪੀਆਈ ਰਾਹੀਂ 4,500 ਰੁਪਏ ਜੁਰਮਾਨਾ ਭਰਨਾ ਪਵੇਗਾ।",
        "ਇਸ ਨੰਬਰ 'ਤੇ ਪੈਸੇ ਭੇਜੋ ਅਤੇ ਕਿਸੇ ਨੂੰ ਨਾ ਦੱਸੋ।",
      ),
    ScenarioId.D to
      listOf(
        "ਹੈਲੋ ਮੰਮੀ, ਕਿਵੇਂ ਹੋ?",
        "ਮੈਂ ਐਤਵਾਰ ਨੂੰ ਘਰ ਆਵਾਂਗਾ। ਰਾਤ ਦੇ ਖਾਣੇ ਵਿੱਚ ਕੀ ਬਣਾਈਏ?",
        "ਬਾਜ਼ਾਰ ਤੋਂ ਮਠਿਆਈ ਲੈ ਆਉਣਾ। ਧਿਆਨ ਰੱਖਣਾ, ਬਾਏ।",
      ),
  )

val orDemoScripts: Map<ScenarioId, List<String>> =
  mapOf(
    ScenarioId.A to
      listOf(
        "ନମସ୍କାର, ମୁଁ ସିବିଆଇ ସାଇବର ସେଲ୍‌ରୁ କହୁଛି।",
        "ଆପଣଙ୍କ ନାମର ପାର୍ସଲ୍‌ରେ ବେଆଇନ ଜିନିଷ ଅଛି। ଆପଣ ଡିଜିଟାଲ୍ ଆରେଷ୍ଟରେ ଅଛନ୍ତି।",
        "ଫୋନ୍ କାଟନ୍ତୁ ନାହିଁ ଏବଂ ପରିବାରକୁ ବି କାହାକୁ କୁହନ୍ତୁ ନାହିଁ।",
        "ତୁରନ୍ତ ସୁରକ୍ଷିତ ଖାତାକୁ ଟଙ୍କା ଟ୍ରାନ୍ସଫର କରନ୍ତୁ।",
        "ଏବେ ଆସିଥିବା ଓଟିପି କୁହନ୍ତୁ। ଏହା ଶେଷ ଚେତାବନୀ।",
      ),
    ScenarioId.B to
      listOf(
        "ମୁଁ ହେଡ୍ ଅଫିସ୍‌ରୁ ବ୍ୟାଙ୍କ ଅଫିସର କହୁଛି।",
        "ଆପଣଙ୍କ କେୱାଇସି ସରିଯାଇଛି, ଆଜି ହିଁ ଆପଣଙ୍କ ଖାତା ବନ୍ଦ ହୋଇଯିବ।",
        "ସାହାଯ୍ୟ ପାଇଁ ଏହି କ୍ୱିକ୍ ସପୋର୍ଟ ଆପ୍ ଡାଉନଲୋଡ୍ କରନ୍ତୁ।",
        "ଏବେ ଆପଣଙ୍କ ଓଟିପି ଏବଂ କାର୍ଡ ପିନ୍ କୁହନ୍ତୁ।",
      ),
    ScenarioId.C to
      listOf(
        "ଏହା କୁରିଅର୍ କମ୍ପାନୀରୁ କଲ୍। ଆପଣଙ୍କ ପାର୍ସଲ୍ କଷ୍ଟମ୍ସରେ ଅଟକିଛି।",
        "ଆପଣଙ୍କୁ ଏବେ ହିଁ ୟୁପିଆଇ ଦ୍ୱାରା 4,500 ଟଙ୍କା ଜରିମାନା ଦେବାକୁ ହେବ।",
        "ଏହି ନମ୍ବରରେ ଟଙ୍କା ପଠାନ୍ତୁ ଏବଂ କାହାକୁ କୁହନ୍ତୁ ନାହିଁ।",
      ),
    ScenarioId.D to
      listOf(
        "ହ্যালୋ ବୋଉ, କେମିତି ଅଛ?",
        "ମୁଁ ରବିବାର ଘରକୁ ଆସିବି। ରାତି ଖାଇବାରେ କ'ଣ ରାନ୍ଧିବା?",
        "ବଜାରରୁ ମିଠା ନେଇଆସିବ। ଯତ୍ନ ନେବ, ବାଏ।",
      ),
  )

val bnPaOrStringsByLang: Map<AppLang, AppStrings> =
  mapOf(AppLang.BN to bnStrings, AppLang.PA to paStrings, AppLang.OR to orStrings)
val bnPaOrScriptsByLang: Map<AppLang, Map<ScenarioId, List<String>>> =
  mapOf(AppLang.BN to bnDemoScripts, AppLang.PA to paDemoScripts, AppLang.OR to orDemoScripts)
