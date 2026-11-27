package com.example.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Message
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContactPhone
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.AppStrings
import com.example.model.EmergencyContactConfig
import com.example.model.SosAction
import com.example.model.SosHelper
import com.example.ui.theme.SavdhanTheme

@Composable
fun EmergencySosDialog(
  visible: Boolean,
  config: EmergencyContactConfig,
  strings: AppStrings,
  onDismiss: () -> Unit,
  onSave: (name: String, phone: String, action: SosAction) -> Unit,
) {
  if (!visible) return

  val colors = SavdhanTheme.colors
  var name by remember(visible, config) { mutableStateOf(config.name) }
  var phone by remember(visible, config) { mutableStateOf(config.phone) }
  var action by remember(visible, config) { mutableStateOf(config.action) }
  var showPhoneError by remember(visible) { mutableStateOf(false) }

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
        Modifier.padding(16.dp)
          .widthIn(max = 480.dp)
          .fillMaxWidth()
          .testTag("sos_settings_dialog"),
    ) {
      Column(
        modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Box(
            modifier =
              Modifier.size(48.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(colors.redBg),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.ContactPhone,
              contentDescription = null,
              tint = colors.redInk,
              modifier = Modifier.size(28.dp),
            )
          }
          Text(
            text = strings.sosDialogTitle,
            style = MaterialTheme.typography.headlineMedium,
            color = colors.ink,
            modifier = Modifier.weight(1f),
          )
          IconButton(
            onClick = onDismiss,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("sos_dialog_close_icon"),
          ) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = strings.sosCancelBtn,
              tint = colors.ink,
              modifier = Modifier.size(28.dp),
            )
          }
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = strings.sosNameLabel,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colors.ink,
          )
          OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            singleLine = true,
            textStyle = TextStyle(fontSize = 20.sp, color = colors.ink),
            shape = RoundedCornerShape(16.dp),
            keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.softSurface,
                unfocusedContainerColor = colors.softSurface,
                focusedBorderColor = colors.ink,
                unfocusedBorderColor = colors.strongBorder,
                cursorColor = colors.ink,
              ),
            modifier = Modifier.fillMaxWidth().testTag("sos_name_input"),
          )
        }

        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
          Text(
            text = strings.sosPhoneLabel,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colors.ink,
          )
          OutlinedTextField(
            value = phone,
            onValueChange = {
              phone = it
              if (showPhoneError && SosHelper.isValidPhone(it)) {
                showPhoneError = false
              }
            },
            singleLine = true,
            isError = showPhoneError,
            textStyle = TextStyle(fontSize = 20.sp, color = colors.ink),
            shape = RoundedCornerShape(16.dp),
            keyboardOptions =
              KeyboardOptions(
                keyboardType = KeyboardType.Phone,
                imeAction = ImeAction.Done,
              ),
            colors =
              OutlinedTextFieldDefaults.colors(
                focusedContainerColor = colors.softSurface,
                unfocusedContainerColor = colors.softSurface,
                focusedBorderColor = colors.ink,
                unfocusedBorderColor = colors.strongBorder,
                errorBorderColor = colors.red,
                cursorColor = colors.ink,
              ),
            modifier = Modifier.fillMaxWidth().testTag("sos_phone_input"),
          )
          if (showPhoneError) {
            Text(
              text = strings.sosInvalidPhoneError,
              fontSize = 20.sp,
              fontWeight = FontWeight.SemiBold,
              color = colors.redInk,
            )
          }
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Text(
            text = strings.sosActionLabel,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colors.ink,
          )
          SosActionOptionRow(
            label = strings.sosActionSms,
            icon = Icons.AutoMirrored.Filled.Message,
            selected = action == SosAction.SMS,
            onClick = { action = SosAction.SMS },
            modifier = Modifier.testTag("sos_action_sms_radio"),
          )
          SosActionOptionRow(
            label = strings.sosActionCall,
            icon = Icons.Filled.Call,
            selected = action == SosAction.CALL,
            onClick = { action = SosAction.CALL },
            modifier = Modifier.testTag("sos_action_call_radio"),
          )
        }

        Button(
          onClick = {
            if (!SosHelper.isValidPhone(phone)) {
              showPhoneError = true
            } else {
              onSave(name, phone, action)
            }
          },
          colors = ButtonDefaults.buttonColors(containerColor = colors.red, contentColor = Color.White),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("sos_save_button"),
        ) {
          Text(
            text = strings.sosSaveBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
          )
        }

        OutlinedButton(
          onClick = onDismiss,
          border = BorderStroke(2.dp, colors.strongBorder),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = colors.cardSurface,
              contentColor = colors.ink,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("sos_cancel_button"),
        ) {
          Text(
            text = strings.sosCancelBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

@Composable
private fun SosActionOptionRow(
  label: String,
  icon: ImageVector,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = SavdhanTheme.colors
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = if (selected) colors.redBg else colors.softSurface,
    border = BorderStroke(2.dp, if (selected) colors.red else colors.border),
    modifier =
      modifier
        .fillMaxWidth()
        .heightIn(min = 60.dp)
        .clip(RoundedCornerShape(16.dp))
        .clickable(role = Role.RadioButton, onClick = onClick),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
      RadioButton(
        selected = selected,
        onClick = null,
        colors =
          RadioButtonDefaults.colors(
            selectedColor = colors.red,
            unselectedColor = colors.inkMuted,
          ),
      )
      Icon(
        imageVector = icon,
        contentDescription = null,
        tint = if (selected) colors.redInk else colors.ink,
        modifier = Modifier.size(24.dp),
      )
      Spacer(Modifier.width(2.dp))
      Text(
        text = label,
        fontSize = 20.sp,
        fontWeight = if (selected) FontWeight.ExtraBold else FontWeight.SemiBold,
        color = colors.ink,
        modifier = Modifier.weight(1f),
      )
    }
  }
}
