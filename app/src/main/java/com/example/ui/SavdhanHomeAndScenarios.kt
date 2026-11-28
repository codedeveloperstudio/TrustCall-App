package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.HelpOutline
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.ContactPhone
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.GraphicEq
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.RecordVoiceOver
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AppStrings
import com.example.model.AppLang
import com.example.model.HistoryFilter
import com.example.model.RiskLevel
import com.example.model.ScenarioId
import com.example.model.SosAction
import com.example.ui.theme.CarefulAmberInk
import com.example.ui.theme.SavdhanTheme
import java.text.DateFormat
import java.util.Date
import java.util.Locale

@Composable
fun HomeScreen(
  state: SavdhanUiState,
  strings: AppStrings,
  onSelectLang: (AppLang) -> Unit,
  onOpenLanguagePicker: () -> Unit,
  onSelectDarkTheme: (Boolean) -> Unit,
  onToggleGuard: (Boolean) -> Unit = {},
  onStartDemoClick: () -> Unit,
  onLiveMicClick: () -> Unit,
  onTranscribeAudioClick: () -> Unit,
  onVoiceCmdClick: () -> Unit,
  onOpenVoiceGuide: () -> Unit,
  onEditSosClick: () -> Unit,
  onSelectScenario: (ScenarioId) -> Unit,
  onSelectHistoryFilter: (HistoryFilter) -> Unit,
) {
  val colors = SavdhanTheme.colors

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Compact Executive Header: TrustCall Official Logo + Theme Toggle Icons
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = if (colors.isDark) Color(0xFFF3F7FF) else Color.Transparent,
        border = if (colors.isDark) BorderStroke(1.dp, colors.border) else null,
        modifier = Modifier.weight(1f, fill = false).padding(end = 8.dp),
      ) {
        Image(
          painter = painterResource(id = R.drawable.img_trustcall_logo_lockup),
          contentDescription = strings.appName,
          contentScale = ContentScale.Fit,
          modifier =
            Modifier.height(48.dp)
              .padding(
                horizontal = if (colors.isDark) 10.dp else 0.dp,
                vertical = if (colors.isDark) 6.dp else 2.dp,
              )
              .testTag("home_brand_logo"),
        )
      }

      // Compact Theme Segmented Switch
      Surface(
        shape = RoundedCornerShape(14.dp),
        color = colors.cardSurface,
        border = BorderStroke(1.5.dp, colors.border),
      ) {
        Row(
          modifier = Modifier.padding(4.dp),
          horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
          ThemeIconPill(
            icon = Icons.Filled.LightMode,
            label = strings.themeLight,
            selected = !state.isDarkTheme,
            onClick = { onSelectDarkTheme(false) },
            modifier = Modifier.testTag("theme_light_button"),
          )
          ThemeIconPill(
            icon = Icons.Filled.DarkMode,
            label = strings.themeDark,
            selected = state.isDarkTheme,
            onClick = { onSelectDarkTheme(true) },
            modifier = Modifier.testTag("theme_dark_button"),
          )
        }
      }
    }

    // Multi-Language Selector Card: Current Language Modal Trigger + Scrollable Quick Pills
    Surface(
      shape = RoundedCornerShape(18.dp),
      color = colors.cardSurface,
      border = BorderStroke(1.5.dp, colors.border),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Surface(
          onClick = onOpenLanguagePicker,
          shape = RoundedCornerShape(14.dp),
          color = colors.softSurface,
          border = BorderStroke(1.dp, colors.border),
          modifier =
            Modifier.fillMaxWidth()
              .heightIn(min = 52.dp)
              .testTag("open_language_picker_button"),
        ) {
          Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
          ) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(10.dp),
              modifier = Modifier.weight(1f),
            ) {
              Icon(
                imageVector = Icons.Filled.Translate,
                contentDescription = strings.languageLabel,
                tint = colors.brandInk,
                modifier = Modifier.size(24.dp),
              )
              Text(
                text =
                  if (state.lang.englishName == state.lang.nativeName) {
                    "${strings.languageLabel}: ${state.lang.nativeName}"
                  } else {
                    "${strings.languageLabel}: ${state.lang.nativeName} (${state.lang.englishName})"
                  },
                fontSize = 19.sp,
                fontWeight = FontWeight.Bold,
                color = colors.ink,
              )
            }
            Icon(
              imageVector = Icons.Filled.KeyboardArrowDown,
              contentDescription = strings.chooseLanguageTitle,
              tint = colors.ink,
              modifier = Modifier.size(26.dp),
            )
          }
        }

        Row(
          modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          AppLang.entries.forEach { langOption ->
            SegmentedPillButton(
              label = langOption.nativeName,
              selected = state.lang == langOption,
              onClick = { onSelectLang(langOption) },
              modifier = Modifier.testTag("lang_${langOption.code}_button"),
            )
          }
        }
      }
    }

    // Hero Guard Card with Logo Blue & Dark Blue Gradient + Official Mark + ON/OFF Switch
    val guardEnabled = state.isGuardEnabled
    val guardTitle = if (guardEnabled) strings.guardOnTitle else strings.guardOffTitle
    val guardSub = if (guardEnabled) strings.guardOnSub else strings.guardOffSub
    val guardGradient =
      if (guardEnabled) {
        listOf(colors.brandDarkBlue, colors.brandCobalt, colors.brandGlow)
      } else {
        listOf(Color(0xFF1A253B), Color(0xFF283654), Color(0xFF334466))
      }

    Surface(
      shape = RoundedCornerShape(24.dp),
      color = if (guardEnabled) colors.brandBlue else Color(0xFF283654),
      shadowElevation = 6.dp,
      modifier = Modifier.fillMaxWidth().testTag("hero_guard_card"),
    ) {
      Column(
        modifier =
          Modifier.fillMaxWidth()
            .background(Brush.linearGradient(colors = guardGradient))
            .drawBehind {
              val ringCenter = Offset(size.width * 0.9f, size.height * 0.16f)
              drawCircle(
                color = Color.White.copy(alpha = 0.09f),
                radius = size.minDimension * 0.45f,
                center = ringCenter,
                style = Stroke(width = 2.5.dp.toPx()),
              )
              drawCircle(
                color = Color.White.copy(alpha = 0.06f),
                radius = size.minDimension * 0.68f,
                center = ringCenter,
                style = Stroke(width = 2.dp.toPx()),
              )
            }
            .padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_trustcall_logo_mark),
            contentDescription = guardTitle,
            contentScale = ContentScale.Fit,
            modifier =
              Modifier.size(56.dp)
                .clip(RoundedCornerShape(14.dp))
                .border(1.5.dp, Color.White.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
                .alpha(if (guardEnabled) 1f else 0.7f),
          )
          Column(modifier = Modifier.weight(1f)) {
            Row(
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
              Box(
                modifier =
                  Modifier.size(10.dp)
                    .clip(CircleShape)
                    .background(if (guardEnabled) Color(0xFFB7F4C6) else Color(0xFFFCD34D)),
              )
              Text(
                text = guardTitle,
                style = MaterialTheme.typography.headlineMedium,
                color = Color.White,
                modifier = Modifier.testTag("guard_status_title"),
              )
            }
            Text(
              text = guardSub,
              fontSize = 19.sp,
              color = Color.White.copy(alpha = 0.94f),
            )
          }
          Switch(
            checked = guardEnabled,
            onCheckedChange = onToggleGuard,
            colors =
              SwitchDefaults.colors(
                checkedThumbColor = colors.brandDarkBlue,
                checkedTrackColor = Color(0xFFB7F4C6),
                checkedBorderColor = Color.White,
                uncheckedThumbColor = Color.White,
                uncheckedTrackColor = Color(0xFF0F172A),
                uncheckedBorderColor = Color.White.copy(alpha = 0.65f),
              ),
            modifier =
              Modifier.minimumInteractiveComponentSize()
                .semantics { contentDescription = guardTitle }
                .testTag("guard_toggle_switch"),
          )
        }

        Image(
          painter = painterResource(id = R.drawable.img_guard_hero),
          contentDescription = guardSub,
          contentScale = ContentScale.Crop,
          modifier =
            Modifier.fillMaxWidth()
              .height(136.dp)
              .clip(RoundedCornerShape(16.dp))
              .border(1.5.dp, Color.White.copy(alpha = 0.35f), RoundedCornerShape(16.dp))
              .alpha(if (guardEnabled) 1f else 0.6f),
        )
      }
    }

    // Primary Call Guard CTA
    Surface(
      onClick = onStartDemoClick,
      shape = RoundedCornerShape(20.dp),
      color = colors.brandBlue,
      shadowElevation = 4.dp,
      modifier = Modifier.fillMaxWidth().heightIn(min = 68.dp).testTag("start_demo_button"),
    ) {
      Row(
        modifier =
          Modifier.fillMaxWidth()
            .background(Brush.horizontalGradient(listOf(colors.brandDarkBlue, colors.brandBlue)))
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(14.dp),
          modifier = Modifier.weight(1f),
        ) {
          Box(
            modifier =
              Modifier.size(44.dp).clip(CircleShape).background(Color.White.copy(alpha = 0.2f)),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.Call,
              contentDescription = null,
              tint = Color.White,
              modifier = Modifier.size(26.dp),
            )
          }
          Text(
            text = strings.startDemoCall,
            fontSize = 21.sp,
            fontWeight = FontWeight.ExtraBold,
            color = Color.White,
          )
        }
        Icon(
          imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
          contentDescription = null,
          tint = Color.White,
          modifier = Modifier.size(28.dp),
        )
      }
    }

    // Secondary Audio Actions (Adaptive 2-column on wide screens, stacked full-width tiles on phones)
    BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
      val useTwoColumns = maxWidth >= 520.dp
      if (useTwoColumns) {
        Row(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          ActionFeatureTile(
            label = strings.liveMicMode,
            icon = Icons.Filled.Mic,
            iconBg = colors.amberBg,
            iconTint = colors.amberInk,
            onClick = onLiveMicClick,
            modifier = Modifier.weight(1f).testTag("live_mic_button"),
          )
          ActionFeatureTile(
            label = strings.transcribeAudioBtn,
            icon = Icons.Filled.GraphicEq,
            iconBg = colors.brandBg,
            iconTint = colors.brandInk,
            onClick = onTranscribeAudioClick,
            modifier = Modifier.weight(1f).testTag("transcribe_audio_button"),
          )
        }
      } else {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
          ActionFeatureTile(
            label = strings.liveMicMode,
            icon = Icons.Filled.Mic,
            iconBg = colors.amberBg,
            iconTint = colors.amberInk,
            onClick = onLiveMicClick,
            modifier = Modifier.fillMaxWidth().testTag("live_mic_button"),
          )
          ActionFeatureTile(
            label = strings.transcribeAudioBtn,
            icon = Icons.Filled.GraphicEq,
            iconBg = colors.brandBg,
            iconTint = colors.brandInk,
            onClick = onTranscribeAudioClick,
            modifier = Modifier.fillMaxWidth().testTag("transcribe_audio_button"),
          )
        }
      }
    }

    // Voice Commands Card
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
      border = BorderStroke(1.5.dp, colors.border),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
      ) {
        Button(
          onClick = onVoiceCmdClick,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = if (state.isHomeListening) colors.brandBlue else colors.selectedPillBg,
              contentColor = if (state.isHomeListening) Color.White else colors.selectedPillFg,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("voice_commands_button"),
        ) {
          Icon(Icons.Filled.RecordVoiceOver, contentDescription = null, modifier = Modifier.size(26.dp))
          Spacer(Modifier.width(10.dp))
          Text(
            text = if (state.isHomeListening) strings.voiceCommandsListening else strings.voiceCommandsBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }

        Text(text = strings.voiceCommandsList, fontSize = 20.sp, color = colors.inkMuted)

        OutlinedButton(
          onClick = onOpenVoiceGuide,
          border = BorderStroke(1.5.dp, colors.strongBorder),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = colors.softSurface,
              contentColor = colors.ink,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier =
            Modifier.fillMaxWidth()
              .heightIn(min = 64.dp)
              .testTag("see_voice_commands_button"),
        ) {
          Icon(
            imageVector = Icons.AutoMirrored.Filled.HelpOutline,
            contentDescription = null,
            modifier = Modifier.size(26.dp),
          )
          Spacer(Modifier.width(10.dp))
          Text(
            text = strings.seeVoiceCommandsBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }

        AnimatedVisibility(
          visible = state.homeVoiceFeedback != null,
          enter = fadeIn() + expandVertically(),
          exit = fadeOut() + shrinkVertically(),
        ) {
          state.homeVoiceFeedback?.let { msg ->
            NoticeBanner(
              text = msg,
              bgColor = if (state.homeVoiceError) colors.redBg else colors.softSurface,
              borderColor = if (state.homeVoiceError) colors.red else colors.border,
              textColor = if (state.homeVoiceError) colors.redInk else colors.ink,
            )
          }
        }

        AnimatedVisibility(
          visible = state.showHomeTapFallback,
          enter = fadeIn() + expandVertically(),
          exit = fadeOut() + shrinkVertically(),
        ) {
          Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            ScenarioId.entries.forEach { id ->
              val copy = strings.scenarios.getValue(id)
              OutlinedButton(
                onClick = { onSelectScenario(id) },
                border = BorderStroke(1.5.dp, colors.strongBorder),
                colors =
                  ButtonDefaults.outlinedButtonColors(
                    containerColor = colors.cardSurface,
                    contentColor = colors.ink,
                  ),
                shape = RoundedCornerShape(16.dp),
                modifier =
                  Modifier.fillMaxWidth()
                    .heightIn(min = 64.dp)
                    .testTag("quick_tap_${id.name.lowercase()}"),
              ) {
                Text("${id.name}: ${copy.title}", fontSize = 20.sp, fontWeight = FontWeight.Bold)
              }
            }
          }
        }
      }
    }

    // Emergency SOS Contact Card
    SosContactHomeCard(
      state = state,
      strings = strings,
      onEditClick = onEditSosClick,
    )

    // Recent Calls History Card (last 5 + compact scrollable filter pills)
    RecentHistoryCard(
      state = state,
      strings = strings,
      onSelectFilter = onSelectHistoryFilter,
    )

    // Last 30 Days Risk Statistics Executive Summary Card
    Stats30DayCard(state = state, strings = strings)

    // Privacy Banner & Prototype Note
    NoticeBanner(
      text = strings.privacyBanner,
      bgColor = colors.brandBg,
      borderColor = colors.brandBlue,
      textColor = colors.brandInk,
      leadingIcon = Icons.Filled.Lock,
    )
    Text(
      text = strings.prototypeNote,
      fontSize = 20.sp,
      color = colors.inkMuted,
      textAlign = TextAlign.Center,
      modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 4.dp),
    )
  }
}

