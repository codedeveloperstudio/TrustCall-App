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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.AppStrings
import com.example.model.AppLang
import com.example.ui.theme.SavdhanTheme

@Composable
fun LanguagePickerModal(
  visible: Boolean,
  selectedLang: AppLang,
  strings: AppStrings,
  onSelectLang: (AppLang) -> Unit,
  onDismiss: () -> Unit,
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
          .padding(horizontal = 16.dp, vertical = 24.dp)
          .widthIn(max = 560.dp)
          .testTag("language_picker_modal"),
    ) {
      Column(
        modifier = Modifier.padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.SpaceBetween,
        ) {
          Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            modifier = Modifier.weight(1f),
          ) {
            Box(
              modifier =
                Modifier.size(44.dp)
                  .clip(RoundedCornerShape(12.dp))
                  .background(colors.brandBg),
              contentAlignment = Alignment.Center,
            ) {
              Icon(
                imageVector = Icons.Filled.Translate,
                contentDescription = null,
                tint = colors.brandInk,
                modifier = Modifier.size(26.dp),
              )
            }
            Text(
              text = strings.chooseLanguageTitle,
              style = MaterialTheme.typography.headlineSmall,
              fontWeight = FontWeight.ExtraBold,
              color = colors.ink,
            )
          }
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("close_language_picker_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = strings.voiceModalCloseBtn,
              tint = colors.ink,
            )
          }
        }

        Column(
          modifier =
            Modifier.fillMaxWidth()
              .heightIn(max = 440.dp)
              .verticalScroll(rememberScrollState()),
          verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          AppLang.entries.forEach { lang ->
            val isSelected = lang == selectedLang
            Surface(
              onClick = { onSelectLang(lang) },
              shape = RoundedCornerShape(16.dp),
              color = if (isSelected) colors.brandBg else colors.softSurface,
              border =
                BorderStroke(
                  width = if (isSelected) 2.dp else 1.dp,
                  color = if (isSelected) colors.brandBlue else colors.border,
                ),
              modifier =
                Modifier.fillMaxWidth()
                  .heightIn(min = 60.dp)
                  .testTag("modal_lang_${lang.code}_button"),
            ) {
              Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
              ) {
                Column(
                  modifier = Modifier.weight(1f),
                  verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                  Text(
                    text = lang.nativeName,
                    fontSize = 21.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = if (isSelected) colors.brandInk else colors.ink,
                  )
                  if (lang.englishName != lang.nativeName) {
                    Text(
                      text = lang.englishName,
                      fontSize = 16.sp,
                      fontWeight = FontWeight.SemiBold,
                      color = colors.inkMuted,
                    )
                  }
                }
                if (isSelected) {
                  Box(
                    modifier =
                      Modifier.size(32.dp)
                        .clip(CircleShape)
                        .background(colors.brandBlue),
                    contentAlignment = Alignment.Center,
                  ) {
                    Icon(
                      imageVector = Icons.Filled.Check,
                      contentDescription = lang.englishName,
                      tint = Color.White,
                      modifier = Modifier.size(20.dp),
                    )
                  }
                }
              }
            }
          }
        }

        Button(
          onClick = onDismiss,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = colors.selectedPillBg,
              contentColor = colors.selectedPillFg,
            ),
          shape = RoundedCornerShape(14.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 54.dp),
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
