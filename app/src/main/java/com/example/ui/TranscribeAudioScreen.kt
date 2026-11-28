package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.engine.ScamDetector
import com.example.model.RiskLevel
import com.example.model.TranscriptionUiState
import com.example.ui.theme.CarefulAmberInk
import com.example.ui.theme.SavdhanTheme

@Composable
fun TranscribeAudioScreen(
  transcriptionState: TranscriptionUiState,
  strings: AppStrings,
  isPrivacyMode: Boolean,
  isTranscriptRevealed: Boolean,
  onTogglePrivacyMode: () -> Unit,
  onSetTranscriptRevealed: (Boolean) -> Unit,
  onBackHome: () -> Unit,
  onStartRecording: () -> Unit,
  onStopAndTranscribe: () -> Unit,
  onClear: () -> Unit,
  onReadAloud: (String) -> Unit,
) {
  BackHandler { onBackHome() }
  val colors = SavdhanTheme.colors
  val isRecording = transcriptionState is TranscriptionUiState.Recording
  val isLoading = transcriptionState is TranscriptionUiState.Loading

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    BackToHomeButton(label = strings.backToHome, onClick = onBackHome)

    Row(
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Box(
        modifier =
          Modifier.size(46.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(colors.brandBg),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = Icons.Filled.GraphicEq,
          contentDescription = strings.transcribeTitle,
          tint = colors.brandInk,
          modifier = Modifier.size(28.dp),
        )
      }
      Text(
        text = strings.transcribeTitle,
        fontSize = 26.sp,
        fontWeight = FontWeight.ExtraBold,
        color = colors.ink,
      )
    }

    Text(
      text = strings.transcribeSubtitle,
      fontSize = 20.sp,
      color = colors.inkMuted,
    )

    // Model Chip
    Box(
      modifier =
        Modifier.clip(RoundedCornerShape(999.dp))
          .background(colors.softSurface)
          .border(1.5.dp, colors.border, RoundedCornerShape(999.dp))
          .padding(horizontal = 14.dp, vertical = 6.dp),
    ) {
      Text(
        text = strings.transcribeModelBadge,
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = colors.ink,
      )
    }

    // Required in-app notice when Firebase is disabled
    NoticeBanner(
      text = strings.transcribeFirebaseNotice,
      bgColor = colors.amberBg,
      borderColor = colors.amber,
      textColor = colors.amberInk,
    )

    // Microphone Recorder Control Card
    Card(
      shape = RoundedCornerShape(20.dp),
      colors =
        CardDefaults.cardColors(
          containerColor = if (isRecording) colors.redBg else colors.cardSurface,
        ),
      border = BorderStroke(1.5.dp, if (isRecording) colors.red else colors.border),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      modifier = Modifier.fillMaxWidth().testTag("transcribe_recorder_card"),
    ) {
      Column(
        modifier = Modifier.padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        if (transcriptionState is TranscriptionUiState.Recording) {
          val mins = (transcriptionState.elapsedSeconds / 60).toString().padStart(2, '0')
          val secs = (transcriptionState.elapsedSeconds % 60).toString().padStart(2, '0')
          val animatedLevel by
            animateFloatAsState(
              targetValue = transcriptionState.micLevel.coerceIn(0.06f, 1f),
              animationSpec = tween(durationMillis = 120),
              label = "micLevel",
            )

          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = strings.transcribeRecordingStatus,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = colors.redInk,
              modifier = Modifier.weight(1f).padding(end = 8.dp),
            )
            Surface(
              shape = RoundedCornerShape(12.dp),
              color = colors.cardSurface,
              border = BorderStroke(2.dp, colors.red),
            ) {
              Text(
                text = "$mins:$secs",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = colors.redInk,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
              )
            }
          }

          Box(
            modifier =
              Modifier.fillMaxWidth()
                .height(18.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(colors.ink.copy(alpha = 0.16f)),
          ) {
            Box(
              modifier =
                Modifier.fillMaxWidth(animatedLevel)
                  .height(18.dp)
                  .clip(RoundedCornerShape(999.dp))
                  .background(colors.red),
            )
          }
        } else if (isLoading) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
          ) {
            CircularProgressIndicator(
              color = colors.brandBlue,
              strokeWidth = 4.dp,
              modifier = Modifier.size(32.dp),
            )
            Text(
              text = strings.transcribeLoadingStatus,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = colors.ink,
            )
          }
        } else {
          Text(
            text = strings.transcribeIdleHint,
            fontSize = 20.sp,
            color = colors.inkMuted,
          )
        }

        Button(
          onClick = { if (isRecording) onStopAndTranscribe() else onStartRecording() },
          enabled = !isLoading,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = if (isRecording) colors.red else colors.brandBlue,
              contentColor = Color.White,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier =
            Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("transcribe_record_button"),
        ) {
          Icon(
            imageVector = if (isRecording) Icons.Filled.Stop else Icons.Filled.Mic,
            contentDescription = null,
            modifier = Modifier.size(28.dp),
          )
          Spacer(Modifier.width(10.dp))
          Text(
            text = if (isRecording) strings.transcribeStopBtn else strings.transcribeStartBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }

        if (transcriptionState is TranscriptionUiState.Success ||
          transcriptionState is TranscriptionUiState.Error
        ) {
          OutlinedButton(
            onClick = onClear,
            border = BorderStroke(2.dp, colors.strongBorder),
            colors =
              ButtonDefaults.outlinedButtonColors(
                containerColor = colors.cardSurface,
                contentColor = colors.ink,
              ),
            shape = RoundedCornerShape(16.dp),
            modifier =
              Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("transcribe_clear_button"),
          ) {
            Text(text = strings.transcribeClearBtn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
          }
        }
      }
    }

    // Error Output
    if (transcriptionState is TranscriptionUiState.Error) {
      NoticeBanner(
        text = transcriptionState.message,
        bgColor = colors.redBg,
        borderColor = colors.red,
        textColor = colors.redInk,
      )
    }

    // Transcription Result Card
    if (transcriptionState is TranscriptionUiState.Success) {
      Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
        border = BorderStroke(2.dp, colors.strongBorder),
        modifier = Modifier.fillMaxWidth().testTag("transcribe_result_card"),
      ) {
        Column(
          modifier = Modifier.padding(18.dp),
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = strings.transcribeResultHeading,
              fontSize = 22.sp,
              fontWeight = FontWeight.ExtraBold,
              color = colors.ink,
              modifier = Modifier.weight(1f).padding(end = 8.dp),
            )
            Text(
              text = "${transcriptionState.durationSeconds}s",
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = colors.inkMuted,
            )
          }

          if (transcriptionState.isPlaceholder) {
            NoticeBanner(
              text = strings.transcribeSampleNotice,
              bgColor = colors.amberBg,
              borderColor = colors.amber,
              textColor = colors.amberInk,
            )
          }

          val intervals = ScamDetector.mergeIntervals(transcriptionState.matches)
          val annotated = buildAnnotatedString {
            val txt = transcriptionState.transcript
            if (intervals.isEmpty()) {
              append(txt)
            } else {
              var cursor = 0
              for (span in intervals) {
                if (span.first > cursor) {
                  append(txt.substring(cursor, span.first))
                }
                withStyle(
                  SpanStyle(
                    background = colors.highlightBg,
                    color = colors.highlightInk,
                    fontWeight = FontWeight.ExtraBold,
                  )
                ) {
                  append(txt.substring(span.first, span.last + 1))
                }
                cursor = span.last + 1
              }
              if (cursor < txt.length) {
                append(txt.substring(cursor))
              }
            }
          }

          Surface(
            onClick = onTogglePrivacyMode,
            shape = RoundedCornerShape(14.dp),
            color = if (isPrivacyMode) colors.selectedPillBg else colors.softSurface,
            border =
              BorderStroke(
                1.5.dp,
                if (isPrivacyMode) colors.selectedPillBg else colors.strongBorder,
              ),
            modifier = Modifier.heightIn(min = 48.dp).testTag("transcribe_privacy_mode_button"),
          ) {
            Row(
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Icon(
                imageVector =
                  if (isPrivacyMode) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
                contentDescription = null,
                tint = if (isPrivacyMode) colors.selectedPillFg else colors.ink,
                modifier = Modifier.size(22.dp),
              )
              Text(
                text = if (isPrivacyMode) strings.privacyModeOn else strings.privacyModeOff,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = if (isPrivacyMode) colors.selectedPillFg else colors.ink,
              )
            }
          }

          val shouldBlurResult = isPrivacyMode && !isTranscriptRevealed
          Box(
            modifier =
              Modifier.fillMaxWidth()
                .heightIn(min = 120.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(colors.softSurface)
                .border(2.dp, colors.border, RoundedCornerShape(14.dp)),
          ) {
            Text(
              text = annotated,
              fontSize = 20.sp,
              color = colors.ink,
              lineHeight = 29.sp,
              modifier =
                Modifier.padding(14.dp)
                  .then(
                    if (shouldBlurResult) {
                      Modifier.blur(16.dp).alpha(0.18f).clearAndSetSemantics {}
                    } else {
                      Modifier
                    }
                  )
                  .testTag("transcribe_result_text"),
            )

            if (shouldBlurResult) {
              Box(
                modifier =
                  Modifier.matchParentSize()
                    .background(colors.cardSurface.copy(alpha = 0.72f))
                    .clickable(role = Role.Button) { onSetTranscriptRevealed(true) }
                    .semantics { contentDescription = strings.privacyTapToReveal }
                    .padding(14.dp)
                    .testTag("transcribe_privacy_overlay"),
                contentAlignment = Alignment.Center,
              ) {
                Row(
                  verticalAlignment = Alignment.CenterVertically,
                  horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                  Icon(
                    imageVector = Icons.Filled.VisibilityOff,
                    contentDescription = null,
                    tint = colors.ink,
                    modifier = Modifier.size(24.dp),
                  )
                  Text(
                    text = strings.privacyTapToReveal,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = colors.ink,
                    textAlign = TextAlign.Center,
                  )
                }
              }
            }
          }

          val (badgeBg, badgeFg) =
            when (transcriptionState.riskLevel) {
              RiskLevel.SAFE -> colors.green to Color.White
              RiskLevel.CAREFUL -> colors.amber to CarefulAmberInk
              RiskLevel.DANGER -> colors.red to Color.White
            }

          Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Text(
              text = strings.transcribeScamCheckLabel,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = colors.ink,
              modifier = Modifier.weight(1f).padding(end = 8.dp),
            )
            Box(
              modifier =
                Modifier.clip(RoundedCornerShape(999.dp))
                  .background(badgeBg)
                  .padding(horizontal = 14.dp, vertical = 6.dp),
            ) {
              Text(
                text = strings.levels.getValue(transcriptionState.riskLevel),
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = badgeFg,
              )
            }
          }

          Button(
            onClick = { onReadAloud(transcriptionState.transcript) },
            colors =
              ButtonDefaults.buttonColors(
                containerColor = colors.brandBlue,
                contentColor = Color.White,
              ),
            shape = RoundedCornerShape(16.dp),
            modifier =
              Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("transcribe_read_aloud_button"),
          ) {
            Icon(
              Icons.AutoMirrored.Filled.VolumeUp,
              contentDescription = null,
              modifier = Modifier.size(26.dp),
            )
            Spacer(Modifier.width(10.dp))
            Text(text = strings.readAloudBtn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
          }
        }
      }
    }
  }
}
