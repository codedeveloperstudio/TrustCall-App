package com.example.ai

import com.example.model.AppLang
import kotlinx.coroutines.delay

const val GEMINI_TRANSCRIBE_MODEL = "gemini-3.5-transcribe"

data class AudioTranscriptionResult(
  val transcript: String,
  val modelId: String,
  val isPlaceholder: Boolean,
  val durationSeconds: Int,
  val audioSizeBytes: Int,
)

interface AiRepository {
  suspend fun transcribeAudio(
    audioBytes: ByteArray,
    mimeType: String,
    durationSeconds: Int,
    lang: AppLang,
  ): AudioTranscriptionResult
}

/**
 * Placeholder implementation used when Firebase is not enabled.
 * Always clearly marks responses as sample output requiring Firebase AI Logic
 * to invoke the live gemini-3.5-transcribe model.
 */
class PlaceholderAiRepository : AiRepository {
  override suspend fun transcribeAudio(
    audioBytes: ByteArray,
    mimeType: String,
    durationSeconds: Int,
    lang: AppLang,
  ): AudioTranscriptionResult {
    delay(450L)

    val sampleTranscript =
      when (lang) {
        AppLang.EN ->
          "[Sample Transcription — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"Hello, I am calling from the bank office. Please share your OTP right now so your account is not blocked today.\""
        AppLang.HI ->
          "[नमूना ट्रांसक्रिप्शन — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"नमस्ते, मैं बैंक अधिकारी बोल रहा हूँ। आपका खाता बंद न हो इसके लिए अभी अपना ओटीपी बताइए।\""
        AppLang.TE ->
          "[నమూనా ట్రాన్స్క్రిప్షన్ — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"నమస్తే, నేను బ్యాంక్ అధికారిని మాట్లాడుతున్నాను. మీ ఖాతా బ్లాక్ కాకుండా ఉండాలంటే ఇప్పుడే మీ ఓటీపీ చెప్పండి.\""
        AppLang.TA ->
          "[மாதிரி எழுத்துப்பெயர்ப்பு — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"வணக்கம், நான் வங்கி அதிகாரி பேசுகிறேன். உங்கள் கணக்கு முடக்கப்படாமல் இருக்க உடனே ஓடிபி சொல்லுங்கள்.\""
        AppLang.ML ->
          "[മാതൃകാ ട്രാൻസ്ക്രിപ്ഷൻ — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"നമസ്കാരം, ഞാൻ ബാങ്ക് ഉദ്യോഗസ്ഥനാണ്. അക്കൗണ്ട് ബ്ലോക്ക് ആകാതിരിക്കാൻ ഇപ്പോൾ തന്നെ ഒടിപി പറയൂ.\""
        AppLang.MR ->
          "[नमुना ट्रान्सक्रिप्शन — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"नमस्कार, मी बँक अधिकारी बोलत आहे. तुमचे खाते बंद होऊ नये म्हणून आत्ताच तुमचा ओटीपी सांगा.\""
        AppLang.GU ->
          "[નમૂના ટ્રાન્સક્રિપ્શન — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"નમસ્તે, હું બેંક અધિકારી બોલું છું. તમારું ખાતું બંધ ન થાય તે માટે અત્યારે જ તમારો ઓટીપી જણાવો.\""
        AppLang.KN ->
          "[ಮಾದರಿ ಲಿಪ್ಯಂತರ — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"ನಮಸ್ಕಾರ, ನಾನು ಬ್ಯಾಂಕ್ ಅಧಿಕಾರಿ ಮಾತನಾಡುತ್ತಿದ್ದೇನೆ. ನಿಮ್ಮ ಖಾತೆ ಬ್ಲಾಕ್ ಆಗದಿರಲು ಈಗಲೇ ಓಟಿಪಿ ಹೇಳಿ.\""
        AppLang.BN ->
          "[নমুনা ট্রান্সক্রিপশন — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"নমস্কার, আমি ব্যাংক অফিসার বলছি। আপনার অ্যাকাউন্ট বন্ধ না হতে এখনই আপনার ওটিপি বলুন।\""
        AppLang.PA ->
          "[ਨਮੂਨਾ ਟ੍ਰਾਂਸਕ੍ਰਿਪਸ਼ਨ — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"ਸਤ ਸ੍ਰੀ ਅਕਾਲ, ਮੈਂ ਬੈਂਕ ਅਧਿਕਾਰੀ ਬੋਲ ਰਿਹਾ ਹਾਂ। ਤੁਹਾਡਾ ਖਾਤਾ ਬੰਦ ਨਾ ਹੋਵੇ, ਇਸ ਲਈ ਹੁਣੇ ਆਪਣਾ ਓਟੀਪੀ ਦੱਸੋ।\""
        AppLang.OR ->
          "[ନମୁନା ଟ୍ରାନ୍ସକ୍ରିପସନ୍ — $GEMINI_TRANSCRIBE_MODEL] " +
            "\"ନମସ୍କାର, ମୁଁ ବ୍ୟାଙ୍କ ଅଫିସର କହୁଛି। ଆପଣଙ୍କ ଖାତା ବନ୍ଦ ନ ହେବା ପାଇଁ ଏବେ ହିଁ ଓଟିପି କୁହନ୍ତୁ।\""
      }

    return AudioTranscriptionResult(
      transcript = sampleTranscript,
      modelId = GEMINI_TRANSCRIBE_MODEL,
      isPlaceholder = true,
      durationSeconds = durationSeconds,
      audioSizeBytes = audioBytes.size,
    )
  }
}
