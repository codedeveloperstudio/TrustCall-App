package com.example.engine

import com.example.model.AudioStressState
import com.example.model.MatchSpan
import com.example.model.ScamCategory
import com.example.model.StressLevel
import com.example.model.StressReason
import kotlin.math.roundToInt

object StressAnalyzer {
  private val wordSplitter = Regex("""\s+""")

  fun countWords(text: String): Int {
    val trimmed = text.trim()
    if (trimmed.isEmpty()) return 0
    return trimmed.split(wordSplitter).count { it.isNotBlank() }
  }

  /**
   * Normalizes Android SpeechRecognizer RMS dB (-2f .. 10f+) to 0f..1f.
   */
  fun normalizeRmsDb(rmsdB: Float): Float {
    return ((rmsdB + 2f) / 12f).coerceIn(0f, 1f)
  }

  /**
   * Computes real-time acoustic tension from rolling RMS samples during Live Mic Mode.
   */
  fun evaluateLiveRms(
    currentState: AudioStressState,
    rmsdB: Float,
    recentNormalized: List<Float>,
  ): AudioStressState {
    val norm = normalizeRmsDb(rmsdB)
    val peak = recentNormalized.maxOrNull() ?: norm
    val avg = if (recentNormalized.isEmpty()) norm else recentNormalized.average().toFloat()
    val spikeCount = recentNormalized.count { it >= 0.68f }
    val isAcousticTense = peak >= 0.78f || (avg >= 0.56f && spikeCount >= 3)

    val acousticPoints =
      when {
        peak >= 0.85f || spikeCount >= 5 -> 45
        isAcousticTense -> 30
        avg >= 0.42f -> 15
        else -> 0
      }

    // Preserve pace/cadence floor if already elevated from spoken line, or raise from live audio
    val pacePoints = pacePointsForWpm(currentState.wordsPerMinute, currentState.isFastSpeech)
    val combinedScore = (pacePoints + acousticPoints).coerceIn(0, 100)
    val finalScore = maxOf(combinedScore, (currentState.score * 0.65f).roundToInt())
    val level = computeStressLevel(finalScore)
    val reason =
      determineReason(
        isFast = currentState.isFastSpeech,
        isLoudOrTense = isAcousticTense || currentState.isVoiceStressed,
        hasPressure = currentState.reason == StressReason.PRESSURE_CADENCE,
      )

    return currentState.copy(
      score = finalScore,
      level = level,
      voiceEnergy = norm,
      isVoiceStressed = isAcousticTense || currentState.isVoiceStressed,
      reason = reason,
    )
  }

  /**
   * Evaluates a completed utterance using measured live speaking duration (when available),
   * acoustic RMS tension, and linguistic urgency/pressure markers.
   */
  fun analyzeUtterance(
    text: String,
    matches: List<MatchSpan>,
    previousState: AudioStressState,
    measuredDurationMs: Long? = null,
    peakVoiceEnergy: Float = previousState.voiceEnergy,
    rapidSubmissionGapMs: Long? = null,
  ): AudioStressState {
    val words = countWords(text)
    if (words == 0) return previousState

    val hasUrgency = matches.any { it.category == ScamCategory.URGENCY }
    val hasSecrecy = matches.any { it.category == ScamCategory.SECRECY }
    val hasSecretCode = matches.any { it.category == ScamCategory.SECRET_CODE }
    val hasMoney = matches.any { it.category == ScamCategory.MONEY_REQUEST }
    val exclamations = text.count { it == '!' }
    val latinLetters = text.count { it in 'A'..'Z' || it in 'a'..'z' }
    val upperLatin = text.count { it in 'A'..'Z' }
    val isShoutingCaps = latinLetters >= 8 && (upperLatin.toFloat() / latinLetters) >= 0.45f

    // Determine real WPM when live mic measured speech duration, or deterministic cadence estimate
    val wpm =
      if (measuredDurationMs != null && measuredDurationMs > 0L && words >= 3) {
        ((words * 60_000L) / measuredDurationMs).toInt().coerceIn(70, 260)
      } else {
        var est = 124
        if (hasUrgency) est += 36
        if (hasSecrecy) est += 18
        if (hasSecretCode) est += 16
        if (hasMoney) est += 10
        if (exclamations > 0) est += (exclamations * 12).coerceAtMost(24)
        if (isShoutingCaps) est += 26
        if (rapidSubmissionGapMs != null && rapidSubmissionGapMs in 1L..2400L) est += 28
        est.coerceIn(90, 240)
      }

    val isFast = wpm >= 165
    val pacePoints = pacePointsForWpm(wpm, isFast)

    val isAcousticTense = peakVoiceEnergy >= 0.72f || isShoutingCaps || exclamations >= 1
    val acousticPoints =
      when {
        peakVoiceEnergy >= 0.85f -> 40
        peakVoiceEnergy >= 0.72f -> 28
        isShoutingCaps -> 28
        exclamations >= 1 -> 14
        else -> 0
      }

    val pressurePoints =
      (if (hasUrgency) 26 else 0) +
        (if (hasSecrecy) 14 else 0) +
        (if (hasSecretCode) 12 else 0)

    val rawScore = (pacePoints + acousticPoints + pressurePoints).coerceIn(0, 100)
    // Gentle smoothing with previous call stress while allowing fast escalation
    val smoothedScore =
      if (rawScore >= previousState.score) {
        rawScore
      } else {
        ((previousState.score * 0.45f) + (rawScore * 0.55f)).roundToInt().coerceIn(0, 100)
      }

    val hasPressure = pressurePoints >= 20
    val isStressed = isAcousticTense || hasPressure || smoothedScore >= 35
    val level = computeStressLevel(smoothedScore)
    val reason = determineReason(isFast = isFast, isLoudOrTense = isAcousticTense, hasPressure = hasPressure)

    return AudioStressState(
      score = smoothedScore,
      level = level,
      wordsPerMinute = wpm,
      voiceEnergy = peakVoiceEnergy.coerceIn(0f, 1f),
      isFastSpeech = isFast,
      isVoiceStressed = isStressed,
      reason = reason,
    )
  }

  private fun pacePointsForWpm(wpm: Int, isFast: Boolean): Int {
    if (wpm <= 0) return 0
    return when {
      wpm >= 195 -> 55
      wpm >= 175 -> 42
      isFast -> 32
      wpm >= 145 -> 16
      else -> 8
    }
  }

  fun computeStressLevel(score: Int): StressLevel =
    when {
      score >= 70 -> StressLevel.HIGH
      score >= 35 -> StressLevel.ELEVATED
      else -> StressLevel.NORMAL
    }

  private fun determineReason(
    isFast: Boolean,
    isLoudOrTense: Boolean,
    hasPressure: Boolean,
  ): StressReason =
    when {
      isFast && (isLoudOrTense || hasPressure) -> StressReason.FAST_AND_STRESSED
      isFast -> StressReason.FAST_PACE
      isLoudOrTense -> StressReason.LOUD_TENSE
      hasPressure -> StressReason.PRESSURE_CADENCE
      else -> StressReason.NONE
    }
}