@Composable
private fun SosContactHomeCard(
  state: SavdhanUiState,
  strings: AppStrings,
  onEditClick: () -> Unit,
) {
  val colors = SavdhanTheme.colors
  val contact = state.emergencyContact
  val modeLabel =
    if (contact.action == SosAction.SMS) strings.sosActionSms else strings.sosActionCall

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
    border = BorderStroke(1.5.dp, colors.red.copy(alpha = 0.55f)),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier.fillMaxWidth().testTag("sos_contact_card"),
  ) {
    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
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
              Modifier.size(44.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colors.redBg),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = Icons.Filled.ContactPhone,
              contentDescription = null,
              tint = colors.redInk,
              modifier = Modifier.size(26.dp),
            )
          }
          Text(
            text = strings.sosCardTitle,
            style = MaterialTheme.typography.titleLarge,
            color = colors.ink,
          )
        }
        OutlinedButton(
          onClick = onEditClick,
          border = BorderStroke(1.5.dp, colors.strongBorder),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = colors.softSurface,
              contentColor = colors.ink,
            ),
          shape = RoundedCornerShape(12.dp),
          contentPadding = PaddingValues(horizontal = 14.dp, vertical = 8.dp),
          modifier = Modifier.heightIn(min = 48.dp).testTag("sos_edit_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.Edit,
            contentDescription = null,
            modifier = Modifier.size(20.dp),
          )
          Spacer(Modifier.width(6.dp))
          Text(
            text = strings.sosEditBtn,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }
      }

      Column(
        modifier =
          Modifier.fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(colors.softSurface)
            .border(1.dp, colors.border, RoundedCornerShape(14.dp))
            .padding(14.dp),
        verticalArrangement = Arrangement.spacedBy(6.dp),
      ) {
        Text(
          text = "${contact.name} • ${contact.phone}",
          fontSize = 20.sp,
          fontWeight = FontWeight.ExtraBold,
          color = colors.ink,
        )
        Box(
          modifier =
            Modifier.clip(RoundedCornerShape(999.dp))
              .background(colors.redBg)
              .padding(horizontal = 12.dp, vertical = 4.dp),
        ) {
          Text(
            text = modeLabel,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colors.redInk,
          )
        }
      }
    }
  }
}

