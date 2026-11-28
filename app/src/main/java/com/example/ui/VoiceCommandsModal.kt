package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.AppStrings
import com.example.data.VoiceCommandGuideItem
import com.example.model.VoiceCommand
import com.example.ui.theme.SavdhanTheme

@Composable
fun VoiceCommandsModal(
  visible: Boolean,
  strings: AppStrings,
  onDismiss: () -> Unit,
  onSpeakCommand: () -> Unit,
) {
  if (!visible) return

  val colors = SavdhanTheme.colors

  Dialog(
    onDismissRequest = onDismiss,
    properties = DialogProperties(usePlatformDefaultWidth = false),
  ) {
    Surface(
      shape = RoundedCornerShape(24.dp),
      color = colors.cardSurface,
      border = BorderStroke(2.dp, colors.strongBorder),
      shadowElevation = 12.dp,
      modifier =
        Modifier.fillMaxWidth()
          .padding(16.dp)
          .widthIn(max = 480.dp)
          .testTag("voice_commands_modal"),
    ) {
      Column(
        modifier = Modifier.padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        // Header row
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Box(
            modifier =
              Modifier.size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(colors.brandBg),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.RecordVoiceOver,
              contentDescription = null,
              tint = colors.brandInk,
              modifier = Modifier.size(28.dp),
            )
          }

          Text(
            text = strings.voiceModalTitle,
            fontSize = 24.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colors.ink,
            modifier = Modifier.weight(1f),
          )

          IconButton(
            onClick = onDismiss,
            modifier =
              Modifier.minimumInteractiveComponentSize()
                .size(48.dp)
                .testTag("voice_commands_modal_top_close"),
          ) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = strings.voiceModalCloseBtn,
              tint = colors.ink,
              modifier = Modifier.size(28.dp),
            )
          }
        }

        Text(
          text = strings.voiceModalSubtitle,
          fontSize = 20.sp,
          color = colors.inkMuted,
        )

        // Scrollable list of all supported voice commands with icons
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .weight(1f, fill = false)
              .heightIn(max = 420.dp)
              .verticalScroll(rememberScrollState()),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          strings.voiceCommandGuide.forEach { item ->
            VoiceCommandGuideRow(item = item, strings = strings)
          }
        }

        // Primary action: Speak now
        Button(
          onClick = {
            onDismiss()
            onSpeakCommand()
          },
          colors = ButtonDefaults.buttonColors(containerColor = colors.brandBlue, contentColor = Color.White),
          shape = RoundedCornerShape(16.dp),
          modifier =
            Modifier.fillMaxWidth()
              .heightIn(min = 64.dp)
              .testTag("voice_commands_modal_speak_button"),
        ) {
          Icon(Icons.Filled.Mic, contentDescription = null, modifier = Modifier.size(26.dp))
          Spacer(Modifier.width(10.dp))
          Text(
            text = strings.voiceModalSpeakBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }

        // Close button
        OutlinedButton(
          onClick = onDismiss,
          border = BorderStroke(2.dp, colors.strongBorder),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = colors.cardSurface,
              contentColor = colors.ink,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier =
            Modifier.fillMaxWidth()
              .heightIn(min = 64.dp)
              .testTag("voice_commands_modal_close_button"),
        ) {
          Text(
            text = strings.voiceModalCloseBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun VoiceCommandGuideRow(
  item: VoiceCommandGuideItem,
  strings: AppStrings,
) {
  val colors = SavdhanTheme.colors
  val (icon, badgeBg, badgeFg) = voiceCommandVisuals(item.command)

  Surface(
    shape = RoundedCornerShape(16.dp),
    color = colors.softSurface,
    border = BorderStroke(2.dp, colors.border),
    modifier =
      Modifier.fillMaxWidth()
        .testTag("voice_cmd_row_${item.command.name.lowercase()}"),
  ) {
    Row(
      modifier = Modifier.padding(14.dp),
      verticalAlignment = Alignment.Top,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      Box(
        modifier =
          Modifier.size(48.dp)
            .clip(RoundedCornerShape(12.dp))
            .background(badgeBg),
        contentAlignment = Alignment.Center,
      ) {
        Icon(
          imageVector = icon,
          contentDescription = null,
          tint = badgeFg,
          modifier = Modifier.size(28.dp),
        )
      }

      Column(
        modifier = Modifier.weight(1f),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = item.phrase,
          fontSize = 20.sp,
          fontWeight = FontWeight.ExtraBold,
          color = colors.ink,
        )
        Text(
          text = item.description,
          fontSize = 20.sp,
          color = colors.inkMuted,
        )
        Surface(
          shape = RoundedCornerShape(999.dp),
          color = colors.cardSurface,
          border = BorderStroke(1.5.dp, colors.strongBorder),
        ) {
          Text(
            text = if (item.duringCallOnly) strings.voiceModalWhenInCall else strings.voiceModalWhenAnytime,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.ink,
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
          )
        }
      }
    }
  }
}

@Composable
private fun voiceCommandVisuals(command: VoiceCommand): Triple<ImageVector, Color, Color> {
  val colors = SavdhanTheme.colors
  return when (command) {
    VoiceCommand.START_A -> Triple(Icons.Filled.Gavel, colors.amberBg, colors.amberInk)
    VoiceCommand.START_B -> Triple(Icons.Filled.AccountBalance, colors.amberBg, colors.amberInk)
    VoiceCommand.START_C -> Triple(Icons.Filled.LocalShipping, colors.amberBg, colors.amberInk)
    VoiceCommand.START_D -> Triple(Icons.Filled.Groups, colors.greenBg, colors.greenInk)
    VoiceCommand.IS_REAL -> Triple(Icons.Filled.VerifiedUser, colors.greenBg, colors.greenInk)
    VoiceCommand.HANG_UP -> Triple(Icons.Filled.CallEnd, colors.redBg, colors.redInk)
  }
}
