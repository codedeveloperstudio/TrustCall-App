package com.example

import com.example.ai.GEMINI_TRANSCRIBE_MODEL
import com.example.ai.PlaceholderAiRepository
import com.example.data.Translations
import com.example.engine.ScamDetector
import com.example.engine.StressAnalyzer
import com.example.model.AppLang
import com.example.model.AudioStressState
import com.example.model.EmergencyContactConfig
import com.example.model.RiskLevel
import com.example.model.ScamCategory
import com.example.model.ScenarioId
import com.example.model.SosAction
import com.example.model.SosHelper
import com.example.model.StressLevel
import com.example.model.StressReason
import com.example.model.VoiceCommand
import com.example.voice.MicrophoneAudioRecorder
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ScamDetectorTest {
  private fun evaluateScript(lines: List<String>): Pair<Int, RiskLevel> {
    val caught = mutableSetOf<ScamCategory>()
    for (line in lines) {
      for (m in ScamDetector.analyzeLine(line)) {
        caught.add(m.category)
      }
    }
    val score = caught.sumOf { it.points }.coerceAtMost(100)
    return score to ScamDetector.computeRiskLevel(score)
  }

  @Test
  fun allElevenLanguagesDetectScamsAndStaySafeOnFamilyCalls() {
    for (lang in AppLang.entries) {
      val strings = Translations.get(lang)
      assertTrue("Missing appName for $lang", strings.appName.isNotBlank())

      val (scoreA, levelA) =
        evaluateScript(Translations.demoScripts.getValue(ScenarioId.A).getValue(lang))
      assertEquals("Scenario A failed for $lang (score=$scoreA)", RiskLevel.DANGER, levelA)

      val (scoreB, levelB) =
        evaluateScript(Translations.demoScripts.getValue(ScenarioId.B).getValue(lang))
      assertEquals("Scenario B failed for $lang (score=$scoreB)", RiskLevel.DANGER, levelB)

      val (scoreC, levelC) =
        evaluateScript(Translations.demoScripts.getValue(ScenarioId.C).getValue(lang))
      assertTrue("Scenario C score too low for $lang: $scoreC", scoreC >= 30)
      assertTrue("Scenario C level failed for $lang: $levelC", levelC != RiskLevel.SAFE)

      val (scoreD, levelD) =
        evaluateScript(Translations.demoScripts.getValue(ScenarioId.D).getValue(lang))
      assertEquals("Scenario D non-zero score for $lang", 0, scoreD)
      assertEquals("Scenario D not safe for $lang", RiskLevel.SAFE, levelD)
    }
  }

  @Test
  fun latinWordBoundariesAndDevanagariSubstringMatchWork() {
    assertTrue(ScamDetector.analyzeLine("Bought a laptop and went shopping").isEmpty())
    assertEquals(ScamCategory.SECRET_CODE, ScamDetector.analyzeLine("Tell me your O T P").first().category)
    assertEquals(2, ScamDetector.analyzeLine("अपने ओटीपी के बारे में किसी को मत बताना").size)
  }

  @Test
  fun voiceCommandsMatchAcrossMultipleLanguages() {
    assertEquals(VoiceCommand.START_A, ScamDetector.matchVoiceCommand("start digital arrest"))
    assertEquals(VoiceCommand.START_A, ScamDetector.matchVoiceCommand("डिजिटल अरेस्ट"))
    assertEquals(VoiceCommand.START_A, ScamDetector.matchVoiceCommand("డిజిటల్ అరెస్ట్"))
    assertEquals(VoiceCommand.START_A, ScamDetector.matchVoiceCommand("டிஜிட்டல் அரெஸ்ட்"))
    assertEquals(VoiceCommand.START_A, ScamDetector.matchVoiceCommand("ഡിജിറ്റൽ അറസ്റ്റ്"))
    assertEquals(VoiceCommand.START_A, ScamDetector.matchVoiceCommand("ડિજિટલ અરેસ્ટ"))

    assertEquals(VoiceCommand.START_B, ScamDetector.matchVoiceCommand("बैंक कॉल"))
    assertEquals(VoiceCommand.START_B, ScamDetector.matchVoiceCommand("బ్యాంక్ కాల్"))
    assertEquals(VoiceCommand.START_B, ScamDetector.matchVoiceCommand("வங்கி அழைப்பு"))
    assertEquals(VoiceCommand.START_B, ScamDetector.matchVoiceCommand("बँक कॉल"))

    assertEquals(VoiceCommand.START_C, ScamDetector.matchVoiceCommand("कूरियर"))
    assertEquals(VoiceCommand.START_C, ScamDetector.matchVoiceCommand("కొరియర్"))
    assertEquals(VoiceCommand.START_C, ScamDetector.matchVoiceCommand("ಕೊರಿಯರ್"))

    assertEquals(VoiceCommand.START_D, ScamDetector.matchVoiceCommand("फैमिली कॉल"))
    assertEquals(VoiceCommand.START_D, ScamDetector.matchVoiceCommand("ഫാമിലി കോൾ"))
    assertEquals(VoiceCommand.START_D, ScamDetector.matchVoiceCommand("ফ্যামিলি কল"))

    assertEquals(VoiceCommand.HANG_UP, ScamDetector.matchVoiceCommand("फ़ोन काट दो"))
    assertEquals(VoiceCommand.HANG_UP, ScamDetector.matchVoiceCommand("ఫోన్ కట్ చెయ్యి"))
    assertEquals(VoiceCommand.HANG_UP, ScamDetector.matchVoiceCommand("ફોન કાપો"))

    assertEquals(VoiceCommand.IS_REAL, ScamDetector.matchVoiceCommand("क्या यह कॉल सही है"))
    assertEquals(VoiceCommand.IS_REAL, ScamDetector.matchVoiceCommand("ఈ కాల్ నిజమేనా"))
    assertEquals(VoiceCommand.IS_REAL, ScamDetector.matchVoiceCommand("இந்த அழைப்பு உண்மையா"))
  }

  @Test
  fun stressAnalyzerDetectsFastAndStressedVsCalmSpeech() {
    // Calm family speech at normal ~120 WPM
    val calm =
      StressAnalyzer.analyzeUtterance(
        text = "Hello Mummy how are you doing today",
        matches = emptyList(),
        previousState = AudioStressState(),
        measuredDurationMs = 3500L,
        peakVoiceEnergy = 0.25f,
      )
    assertEquals(StressLevel.NORMAL, calm.level)
    assertFalse(calm.isFastSpeech)

    // Abnormally fast pressured speech (~200 WPM + loud voice + urgency)
    val line = "Tell me the OTP right now immediately!"
    val matches = ScamDetector.analyzeLine(line)
    val stressed =
      StressAnalyzer.analyzeUtterance(
        text = line,
        matches = matches,
        previousState = calm,
        measuredDurationMs = 2100L, // 7 words in 2.1s = 200 WPM
        peakVoiceEnergy = 0.88f,
      )
    assertEquals(StressLevel.HIGH, stressed.level)
    assertTrue(stressed.isFastSpeech)
    assertTrue(stressed.isVoiceStressed)
    assertEquals(StressReason.FAST_AND_STRESSED, stressed.reason)

    // Live RMS spikes raise acoustic tension
    val rmsState =
      StressAnalyzer.evaluateLiveRms(
        currentState = AudioStressState(),
        rmsdB = 9.0f,
        recentNormalized = listOf(0.8f, 0.85f, 0.9f, 0.88f, 0.92f),
      )
    assertTrue(rmsState.isVoiceStressed)
    assertTrue(rmsState.score >= 35)
  }

  @Test
  fun audioTranscriptionRepositoryAndWavEncodingWork() {
    val pcm = ByteArray(3200) { 12 }
    val wav = MicrophoneAudioRecorder.wrapPcmAsWav(pcm)
    assertEquals(44 + pcm.size, wav.size)
    assertEquals("RIFF", String(wav, 0, 4, Charsets.US_ASCII))
    assertEquals("WAVE", String(wav, 8, 4, Charsets.US_ASCII))

    val repo = PlaceholderAiRepository()
    for (lang in AppLang.entries) {
      val result = runBlocking { repo.transcribeAudio(wav, "audio/wav", 2, lang) }
      assertEquals(GEMINI_TRANSCRIBE_MODEL, result.modelId)
      assertTrue(result.isPlaceholder)
      assertTrue(result.transcript.isNotBlank())
      assertTrue("Expected OTP detection in transcript for $lang", ScamDetector.analyzeLine(result.transcript).isNotEmpty())
    }
  }

  @Test
  fun emergencySosConfigAndHelpersWorkBilingually() {
    val defaultConfig = EmergencyContactConfig()
    assertEquals("Rohan", defaultConfig.name)
    assertEquals("+91 98765 43210", defaultConfig.phone)
    assertEquals(SosAction.SMS, defaultConfig.action)

    assertEquals("+919876543210", SosHelper.sanitizePhoneForUri(" +91 (987) 654-3210 "))
    assertEquals("1930", SosHelper.sanitizePhoneForUri("1930"))
    assertTrue(SosHelper.isValidPhone("+91 98765 43210"))
    assertTrue(SosHelper.isValidPhone("112"))
    assertFalse(SosHelper.isValidPhone("12"))
    assertFalse(SosHelper.isValidPhone("abc"))

    val enStrings = Translations.get(AppLang.EN)
    val enMsg =
      SosHelper.formatSosMessage(
        enStrings.sosMessageTemplate,
        enStrings.levels.getValue(RiskLevel.DANGER),
        85,
      )
    assertTrue(enMsg.contains("Danger"))
    assertTrue(enMsg.contains("85/100"))

    val hiStrings = Translations.get(AppLang.HI)
    val hiMsg =
      SosHelper.formatSosMessage(
        hiStrings.sosMessageTemplate,
        hiStrings.levels.getValue(RiskLevel.CAREFUL),
        45,
      )
    assertTrue(hiMsg.contains("सावधान"))
    assertTrue(hiMsg.contains("45/100"))
  }
}