@Composable
private fun ThemeIconPill(
  icon: ImageVector,
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = SavdhanTheme.colors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(10.dp),
    color = if (selected) colors.selectedPillBg else Color.Transparent,
    modifier =
      modifier.minimumInteractiveComponentSize()
        .size(48.dp)
        .semantics { contentDescription = label },
  ) {
    Box(contentAlignment = Alignment.Center) {
      Icon(
        imageVector = icon,
        contentDescription = label,
        tint = if (selected) colors.selectedPillFg else colors.ink,
        modifier = Modifier.size(24.dp),
      )
    }
  }
}

@Composable
private fun ActionFeatureTile(
  label: String,
  icon: ImageVector,
  iconBg: Color,
  iconTint: Color,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
) {
  val colors = SavdhanTheme.colors
  Surface(
    onClick = onClick,
    shape = RoundedCornerShape(18.dp),
    color = colors.cardSurface,
    border = BorderStroke(1.5.dp, colors.border),
    tonalElevation = 1.dp,
    shadowElevation = 1.dp,
    modifier = modifier.heightIn(min = 68.dp),
  ) {
    Row(
      modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 12.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        modifier = Modifier.weight(1f).padding(end = 8.dp),
      ) {
        Box(
          modifier =
            Modifier.size(44.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(iconBg),
          contentAlignment = Alignment.Center,
        ) {
          Icon(
            imageVector = icon,
            contentDescription = null,
            tint = iconTint,
            modifier = Modifier.size(26.dp),
          )
        }
        Text(
          text = label,
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = colors.ink,
        )
      }
      Icon(
        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
        contentDescription = null,
        tint = colors.inkMuted,
        modifier = Modifier.size(26.dp),
      )
    }
  }
}

