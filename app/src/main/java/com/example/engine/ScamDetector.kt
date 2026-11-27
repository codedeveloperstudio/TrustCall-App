package com.example.engine

import com.example.model.MatchSpan
import com.example.model.RiskLevel
import com.example.model.ScamCategory
import com.example.model.VoiceCommand

object ScamDetector {
  private data class RuleSpec(
    val category: ScamCategory,
    val latinRegexes: List<Regex>,
    val regionalKeywords: List<String>,
  )

  private fun compileLatin(kw: String): Regex {
    val pattern =
      kw.trim()
        .split(Regex("\\s+"))
        .joinToString("\\s+") { Regex.escape(it) }
    return Regex("\\b$pattern\\b", setOf(RegexOption.IGNORE_CASE))
  }

  private val rules: List<RuleSpec> =
    listOf(
      RuleSpec(
        category = ScamCategory.SECRET_CODE,
        latinRegexes = listOf("otp", "o t p", "pin", "cvv", "password").map(::compileLatin),
        regionalKeywords =
          listOf(
            // Hindi & Marathi (Devanagari)
            "ओटीपी", "ओ टी पी", "पिन", "पासवर्ड",
            // Telugu
            "ఓటీపీ", "పిన్", "పాస్‌వర్డ్",
            // Tamil
            "ஓடிபி", "பின்", "கடவுச்சொல்",
            // Malayalam
            "ഒടിപി", "പിൻ", "പാസ്‌വേഡ്",
            // Gujarati
            "ઓટીપી", "પિન", "પાસવર્ડ",
            // Kannada
            "ಓಟಿಪಿ", "ಪಿನ್", "ಪಾಸ್‌ವರ್ಡ್",
            // Bengali
            "ওটিপি", "পিন", "পাসওয়ার্ড",
            // Punjabi
            "ਓਟੀਪੀ", "ਪਿੰਨ", "ਪਾਸਵਰਡ",
            // Odia
            "ଓଟିପି", "ପିନ୍", "ପାସୱାର୍ଡ",
          ),
      ),
      RuleSpec(
        category = ScamCategory.MONEY_REQUEST,
        latinRegexes =
          listOf(
              "transfer",
              "send money",
              "pay the fine",
              "fine",
              "upi",
              "safe account",
              "verification amount",
            )
            .map(::compileLatin),
        regionalKeywords =
          listOf(
            // Hindi
            "पैसे भेजो", "जुर्माना", "ट्रांसफर", "सुरक्षित खाता", "यूपीआई",
            // Telugu
            "డబ్బు ట్రాన్స్‌ఫర్", "డబ్బు పంపండి", "జరిమానా", "సురక్షిత ఖాతా", "యూపీఐ",
            // Tamil
            "பணம் மாற்றவும்", "பணம் அனுப்பவும்", "அபராதம்", "பாதுகாப்பான கணக்கு", "யூபிஐ",
            // Malayalam
            "ട്രാൻസ്ഫർ", "പണം അയക്കുക", "പിഴ", "സുരക്ഷിത അക്കൗണ്ട്", "യുപിഐ",
            // Marathi
            "पैसे ट्रान्सफर", "पैसे पाठवा", "दंड", "सुरक्षित खात्यात", "यूपीआय",
            // Gujarati
            "પૈસા ટ્રાન્સફર", "પૈસા મોકલો", "દંડ", "સુરક્ષિત ખાતામાં", "યુપીઆઈ",
            // Kannada
            "ಹಣ ಟ್ರಾನ್ಸ್‌ಫರ್", "ಹಣ ಕಳುಹಿಸಿ", "ದಂಡ", "ಸುರಕ್ಷಿತ ಖಾತೆ", "ಯುಪಿಐ",
            // Bengali
            "টাকা ট্রান্সফার", "টাকা পাঠান", "জরিমানা", "নিরাপদ অ্যাকাউন্ট", "ইউপিআই",
            // Punjabi
            "ਪੈਸੇ ਟ੍ਰਾਂਸਫਰ", "ਪੈਸੇ ਭੇਜੋ", "ਜੁਰਮਾਨਾ", "ਸੁਰੱਖਿਅਤ ਖਾਤੇ", "ਯੂਪੀਆਈ",
            // Odia
            "ଟଙ୍କା ଟ୍ରାନ୍ସଫର", "ଟଙ୍କା ପଠାନ୍ତୁ", "ଜରିମାନା", "ସୁରକ୍ଷିତ ଖାତା", "ୟୁପିଆଇ",
          ),
      ),
      RuleSpec(
        category = ScamCategory.REMOTE_ACCESS,
        latinRegexes =
          listOf("install this", "quick support", "anydesk", "teamviewer", "screen share")
            .map(::compileLatin),
        regionalKeywords =
          listOf(
            // Hindi
            "ऐप डाउनलोड", "क्विक सपोर्ट", "स्क्रीन शेयर",
            // Telugu
            "క్విక్ సపోర్ట్", "యాప్ డౌన్‌లోడ్", "స్క్రీన్ షేర్",
            // Tamil
            "குயிக் சப்போர்ட்", "ஆப்பை டவுன்லோட்", "ஸ்கிரீன் ஷேர்",
            // Malayalam
            "ക്വിക്ക് സപ്പോർട്ട്", "ആപ്പ് ഡൗൺലോഡ്", "സ്ക്രീൻ ഷെയർ",
            // Marathi
            "क्विक सपोर्ट", "अ‍ॅप डाउनलोड", "स्क्रीन शेअर",
            // Gujarati
            "ક્વિક સપોર્ટ", "એપ ડાઉનલોડ", "સ્ક્રીન શેર",
            // Kannada
            "ಕ್ವಿಕ್ ಸಪೋರ್ಟ್", "ಆ್ಯಪ್ ಡೌನ್‌ಲೋಡ್", "ಸ್ಕ್ರೀನ್ ಶೇರ್",
            // Bengali
            "কুইক সাপোর্ট", "অ্যাপ ডাউনলোড", "স্ক্রিন শেয়ার",
            // Punjabi
            "ਕੁਇੱਕ ਸਪੋਰਟ", "ਐਪ ਡਾਊਨਲੋਡ", "ਸਕ੍ਰੀਨ ਸ਼ੇਅਰ",
            // Odia
            "କ୍ୱିକ୍ ସପୋର୍ଟ", "ଆପ୍ ଡାଉନଲୋଡ୍", "ସ୍କ୍ରିନ୍ ସେୟାର୍",
          ),
      ),
      RuleSpec(
        category = ScamCategory.SECRECY,
        latinRegexes =
          listOf("don't tell anyone", "keep this confidential", "do not disconnect")
            .map(::compileLatin),
        regionalKeywords =
          listOf(
            // Hindi
            "किसी को नहीं बताना", "किसी को मत बताना", "कॉल मत काटना",
            // Telugu
            "ఎవరికీ చెప్పవద్దు", "కాల్ కట్ చేయవద్దు",
            // Tamil
            "யாரிடமும் சொல்லாதீர்கள்", "அழைப்பைத் துண்டிக்காதீர்கள்",
            // Malayalam
            "ആരോടും പറയരുത്", "ഫോൺ കട്ട് ചെയ്യരുത്",
            // Marathi
            "कोणाला सांगू नका", "कॉल बंद करू नका",
            // Gujarati
            "કોઈને કહેશો નહીં", "કોલ કાપશો નહીં",
            // Kannada
            "ಯಾರಿಗೂ ಹೇಳಬೇಡಿ", "ಕರೆ ಕಟ್ ಮಾಡಬೇಡಿ",
            // Bengali
            "কাউকে বলবেন না", "ফোন কাটবেন না",
            // Punjabi
            "ਕਿਸੇ ਨੂੰ ਨਾ ਦੱਸੋ", "ਫੋਨ ਨਾ ਕੱਟੋ",
            // Odia
            "କାହାକୁ କୁହନ୍ତୁ ନାହିଁ", "ଫୋନ୍ କାଟନ୍ତୁ ନାହିଁ",
          ),
      ),
      RuleSpec(
        category = ScamCategory.URGENCY,
        latinRegexes =
          listOf("blocked", "arrest", "last warning", "immediately", "right now", "today")
            .map(::compileLatin),
        regionalKeywords =
          listOf(
            // Hindi
            "अभी", "आज ही", "खाता बंद", "अरेस्ट", "गिरफ्तार", "आखिरी चेतावनी",
            // Telugu
            "ఇప్పుడే", "ఈరోజే", "ఖాతా బ్లాక్", "డిజిటల్ అరెస్ట్", "చివరి హెచ్చరిక",
            // Tamil
            "உடனே", "இன்றே", "கணக்கு முடக்கப்படும்", "டிஜிட்டல் அரெஸ்ட்", "கடைசி எச்சரிக்கை",
            // Malayalam
            "ഇപ്പോൾ തന്നെ", "ഇന്നുതന്നെ", "അക്കൗണ്ട് ബ്ലോക്ക്", "ഡിജിറ്റൽ അറസ്റ്റ്", "അവസാന മുന്നറിയിപ്പ്", "ഉടൻ",
            // Marathi
            "आत्ताच", "आजच", "खाते बंद", "डिजिटल अरेस्ट", "शेवटची चेतावणी", "ताबडतोब",
            // Gujarati
            "અત્યારે જ", "આજે જ", "ખાતું બંધ", "ડિજિટલ અરેસ્ટ", "છેલ્લી ચેતવણી", "તરત જ",
            // Kannada
            "ಈಗಲೇ", "ಇಂದೇ", "ಖಾತೆ ಬ್ಲಾಕ್", "ಡಿಜಿಟಲ್ ಅರೆಸ್ಟ್", "ಕೊನೆಯ ಎಚ್ಚರಿಕೆ", "ತಕ್ಷಣವೇ",
            // Bengali
            "এখনই", "আজই", "অ্যাকাউন্ট বন্ধ", "ডিজিটাল অ্যারেস্ট", "শেষ সতর্কতা", "অবিলম্বে",
            // Punjabi
            "ਹੁਣੇ", "ਅੱਜ ਹੀ", "ਖਾਤਾ ਬੰਦ", "ਡਿਜੀਟਲ ਅਰੈਸਟ", "ਆਖਰੀ ਚੇਤਾਵਨੀ", "ਤੁਰੰਤ",
            // Odia
            "ଏବେ ହିଁ", "ଆଜି ହିଁ", "ଖାତା ବନ୍ଦ", "ଡିଜିଟାଲ୍ ଆରେଷ୍ଟ", "ଶେଷ ଚେତାବନୀ", "ତୁରନ୍ତ",
          ),
      ),
      RuleSpec(
        category = ScamCategory.FAKE_AUTHORITY,
        latinRegexes =
          listOf("police", "cbi", "customs", "bank officer", "courier company")
            .map(::compileLatin),
        regionalKeywords =
          listOf(
            // Hindi
            "पुलिस", "सीबीआई", "कस्टम", "बैंक अधिकारी", "कूरियर",
            // Telugu
            "పోలీస్", "సీబీఐ", "కస్టమ్స్", "బ్యాంక్ అధికారి", "కొరియర్",
            // Tamil
            "போலீஸ்", "சிபிஐ", "சுங்க", "வங்கி அதிகாரி", "கூரியர்",
            // Malayalam
            "പോലീസ്", "സിബിഐ", "കസ്റ്റംസ്", "ബാങ്ക് ഉദ്യോഗസ്ഥൻ", "കൊറിയർ",
            // Marathi
            "पोलीस", "सीबीआय", "कस्टम", "बँक अधिकारी", "कुरिअर",
            // Gujarati
            "પોલીસ", "સીબીઆઈ", "કસ્ટમ્સ", "બેંક અધિકારી", "કુરિયર",
            // Kannada
            "ಪೊಲೀಸ್", "ಸಿಬಿಐ", "ಕಸ್ಟಮ್ಸ್", "ಬ್ಯಾಂಕ್ ಅಧಿಕಾರಿ", "ಕೊರಿಯರ್",
            // Bengali
            "পুলিশ", "সিবিআই", "কাস্টমস", "ব্যাংক অফিসার", "কুরিয়ার",
            // Punjabi
            "ਪੁਲਿਸ", "ਸੀਬੀਆਈ", "ਕਸਟਮ", "ਬੈਂਕ ਅਧਿਕਾਰੀ", "ਕੂਰੀਅਰ",
            // Odia
            "ପୋଲିସ୍", "ସିବିଆଇ", "କଷ୍ଟମ୍ସ", "ବ୍ୟାଙ୍କ ଅଫିସର", "କୁରିଅର୍",
          ),
      ),
    )

