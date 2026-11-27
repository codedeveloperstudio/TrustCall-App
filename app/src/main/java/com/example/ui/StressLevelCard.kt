package com.example.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material3.Icon
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.model.StressLevel
import com.example.model.StressReason
import com.example.ui.theme.CarefulAmberInk
import com.example.ui.theme.SavdhanTheme

@Composable
fun StressLevelCard(
  state: SavdhanUiState,
  strings: AppStrings,
) {
  val colors = SavdhanTheme.colors
  val stress = state.stressState

  val (cardBg, cardBorder, accentColor, pillBg, pillFg) =
    when (stress.level) {
      StressLevel.NORMAL ->
        listOf(colors.cardSurface, colors.border, colors.green, colors.greenBg, colors.greenInk)
      StressLevel.ELEVATED ->
        listOf(colors.amberBg, colors.amber, colors.amber, colors.amber, CarefulAmberInk)
      StressLevel.HIGH ->
        listOf(colors.redBg, colors.red, colors.red, colors.red, Color.White)
    }

  val animatedProgress by
    animateFloatAsState(
      targetValue = (stress.score / 100f).coerceIn(0f, 1f),
      animationSpec = tween(durationMillis = 280),
      label = "stress_progress",
    )

  Surface(
    shape = RoundedCornerShape(20.dp),
    color = cardBg,
    border = BorderStroke(1.5.dp, cardBorder),
    tonalElevation = 1.dp,
    modifier = Modifier.fillMaxWidth().testTag("stress_level_card"),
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
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
          modifier = Modifier.weight(1f).padding(end = 8.dp),
        ) {
          Box(
            modifier =
              Modifier.size(38.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(accentColor.copy(alpha = 0.14f)),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = if (stress.isVoiceStressed) Icons.Filled.GraphicEq else Icons.Filled.Speed,
              contentDescription = null,
              tint = accentColor,
              modifier = Modifier.size(24.dp),
            )
          }
          Text(
            text = strings.stressLevelHeading,
            fontSize = 21.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colors.ink,
          )
        }

        Box(
          modifier =
            Modifier.clip(RoundedCornerShape(999.dp))
              .background(pillBg)
              .padding(horizontal = 14.dp, vertical = 6.dp)
              .testTag("stress_level_badge"),
        ) {
          Text(
            text = strings.stressLevels.getValue(stress.level),
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = pillFg,
          )
        }
      }

      // Stress Meter Track
      Box(
        modifier =
          Modifier.fillMaxWidth()
            .height(14.dp)
            .clip(RoundedCornerShape(999.dp))
            .background(colors.ink.copy(alpha = 0.14f)),
      ) {
        if (animatedProgress > 0f) {
          Box(
            modifier =
              Modifier.fillMaxWidth(animatedProgress)
                .height(14.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(accentColor),
          )
        }
      }

      // Speaking pace (WPM) & detection reason
      val detailText =
        if (stress.wordsPerMinute > 0) {
          "${stress.wordsPerMinute} ${strings.stressPaceUnit} • ${strings.stressReasons.getValue(stress.reason)}"
        } else if (stress.reason != StressReason.NONE) {
          strings.stressReasons.getValue(stress.reason)
        } else {
          strings.stressPaceWaiting
        }

      Text(
        text = detailText,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        color = colors.ink,
        modifier = Modifier.testTag("stress_level_detail"),
      )

      if (stress.level != StressLevel.NORMAL) {
        Text(
          text = strings.stressCalmAdvice,
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = if (stress.level == StressLevel.HIGH) colors.redInk else colors.amberInk,
          modifier = Modifier.testTag("stress_calm_advice"),
        )
      }
    }
  }
}