@Composable
private fun SegmentedPillButton(
  label: String,
  selected: Boolean,
  onClick: () -> Unit,
  modifier: Modifier = Modifier,
  icon: ImageVector? = null,
) {
  val colors = SavdhanTheme.colors
  Button(
    onClick = onClick,
    colors =
      ButtonDefaults.buttonColors(
        containerColor = if (selected) colors.selectedPillBg else Color.Transparent,
        contentColor = if (selected) colors.selectedPillFg else colors.ink,
      ),
    elevation = null,
    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
    shape = RoundedCornerShape(12.dp),
    modifier = modifier.heightIn(min = 48.dp),
  ) {
    if (icon != null) {
      Icon(icon, contentDescription = null, modifier = Modifier.size(22.dp))
      Spacer(Modifier.width(8.dp))
    }
    Text(text = label, fontSize = 20.sp, fontWeight = FontWeight.Bold)
  }
}

@Composable
private fun RecentHistoryCard(
  state: SavdhanUiState,
  strings: AppStrings,
  onSelectFilter: (HistoryFilter) -> Unit,
) {
  val colors = SavdhanTheme.colors
  val filtered =
    when (state.historyFilter) {
      HistoryFilter.ALL -> state.recentHistory
      HistoryFilter.SAFE -> state.recentHistory.filter { it.level == RiskLevel.SAFE }
      HistoryFilter.CAREFUL -> state.recentHistory.filter { it.level == RiskLevel.CAREFUL }
      HistoryFilter.DANGER -> state.recentHistory.filter { it.level == RiskLevel.DANGER }
    }

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
    border = BorderStroke(1.5.dp, colors.border),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
      Text(
        text = strings.recentCallsHeading,
        style = MaterialTheme.typography.titleLarge,
        color = colors.ink,
      )

      // Horizontal Pill Filter Bar
      val filterOptions =
        listOf(
          HistoryFilter.ALL to strings.filterAll,
          HistoryFilter.SAFE to strings.levels.getValue(RiskLevel.SAFE),
          HistoryFilter.CAREFUL to strings.levels.getValue(RiskLevel.CAREFUL),
          HistoryFilter.DANGER to strings.levels.getValue(RiskLevel.DANGER),
        )
      Row(
        modifier = Modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
      ) {
        filterOptions.forEach { (filter, label) ->
          val selected = state.historyFilter == filter
          Box(
            modifier =
              Modifier.heightIn(min = 48.dp)
                .clip(RoundedCornerShape(999.dp))
                .background(if (selected) colors.selectedPillBg else colors.softSurface)
                .border(
                  1.5.dp,
                  if (selected) colors.selectedPillBg else colors.border,
                  RoundedCornerShape(999.dp),
                )
                .clickable(role = Role.RadioButton) { onSelectFilter(filter) }
                .padding(horizontal = 18.dp, vertical = 10.dp)
                .testTag("history_filter_${filter.name.lowercase()}"),
            contentAlignment = Alignment.Center,
          ) {
            Text(
              text = label,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = if (selected) colors.selectedPillFg else colors.ink,
            )
          }
        }
      }

      if (state.recentHistory.isEmpty()) {
        Column(
          modifier =
            Modifier.fillMaxWidth()
              .clip(RoundedCornerShape(16.dp))
              .background(colors.softSurface)
              .padding(16.dp),
          horizontalAlignment = Alignment.CenterHorizontally,
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Image(
            painter = painterResource(id = R.drawable.img_empty_calls),
            contentDescription = strings.noRecentCalls,
            contentScale = ContentScale.Crop,
            modifier =
              Modifier.fillMaxWidth()
                .height(128.dp)
                .clip(RoundedCornerShape(12.dp)),
          )
          Text(
            text = strings.noRecentCalls,
            fontSize = 20.sp,
            fontWeight = FontWeight.SemiBold,
            color = colors.inkMuted,
            textAlign = TextAlign.Center,
          )
        }
      } else if (filtered.isEmpty()) {
        Text(text = strings.noFilteredCalls, fontSize = 20.sp, color = colors.inkMuted)
      } else {
        val locale = state.lang.toJavaLocale()
        val fmt = DateFormat.getDateTimeInstance(DateFormat.MEDIUM, DateFormat.SHORT, locale)
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
          filtered.forEach { entry ->
            val (badgeBg, badgeFg, icon) =
              when (entry.level) {
                RiskLevel.SAFE -> Triple(colors.green, Color.White, Icons.Filled.VerifiedUser)
                RiskLevel.CAREFUL -> Triple(colors.amber, CarefulAmberInk, Icons.Filled.WarningAmber)
                RiskLevel.DANGER -> Triple(colors.red, Color.White, Icons.Filled.Report)
              }

            Row(
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(14.dp))
                  .background(colors.softSurface)
                  .border(1.5.dp, colors.border, RoundedCornerShape(14.dp))
                  .padding(horizontal = 14.dp, vertical = 12.dp),
              verticalAlignment = Alignment.CenterVertically,
              horizontalArrangement = Arrangement.SpaceBetween,
            ) {
              Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f).padding(end = 8.dp),
              ) {
                Icon(
                  imageVector = icon,
                  contentDescription = null,
                  tint = badgeBg,
                  modifier = Modifier.size(24.dp),
                )
                Text(
                  text = fmt.format(Date(entry.timestampMs)),
                  fontSize = 20.sp,
                  fontWeight = FontWeight.SemiBold,
                  color = colors.ink,
                )
              }
              Box(
                modifier =
                  Modifier.clip(RoundedCornerShape(999.dp))
                    .background(badgeBg)
                    .padding(horizontal = 14.dp, vertical = 6.dp),
              ) {
                Text(
                  text = strings.levels.getValue(entry.level),
                  fontSize = 20.sp,
                  fontWeight = FontWeight.ExtraBold,
                  color = badgeFg,
                )
              }
            }
          }
        }
      }
    }
  }
}