  fun analyzeLine(text: String): List<MatchSpan> {
    val lower = text.lowercase()
    val matches = mutableListOf<MatchSpan>()

    for (rule in rules) {
      for (rx in rule.latinRegexes) {
        for (m in rx.findAll(lower)) {
          val start = m.range.first
          val end = m.range.last + 1
          matches.add(MatchSpan(rule.category, text.substring(start, end), start, end))
        }
      }
      for (kw in rule.regionalKeywords) {
        var idx = lower.indexOf(kw, 0)
        while (idx >= 0) {
          val end = idx + kw.length
          matches.add(MatchSpan(rule.category, text.substring(idx, end), idx, end))
          idx = lower.indexOf(kw, end)
        }
      }
    }
    return matches
  }

  fun mergeIntervals(matches: List<MatchSpan>): List<IntRange> {
    if (matches.isEmpty()) return emptyList()
    val sorted = matches.sortedWith(compareBy<MatchSpan> { it.start }.thenByDescending { it.end })
    val merged = mutableListOf<IntRange>()
    var currStart = sorted[0].start
    var currEnd = sorted[0].end
    for (i in 1 until sorted.size) {
      val m = sorted[i]
      if (m.start <= currEnd) {
        if (m.end > currEnd) currEnd = m.end
      } else {
        merged.add(currStart until currEnd)
        currStart = m.start
        currEnd = m.end
      }
    }
    merged.add(currStart until currEnd)
    return merged
  }

