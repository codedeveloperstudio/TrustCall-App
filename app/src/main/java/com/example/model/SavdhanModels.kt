package com.example.model

enum class AppLang(
  val code: String,
  val localeTag: String,
  val nativeName: String,
  val englishName: String,
  private val languageCode: String,
  private val regionCode: String,
) {
  EN("en", "en-IN", "English", "English", "en", "IN"),
  HI("hi", "hi-IN", "हिंदी", "Hindi", "hi", "IN"),
  TE("te", "te-IN", "తెలుగు", "Telugu", "te", "IN"),
  TA("ta", "ta-IN", "தமிழ்", "Tamil", "ta", "IN"),
  ML("ml", "ml-IN", "മലയാളം", "Malayalam", "ml", "IN"),
  MR("mr", "mr-IN", "मराठी", "Marathi", "mr", "IN"),
  GU("gu", "gu-IN", "ગુજરાતી", "Gujarati", "gu", "IN"),
  KN("kn", "kn-IN", "ಕನ್ನಡ", "Kannada", "kn", "IN"),
  BN("bn", "bn-IN", "বাংলা", "Bengali", "bn", "IN"),
  PA("pa", "pa-IN", "ਪੰਜਾਬੀ", "Punjabi", "pa", "IN"),
  OR("or", "or-IN", "ଓଡ଼ିଆ", "Odia", "or", "IN");

  fun toJavaLocale(): java.util.Locale = java.util.Locale(languageCode, regionCode)
}

enum class RiskLevel {
  SAFE,
  CAREFUL,
  DANGER,
}

enum class ScamCategory(val points: Int) {
  SECRET_CODE(40),
  MONEY_REQUEST(35),
  REMOTE_ACCESS(35),
  SECRECY(30),
  URGENCY(25),
  FAKE_AUTHORITY(20),
}

enum class ScenarioId {
  A,
  B,
  C,
  D,
}

enum class AppScreen {
  HOME,
  SCENARIOS,
  LIVE_CALL,
  SUMMARY,
  TRANSCRIBE_AUDIO,
}

enum class CallMode {
  DEMO,
  MIC,
}

enum class HistoryFilter {
  ALL,
  SAFE,
  CAREFUL,
  DANGER,
}

data class MatchSpan(
  val category: ScamCategory,
  val phrase: String,
  val start: Int,
  val end: Int,
)

data class TranscriptBubble(
  val text: String,
  val matches: List<MatchSpan>,
)

data class CaughtSignal(
  val category: ScamCategory,
  val phrases: List<String>,
)

data class CallHistoryEntry(
  val timestampMs: Long,
  val level: RiskLevel,
)

data class Stats30Day(
  val total: Int,
  val safe: Int,
  val careful: Int,
  val danger: Int,
)

enum class VoiceCommand {
  START_A,
  START_B,
  START_C,
  START_D,
  HANG_UP,
  IS_REAL,
}

enum class StressLevel {
  NORMAL,
  ELEVATED,
  HIGH,
}

enum class StressReason {
  NONE,
  FAST_PACE,
  LOUD_TENSE,
  PRESSURE_CADENCE,
  FAST_AND_STRESSED,
}

data class AudioStressState(
  val score: Int = 0,
  val level: StressLevel = StressLevel.NORMAL,
  val wordsPerMinute: Int = 0,
  val voiceEnergy: Float = 0f,
  val isFastSpeech: Boolean = false,
  val isVoiceStressed: Boolean = false,
  val reason: StressReason = StressReason.NONE,
)

sealed interface TranscriptionUiState {
  data object Idle : TranscriptionUiState

  data class Recording(
    val elapsedSeconds: Int,
    val micLevel: Float,
  ) : TranscriptionUiState

  data class Loading(
    val durationSeconds: Int,
  ) : TranscriptionUiState

  data class Success(
    val transcript: String,
    val modelId: String,
    val isPlaceholder: Boolean,
    val durationSeconds: Int,
    val matches: List<MatchSpan>,
    val riskLevel: RiskLevel,
  ) : TranscriptionUiState

  data class Error(
    val message: String,
  ) : TranscriptionUiState
}

enum class SosAction {
  SMS,
  CALL,
}

data class EmergencyContactConfig(
  val name: String = "Rohan",
  val phone: String = "+91 98765 43210",
  val action: SosAction = SosAction.SMS,
)

object SosHelper {
  fun sanitizePhoneForUri(raw: String): String {
    val trimmed = raw.trim()
    val out = StringBuilder()
    trimmed.forEachIndexed { idx, ch ->
      if (ch.isDigit() || (ch == '+' && idx == 0)) {
        out.append(ch)
      }
    }
    return out.toString()
  }

  fun isValidPhone(raw: String): Boolean {
    val digits = sanitizePhoneForUri(raw).count { it.isDigit() }
    return digits >= 3
  }

  fun formatSosMessage(
    template: String,
    riskLabel: String,
    score: Int,
  ): String = String.format(java.util.Locale.US, template, riskLabel, score)
}