@Composable
private fun Stats30DayCard(state: SavdhanUiState, strings: AppStrings) {
  val colors = SavdhanTheme.colors
  val stats = state.stats30Day
  val chartDescription =
    "${strings.statsHeading}: ${strings.totalCallsLabel} ${stats.total}, " +
      "${strings.levels.getValue(RiskLevel.DANGER)} ${stats.danger}, " +
      "${strings.levels.getValue(RiskLevel.CAREFUL)} ${stats.careful}, " +
      "${strings.levels.getValue(RiskLevel.SAFE)} ${stats.safe}"

  Card(
    shape = RoundedCornerShape(20.dp),
    colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
    border = BorderStroke(1.5.dp, colors.border),
    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    modifier = Modifier.fillMaxWidth().semantics { contentDescription = chartDescription },
  ) {
    Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
      Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Text(
          text = strings.statsHeading,
          style = MaterialTheme.typography.titleLarge,
          color = colors.ink,
          modifier = Modifier.weight(1f).padding(end = 8.dp),
        )
        if (stats.total > 0) {
          Surface(
            shape = RoundedCornerShape(999.dp),
            color = colors.softSurface,
            border = BorderStroke(1.5.dp, colors.border),
          ) {
            Text(
              text = "${stats.total}",
              fontSize = 20.sp,
              fontWeight = FontWeight.ExtraBold,
              color = colors.ink,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 4.dp),
            )
          }
        }
      }

      if (stats.total == 0) {
        Text(text = strings.noStatsCalls, fontSize = 20.sp, color = colors.inkMuted)
      } else {
        // 2x2 KPI Metric Grid (Total, Danger, Careful, Safe)
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            StatKpiTile(
              count = stats.total,
              label = strings.totalCallsLabel,
              accent = colors.ink,
              bg = colors.softSurface,
              modifier = Modifier.weight(1f),
            )
            StatKpiTile(
              count = stats.danger,
              label = strings.levels.getValue(RiskLevel.DANGER),
              accent = colors.redInk,
              bg = colors.redBg,
              modifier = Modifier.weight(1f),
            )
          }
          Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            StatKpiTile(
              count = stats.careful,
              label = strings.levels.getValue(RiskLevel.CAREFUL),
              accent = colors.amberInk,
              bg = colors.amberBg,
              modifier = Modifier.weight(1f),
            )
            StatKpiTile(
              count = stats.safe,
              label = strings.levels.getValue(RiskLevel.SAFE),
              accent = colors.greenInk,
              bg = colors.greenBg,
              modifier = Modifier.weight(1f),
            )
          }
        }

        // Stacked Proportional Bar
        Row(
          modifier =
            Modifier.fillMaxWidth()
              .height(22.dp)
              .clip(RoundedCornerShape(999.dp))
              .background(colors.softSurface)
              .border(1.dp, colors.border, RoundedCornerShape(999.dp)),
        ) {
          if (stats.danger > 0) {
            Box(Modifier.weight(stats.danger.toFloat()).height(22.dp).background(colors.red))
          }
          if (stats.careful > 0) {
            Box(Modifier.weight(stats.careful.toFloat()).height(22.dp).background(colors.amber))
          }
          if (stats.safe > 0) {
            Box(Modifier.weight(stats.safe.toFloat()).height(22.dp).background(colors.green))
          }
        }
      }
    }
  }
}