  fun computeRiskLevel(score: Int): RiskLevel =
    when {
      score >= 70 -> RiskLevel.DANGER
      score >= 30 -> RiskLevel.CAREFUL
      else -> RiskLevel.SAFE
    }

  private val cmdDigitalArrest =
    Regex(
      """digital\s*arrest|डिजिटल\s*अरेस्ट|డిజిటల్\s*అరెస్ట్|டிஜிட்டல்\s*அரெஸ்ட்|ഡിജിറ്റൽ\s*അറസ്റ്റ്|ડિજિટલ\s*અરેસ્ટ|ಡಿಜಿಟಲ್\s*ಅರೆಸ್ಟ್|ডিজিটাল\s*অ্যারেস্ট|ਡਿਜੀਟਲ\s*ਅਰੈਸਟ|ଡିଜିଟାଲ୍\s*ଆରେଷ୍ଟ""",
      RegexOption.IGNORE_CASE,
    )
  private val cmdBank =
    Regex(
      """bank\s*(call|kyc)|बैंक\s*(कॉल|केवाईसी|अधिकारी)|बँक\s*(कॉल|केवायसी)|బ్యాంక్\s*(కాల్|కేవైసీ)|வங்கி\s*(அழைப்பு|கேஒய்சி)|ബാങ്ക്\s*(കോൾ|കെവൈസി)|બેંક\s*(કોલ|કેવાયસી)|ಬ್ಯಾಂಕ್\s*(ಕರೆ|ಕೆವೈಸಿ)|ব্যাংক\s*(কল|কেওয়াইসি)|ਬੈਂਕ\s*(ਕਾਲ|ਕੇਵਾਈਸੀ)|ବ୍ୟାଙ୍କ\s*(କଲ୍|କେୱାଇସି)""",
      RegexOption.IGNORE_CASE,
    )
  private val cmdCourier =
    Regex(
      """courier|कूरियर|कुरिअर|కొరియర్|கூரியர்|കൊറിയർ|કુરિયર|ಕೊರಿಯರ್|কুরিয়ার|ਕੂਰੀਅਰ|କୁରିଅର୍""",
      RegexOption.IGNORE_CASE,
    )
  private val cmdFamily =
    Regex(
      """family(\s*call)?|फैमिली\s*कॉल|परिवार|फॅमिली\s*कॉल|ఫ్యామిలీ\s*కాల్|குடும்ப\s*அழைப்பு|ഫാമിലി\s*കോൾ|ફેમિલી\s*કોલ|ಕುಟುಂಬದ\s*ಕರೆ|ফ্যামিলি\s*কল|ਫੈਮਿਲੀ\s*ਕਾਲ|ଫ୍ୟାମିଲି\s*କଲ୍""",
      RegexOption.IGNORE_CASE,
    )
  private val cmdHangUp =
    Regex(
      """hang\s*up|end\s*call|cut\s*(the\s*)?call|फ़ोन\s*काट|फोन\s*काट|कॉल\s*काट|फोन\s*बंद|कॉल\s*बंद|ఫోన్\s*కట్|కాల్\s*కట్|அழைப்பைத்\s*துண்டி|போனை\s*கட்|ഫോൺ\s*കട്ട്|കോൾ\s*നിർത്തൂ|ફોન\s*કાપો|કોલ\s*બંધ|ಫೋನ್\s*ಕಟ್|ಕರೆ\s*ನಿಲ್ಲಿಸು|ফোন\s*কাটো|কল\s*বন্ধ|ਫੋਨ\s*ਕੱਟੋ|ਕਾਲ\s*ਬੰਦ|ଫୋନ୍\s*କାଟ|କଲ୍\s*ବନ୍ଦ""",
      RegexOption.IGNORE_CASE,
    )
  private val cmdIsReal =
    Regex(
      """is\s*this\s*call\s*real|call\s*real|क्या\s*यह\s*कॉल\s*सही\s*है|कॉल\s*सही\s*है|हा\s*कॉल\s*खरा\s*आहे\s*का|ఈ\s*కాల్\s*నిజమేనా|இந்த\s*அழைப்பு\s*உண்மையா|ഈ\s*കോൾ\s*ശരിയാണോ|શું\s*આ\s*કોલ\s*સાચો\s*છે|ಈ\s*ಕರೆ\s*ನಿಜವೇ|এই\s*কল\s*কি\s*আসল|ਕੀ\s*ਇਹ\s*ਕਾਲ\s*ਸਹੀ\s*ਹੈ|ଏହି\s*କଲ୍\s*ସତ\s*କି""",
      RegexOption.IGNORE_CASE,
    )

  fun matchVoiceCommand(raw: String): VoiceCommand? {
    val text = raw.trim().lowercase()
    if (text.isEmpty()) return null
    return when {
      cmdDigitalArrest.containsMatchIn(text) -> VoiceCommand.START_A
      cmdBank.containsMatchIn(text) -> VoiceCommand.START_B
      cmdCourier.containsMatchIn(text) -> VoiceCommand.START_C
      cmdFamily.containsMatchIn(text) -> VoiceCommand.START_D
      cmdHangUp.containsMatchIn(text) -> VoiceCommand.HANG_UP
      cmdIsReal.containsMatchIn(text) -> VoiceCommand.IS_REAL
      else -> null
    }
  }
}
