package com.example.voice

import android.annotation.SuppressLint
import android.media.AudioFormat
import android.media.AudioRecord
import android.media.MediaRecorder
import java.io.ByteArrayOutputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import kotlin.concurrent.thread
import kotlin.math.sqrt

data class RecordedAudioClip(
  val wavBytes: ByteArray,
  val durationSeconds: Int,
)

class MicrophoneAudioRecorder {
  @Volatile private var isRecording = false
  private var recordThread: Thread? = null
  private var audioRecord: AudioRecord? = null
  private var pcmBuffer = ByteArrayOutputStream()
  private var startedAtMs: Long = 0L

  @SuppressLint("MissingPermission")
  fun start(
    onAmplitudeChanged: (Float) -> Unit,
    onError: () -> Unit,
  ): Boolean {
    if (isRecording) return true

    val sampleRate = SAMPLE_RATE_HZ
    val minBufSize =
      AudioRecord.getMinBufferSize(
        sampleRate,
        AudioFormat.CHANNEL_IN_MONO,
        AudioFormat.ENCODING_PCM_16BIT,
      )
    if (minBufSize <= 0) {
      onError()
      return false
    }

    val bufferSize = (minBufSize * 2).coerceAtLeast(4096)
    val recorder =
      try {
        AudioRecord(
          MediaRecorder.AudioSource.MIC,
          sampleRate,
          AudioFormat.CHANNEL_IN_MONO,
          AudioFormat.ENCODING_PCM_16BIT,
          bufferSize,
        )
      } catch (_: Exception) {
        null
      }

    if (recorder == null || recorder.state != AudioRecord.STATE_INITIALIZED) {
      recorder?.release()
      onError()
      return false
    }

    pcmBuffer = ByteArrayOutputStream()
    audioRecord = recorder
    isRecording = true
    startedAtMs = System.currentTimeMillis()

    try {
      recorder.startRecording()
    } catch (_: Exception) {
      isRecording = false
      recorder.release()
      audioRecord = null
      onError()
      return false
    }

    recordThread =
      thread(start = true, name = "SavdhanAudioCapture") {
        val readBuf = ByteArray(bufferSize)
        while (isRecording) {
          val readBytes =
            try {
              recorder.read(readBuf, 0, readBuf.size)
            } catch (_: Exception) {
              -1
            }
          if (readBytes > 0) {
            synchronized(pcmBuffer) {
              pcmBuffer.write(readBuf, 0, readBytes)
            }
            onAmplitudeChanged(computeNormalizedRms(readBuf, readBytes))
          }
        }
      }

    return true
  }

  fun stop(): RecordedAudioClip {
    isRecording = false
    try {
      recordThread?.join(500L)
    } catch (_: InterruptedException) {}
    recordThread = null

    try {
      audioRecord?.stop()
    } catch (_: Exception) {}
    try {
      audioRecord?.release()
    } catch (_: Exception) {}
    audioRecord = null

    val pcmData =
      synchronized(pcmBuffer) {
        pcmBuffer.toByteArray()
      }
    val elapsedMs = (System.currentTimeMillis() - startedAtMs).coerceAtLeast(0L)
    val approxSeconds =
      if (pcmData.isEmpty()) 0
      else ((pcmData.size.toDouble() / (SAMPLE_RATE_HZ * 2.0)).coerceAtLeast(elapsedMs / 1000.0))
        .toInt()
        .coerceAtLeast(1)

    return RecordedAudioClip(
      wavBytes = wrapPcmAsWav(pcmData, SAMPLE_RATE_HZ),
      durationSeconds = approxSeconds,
    )
  }

  fun cancel() {
    isRecording = false
    try {
      recordThread?.join(300L)
    } catch (_: InterruptedException) {}
    recordThread = null
    try {
      audioRecord?.stop()
    } catch (_: Exception) {}
    try {
      audioRecord?.release()
    } catch (_: Exception) {}
    audioRecord = null
    synchronized(pcmBuffer) { pcmBuffer.reset() }
  }

  companion object {
    const val SAMPLE_RATE_HZ = 16_000

    fun computeNormalizedRms(pcmBytes: ByteArray, length: Int): Float {
      val sampleCount = length / 2
      if (sampleCount <= 0) return 0f
      var sumSquares = 0.0
      var i = 0
      while (i + 1 < length) {
        val low = pcmBytes[i].toInt() and 0xFF
        val high = pcmBytes[i + 1].toInt()
        val sample = (high shl 8) or low
        val norm = sample / 32768.0
        sumSquares += norm * norm
        i += 2
      }
      val rms = sqrt(sumSquares / sampleCount)
      return (rms * 3.2).toFloat().coerceIn(0f, 1f)
    }

    fun wrapPcmAsWav(pcmBytes: ByteArray, sampleRate: Int = SAMPLE_RATE_HZ): ByteArray {
      val channels = 1
      val bitsPerSample = 16
      val byteRate = sampleRate * channels * bitsPerSample / 8
      val blockAlign = channels * bitsPerSample / 8
      val dataSize = pcmBytes.size
      val riffChunkSize = 36 + dataSize

      val header = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
      header.put("RIFF".toByteArray(Charsets.US_ASCII))
      header.putInt(riffChunkSize)
      header.put("WAVE".toByteArray(Charsets.US_ASCII))
      header.put("fmt ".toByteArray(Charsets.US_ASCII))
      header.putInt(16) // PCM subchunk1 size
      header.putShort(1) // PCM audio format
      header.putShort(channels.toShort())
      header.putInt(sampleRate)
      header.putInt(byteRate)
      header.putShort(blockAlign.toShort())
      header.putShort(bitsPerSample.toShort())
      header.put("data".toByteArray(Charsets.US_ASCII))
      header.putInt(dataSize)

      return header.array() + pcmBytes
    }
  }
}