@Composable
private fun StatKpiTile(
  count: Int,
  label: String,
  accent: Color,
  bg: Color,
  modifier: Modifier = Modifier,
) {
  val colors = SavdhanTheme.colors
  Row(
    modifier =
      modifier.clip(RoundedCornerShape(14.dp))
        .background(bg)
        .border(1.dp, colors.border, RoundedCornerShape(14.dp))
        .padding(horizontal = 14.dp, vertical = 12.dp),
    verticalAlignment = Alignment.CenterVertically,
    horizontalArrangement = Arrangement.SpaceBetween,
  ) {
    Text(
      text = label,
      fontSize = 20.sp,
      fontWeight = FontWeight.Bold,
      color = colors.ink,
      modifier = Modifier.weight(1f).padding(end = 6.dp),
    )
    Text(
      text = count.toString(),
      style = MaterialTheme.typography.headlineMedium,
      color = accent,
    )
  }
}

@Composable
fun ScenariosScreen(
  strings: AppStrings,
  onBackHome: () -> Unit,
  onSelectScenario: (ScenarioId) -> Unit,
) {
  BackHandler { onBackHome() }
  val colors = SavdhanTheme.colors

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    BackToHomeButton(label = strings.backToHome, onClick = onBackHome)

    Text(
      text = strings.chooseDemoTitle,
      style = MaterialTheme.typography.headlineMedium,
      color = colors.ink,
    )

    ScenarioId.entries.forEach { id ->
      val copy = strings.scenarios.getValue(id)
      val isSafe = id == ScenarioId.D
      val (scenarioIcon, iconBg, iconTint) =
        when (id) {
          ScenarioId.A -> Triple(Icons.Filled.Gavel, colors.redBg, colors.redInk)
          ScenarioId.B -> Triple(Icons.Filled.AccountBalance, colors.amberBg, colors.amberInk)
          ScenarioId.C -> Triple(Icons.Filled.LocalShipping, colors.amberBg, colors.amberInk)
          ScenarioId.D -> Triple(Icons.Filled.Groups, colors.greenBg, colors.greenInk)
        }

      Surface(
        onClick = { onSelectScenario(id) },
        shape = RoundedCornerShape(20.dp),
        color = if (isSafe) colors.greenBg else colors.cardSurface,
        border = BorderStroke(1.5.dp, if (isSafe) colors.green else colors.border),
        tonalElevation = 2.dp,
        shadowElevation = 2.dp,
        modifier = Modifier.fillMaxWidth().heightIn(min = 88.dp).testTag("scenario_${id.name.lowercase()}"),
      ) {
        Row(
          modifier = Modifier.padding(18.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
          Box(
            modifier =
              Modifier.size(54.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(if (isSafe) colors.green else iconBg),
            contentAlignment = Alignment.Center,
          ) {
            Icon(
              imageVector = scenarioIcon,
              contentDescription = null,
              tint = if (isSafe) Color.White else iconTint,
              modifier = Modifier.size(30.dp),
            )
          }
          Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = "${id.name} • ${copy.title}",
              fontSize = 22.sp,
              fontWeight = FontWeight.ExtraBold,
              color = colors.ink,
            )
            Text(text = copy.desc, fontSize = 20.sp, color = colors.inkMuted)
          }
          Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = null,
            tint = colors.inkMuted,
            modifier = Modifier.size(28.dp),
          )
        }
      }
    }
  }
}

@Composable
fun BackToHomeButton(label: String, onClick: () -> Unit) {
  val colors = SavdhanTheme.colors
  OutlinedButton(
    onClick = onClick,
    border = BorderStroke(1.5.dp, colors.strongBorder),
    colors = ButtonDefaults.outlinedButtonColors(containerColor = colors.cardSurface, contentColor = colors.ink),
    shape = RoundedCornerShape(16.dp),
    modifier = Modifier.heightIn(min = 64.dp).testTag("back_home_button"),
  ) {
    Icon(
      imageVector = Icons.AutoMirrored.Filled.ArrowBack,
      contentDescription = label,
      modifier = Modifier.size(24.dp),
    )
    Spacer(Modifier.width(8.dp))
    Text(text = label, fontSize = 20.sp, fontWeight = FontWeight.Bold)
  }
}

@Composable
fun NoticeBanner(
  text: String,
  bgColor: Color,
  borderColor: Color,
  textColor: Color,
  leadingIcon: ImageVector? = null,
) {
  Surface(
    shape = RoundedCornerShape(16.dp),
    color = bgColor,
    border = BorderStroke(1.5.dp, borderColor),
    modifier = Modifier.fillMaxWidth(),
  ) {
    Row(
      modifier = Modifier.padding(14.dp),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
      if (leadingIcon != null) {
        Icon(
          imageVector = leadingIcon,
          contentDescription = null,
          tint = textColor,
          modifier = Modifier.size(26.dp),
        )
      }
      Text(
        text = text,
        fontSize = 20.sp,
        fontWeight = FontWeight.SemiBold,
        color = textColor,
        modifier = Modifier.weight(1f),
      )
    }
  }
}
