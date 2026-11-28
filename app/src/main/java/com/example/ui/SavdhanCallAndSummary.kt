package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Message
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Mic
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AppStrings
import com.example.engine.ScamDetector
import com.example.model.CallMode
import com.example.model.RiskLevel
import com.example.model.SosAction
import com.example.model.TranscriptBubble
import com.example.ui.theme.CarefulAmberInk
import com.example.ui.theme.NavyInk
import com.example.ui.theme.SavdhanTheme

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun LiveCallScreen(
  state: SavdhanUiState,
  strings: AppStrings,
  onBackHome: () -> Unit,
  onTurnGuardOn: () -> Unit = {},
  onSubmitManualLine: (String) -> Unit,
  onTogglePause: () -> Unit,
  onEndCall: () -> Unit,
  onIsCallRealClick: () -> Unit,
  onEmergencySos: () -> Unit,
  onTriggerAlternateSos: (SosAction) -> Unit,
  onDismissSosBanner: () -> Unit,
  onTogglePrivacyMode: () -> Unit,
  onSetTranscriptRevealed: (Boolean) -> Unit,
) {
  BackHandler { onBackHome() }
  val colors = SavdhanTheme.colors

  var manualInput by rememberSaveable { mutableStateOf("") }
  val scrollState = rememberScrollState()
  val transcriptScroll = rememberScrollState()

  LaunchedEffect(state.transcript.size, state.interimSpeech) {
    transcriptScroll.animateScrollTo(transcriptScroll.maxValue)
  }

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(scrollState),
    verticalArrangement = Arrangement.spacedBy(16.dp),
  ) {
    // Header Bar: Back to Home + Live Call Timer Pill
    Row(
      modifier = Modifier.fillMaxWidth(),
      verticalAlignment = Alignment.CenterVertically,
      horizontalArrangement = Arrangement.SpaceBetween,
    ) {
      BackToHomeButton(label = strings.backToHome, onClick = onBackHome)

      Surface(
        shape = RoundedCornerShape(16.dp),
        color = colors.cardSurface,
        border = BorderStroke(2.dp, if (!state.isPaused) colors.brandBlue else colors.border),
        tonalElevation = 2.dp,
      ) {
        val mins = (state.elapsedSeconds / 60).toString().padStart(2, '0')
        val secs = (state.elapsedSeconds % 60).toString().padStart(2, '0')
        Row(
          modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          Box(
            modifier =
              Modifier.size(12.dp)
                .clip(CircleShape)
                .background(if (!state.isPaused) colors.red else colors.inkMuted),
          )
          Text(
            text = "$mins:$secs",
            fontSize = 22.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colors.ink,
          )
        }
      }
    }

    val titleText =
      if (state.callMode == CallMode.DEMO && state.scenarioId != null) {
        "${strings.liveCallDemoTitle}: ${strings.scenarios.getValue(state.scenarioId).title}"
      } else {
        strings.liveCallMicTitle
      }
    Text(
      text = titleText,
      style = MaterialTheme.typography.headlineMedium,
      color = colors.ink,
    )

    if (!state.isGuardEnabled) {
      Surface(
        shape = RoundedCornerShape(16.dp),
        color = colors.amberBg,
        border = BorderStroke(2.dp, colors.amber),
        modifier = Modifier.fillMaxWidth().testTag("live_call_guard_off_banner"),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.WarningAmber,
            contentDescription = null,
            tint = colors.amberInk,
            modifier = Modifier.size(26.dp),
          )
          Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
            Text(
              text = strings.guardOffTitle,
              fontSize = 18.sp,
              fontWeight = FontWeight.ExtraBold,
              color = colors.ink,
            )
            Text(
              text = strings.guardOffSub,
              fontSize = 16.sp,
              color = colors.ink,
            )
          }
          Button(
            onClick = onTurnGuardOn,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = colors.brandBlue,
                contentColor = Color.White,
              ),
            shape = RoundedCornerShape(12.dp),
            modifier =
              Modifier.heightIn(min = 48.dp)
                .testTag("live_call_turn_guard_on_button"),
          ) {
            Text(
              text = strings.guardTurnOnBtn,
              fontSize = 16.sp,
              fontWeight = FontWeight.Bold,
            )
          }
        }
      }
    }

    // Risk Meter Card + Caught Signal Chips
    val (riskBg, riskBorder, riskAccent, riskIcon) =
      when (state.riskLevel) {
        RiskLevel.SAFE -> RiskVisuals(colors.greenBg, colors.green, colors.green, Icons.Filled.VerifiedUser)
        RiskLevel.CAREFUL -> RiskVisuals(colors.amberBg, colors.amber, colors.amber, Icons.Filled.WarningAmber)
        RiskLevel.DANGER -> RiskVisuals(colors.redBg, colors.red, colors.red, Icons.Filled.Report)
      }
    val animatedRiskFill by
      animateFloatAsState(
        targetValue = (state.score / 100f).coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 320),
        label = "risk_fill",
      )

    Surface(
      shape = RoundedCornerShape(20.dp),
      color = riskBg,
      border = BorderStroke(3.dp, riskBorder),
      shadowElevation = 3.dp,
      modifier = Modifier.fillMaxWidth(),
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
            Icon(
              imageVector = riskIcon,
              contentDescription = null,
              tint = riskAccent,
              modifier = Modifier.size(32.dp),
            )
            Text(
              text = strings.levels.getValue(state.riskLevel),
              style = MaterialTheme.typography.headlineMedium,
              color = colors.ink,
            )
          }
          Surface(
            shape = RoundedCornerShape(999.dp),
            color = colors.cardSurface,
            border = BorderStroke(2.dp, colors.strongBorder),
          ) {
            Text(
              text = "${state.score} / 100",
              fontSize = 20.sp,
              fontWeight = FontWeight.ExtraBold,
              color = colors.ink,
              modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
            )
          }
        }

        // Animated Progress Track
        Box(
          modifier =
            Modifier.fillMaxWidth()
              .height(18.dp)
              .clip(RoundedCornerShape(999.dp))
              .background(colors.ink.copy(alpha = 0.16f)),
        ) {
          if (animatedRiskFill > 0f) {
            Box(
              modifier =
                Modifier.fillMaxWidth(animatedRiskFill)
                  .height(18.dp)
                  .clip(RoundedCornerShape(999.dp))
                  .background(riskAccent),
            )
          }
        }

        // Caught Signal Chips
        if (state.caughtSignals.isNotEmpty()) {
          FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            state.caughtSignals.keys.forEach { cat ->
              Box(
                modifier =
                  Modifier.clip(RoundedCornerShape(999.dp))
                    .background(colors.chipBg)
                    .padding(horizontal = 14.dp, vertical = 6.dp),
              ) {
                Text(
                  text = "${strings.categories.getValue(cat)} (+${cat.points})",
                  fontSize = 20.sp,
                  fontWeight = FontWeight.Bold,
                  color = colors.chipFg,
                )
              }
            }
          }
        }
      }
    }

    // Caller Stress Level & Speaking Pace Indicator
    StressLevelCard(state = state, strings = strings)

    // Mic Status / Error Notice
    state.callMicNotice?.let { notice ->
      NoticeBanner(
        text = notice,
        bgColor = if (state.callMicIsError) colors.redBg else colors.amberBg,
        borderColor = if (state.callMicIsError) colors.red else colors.amber,
        textColor = if (state.callMicIsError) colors.redInk else colors.amberInk,
      )
    }

    // Verdict Notice ("Is this call real?")
    state.verdictBanner?.let { verdict ->
      NoticeBanner(
        text = verdict,
        bgColor = colors.amberBg,
        borderColor = colors.amber,
        textColor = colors.amberInk,
      )
    }

    // Transcript Header + Privacy Mode Button
    val hasTranscriptContent = state.transcript.isNotEmpty() || state.interimSpeech.isNotBlank()
    val shouldBlurTranscript = state.isPrivacyMode && !state.isTranscriptRevealed && hasTranscriptContent

    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
      Text(
        text = strings.transcriptHeading,
        style = MaterialTheme.typography.titleLarge,
        color = colors.ink,
        modifier = Modifier.align(Alignment.CenterVertically),
      )

      Row(
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalAlignment = Alignment.CenterVertically,
      ) {
        if (state.isPrivacyMode && state.isTranscriptRevealed && hasTranscriptContent) {
          OutlinedButton(
            onClick = { onSetTranscriptRevealed(false) },
            border = BorderStroke(1.5.dp, colors.strongBorder),
            colors =
              ButtonDefaults.outlinedButtonColors(
                containerColor = colors.softSurface,
                contentColor = colors.ink,
              ),
            shape = RoundedCornerShape(12.dp),
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
            modifier = Modifier.heightIn(min = 48.dp).testTag("privacy_rehide_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.VisibilityOff,
              contentDescription = null,
              modifier = Modifier.size(20.dp),
            )
            Spacer(Modifier.width(6.dp))
            Text(
              text = strings.privacyHideAgain,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
            )
          }
        }

        Surface(
          onClick = onTogglePrivacyMode,
          shape = RoundedCornerShape(14.dp),
          color = if (state.isPrivacyMode) colors.selectedPillBg else colors.cardSurface,
          border =
            BorderStroke(
              1.5.dp,
              if (state.isPrivacyMode) colors.selectedPillBg else colors.strongBorder,
            ),
          modifier = Modifier.heightIn(min = 48.dp).testTag("privacy_mode_button"),
        ) {
          Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            Icon(
              imageVector =
                if (state.isPrivacyMode) Icons.Filled.VisibilityOff else Icons.Filled.Visibility,
              contentDescription = null,
              tint = if (state.isPrivacyMode) colors.selectedPillFg else colors.ink,
              modifier = Modifier.size(22.dp),
            )
            Text(
              text = if (state.isPrivacyMode) strings.privacyModeOn else strings.privacyModeOff,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = if (state.isPrivacyMode) colors.selectedPillFg else colors.ink,
            )
          }
        }
      }
    }

    // Transcript Chat-Bubble Box (with anti-shoulder-surfing Privacy Mode blur & tap-to-reveal)
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = colors.cardSurface,
      border =
        BorderStroke(
          2.dp,
          if (shouldBlurTranscript) colors.strongBorder else colors.border,
        ),
      tonalElevation = 1.dp,
      modifier = Modifier.fillMaxWidth().heightIn(min = 210.dp, max = 330.dp),
    ) {
      Box(modifier = Modifier.fillMaxWidth().heightIn(min = 210.dp, max = 330.dp)) {
        val transcriptModifier =
          Modifier.fillMaxWidth()
            .verticalScroll(transcriptScroll)
            .padding(16.dp)
            .then(
              if (shouldBlurTranscript) {
                Modifier.blur(16.dp).alpha(0.18f).clearAndSetSemantics {}
              } else {
                Modifier
              }
            )

        Column(
          modifier = transcriptModifier,
          verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
          if (!hasTranscriptContent) {
            Text(
              text = strings.transcriptWaiting,
              fontSize = 20.sp,
              color = colors.inkMuted,
              textAlign = TextAlign.Center,
              modifier = Modifier.fillMaxWidth().padding(vertical = 52.dp),
            )
          } else {
            state.transcript.forEach { bubble ->
              TranscriptBubbleItem(bubble = bubble)
            }
            if (state.interimSpeech.isNotBlank()) {
              Box(
                modifier =
                  Modifier.fillMaxWidth(0.95f)
                    .clip(RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp))
                    .background(colors.interimSurface)
                    .border(2.dp, colors.border, RoundedCornerShape(16.dp, 16.dp, 16.dp, 4.dp))
                    .padding(14.dp),
              ) {
                Text(
                  text = state.interimSpeech,
                  fontSize = 20.sp,
                  fontStyle = FontStyle.Italic,
                  color = colors.inkMuted,
                )
              }
            }
          }
        }

        if (shouldBlurTranscript) {
          Box(
            modifier =
              Modifier.matchParentSize()
                .background(colors.cardSurface.copy(alpha = 0.72f))
                .clickable(role = Role.Button) { onSetTranscriptRevealed(true) }
                .semantics { contentDescription = strings.privacyTapToReveal }
                .padding(20.dp)
                .testTag("transcript_privacy_overlay"),
            contentAlignment = Alignment.Center,
          ) {
            Surface(
              shape = RoundedCornerShape(18.dp),
              color = colors.cardSurface,
              border = BorderStroke(2.dp, colors.strongBorder),
              shadowElevation = 4.dp,
            ) {
              Column(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp),
              ) {
                Icon(
                  imageVector = Icons.Filled.VisibilityOff,
                  contentDescription = null,
                  tint = colors.ink,
                  modifier = Modifier.size(34.dp),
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
      }
    }

    // Manual Input Fallback / Helper
    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
      border = BorderStroke(2.dp, colors.border),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(
        modifier = Modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        Text(
          text = strings.manualInputLabel,
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
          color = colors.ink,
        )
        OutlinedTextField(
          value = manualInput,
          onValueChange = { manualInput = it },
          placeholder = { Text(strings.manualInputPlaceholder, fontSize = 20.sp, color = colors.inkMuted) },
          singleLine = true,
          textStyle = TextStyle(fontSize = 20.sp, color = colors.ink),
          colors =
            OutlinedTextFieldDefaults.colors(
              focusedContainerColor = colors.softSurface,
              unfocusedContainerColor = colors.softSurface,
              focusedBorderColor = colors.ink,
              unfocusedBorderColor = colors.strongBorder,
              cursorColor = colors.ink,
            ),
          shape = RoundedCornerShape(16.dp),
          keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
          keyboardActions =
            KeyboardActions(
              onSend = {
                if (manualInput.isNotBlank()) {
                  onSubmitManualLine(manualInput)
                  manualInput = ""
                }
              }
            ),
          modifier = Modifier.fillMaxWidth().testTag("manual_caller_input"),
        )
        OutlinedButton(
          onClick = {
            if (manualInput.isNotBlank()) {
              onSubmitManualLine(manualInput)
              manualInput = ""
            }
          },
          border = BorderStroke(2.dp, colors.strongBorder),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = colors.cardSurface,
              contentColor = colors.ink,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("manual_submit_button"),
        ) {
          Text(text = strings.manualSubmitBtn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
      }
    }

    // Pause/Resume + End Call Controls
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
      OutlinedButton(
        onClick = onTogglePause,
        border = BorderStroke(2.dp, colors.strongBorder),
        colors = ButtonDefaults.outlinedButtonColors(containerColor = colors.cardSurface, contentColor = colors.ink),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.weight(1f).heightIn(min = 64.dp).testTag("pause_resume_button"),
      ) {
        Icon(
          imageVector = if (state.isPaused) Icons.Filled.PlayArrow else Icons.Filled.Pause,
          contentDescription = null,
          modifier = Modifier.size(24.dp),
        )
        Spacer(Modifier.width(6.dp))
        Text(
          text = if (state.isPaused) strings.resumeBtn else strings.pauseBtn,
          fontSize = 20.sp,
          fontWeight = FontWeight.Bold,
        )
      }

      Button(
        onClick = onEndCall,
        colors = ButtonDefaults.buttonColors(containerColor = colors.red, contentColor = Color.White),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.weight(1f).heightIn(min = 64.dp).testTag("end_call_button"),
      ) {
        Icon(Icons.Filled.CallEnd, contentDescription = null, modifier = Modifier.size(24.dp))
        Spacer(Modifier.width(8.dp))
        Text(text = strings.endCallBtn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
      }
    }

    // "Is this call real?" Button
    Button(
      onClick = onIsCallRealClick,
      colors = ButtonDefaults.buttonColors(containerColor = colors.amber, contentColor = CarefulAmberInk),
      shape = RoundedCornerShape(18.dp),
      modifier = Modifier.fillMaxWidth().heightIn(min = 68.dp).testTag("is_call_real_button"),
    ) {
      Icon(Icons.Filled.Mic, contentDescription = null, modifier = Modifier.size(26.dp))
      Spacer(Modifier.width(10.dp))
      Text(text = strings.isCallRealBtn, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
    }

    // Emergency SOS Status Banner (when triggered or no telephony/SMS app)
    state.sosStatusBanner?.let { banner ->
      Surface(
        shape = RoundedCornerShape(16.dp),
        color = colors.redBg,
        border = BorderStroke(2.dp, colors.red),
        modifier = Modifier.fillMaxWidth().testTag("sos_status_banner"),
      ) {
        Row(
          modifier = Modifier.fillMaxWidth().padding(14.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.NotificationsActive,
            contentDescription = null,
            tint = colors.redInk,
            modifier = Modifier.size(26.dp),
          )
          Text(
            text = banner,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = colors.redInk,
            modifier = Modifier.weight(1f),
          )
          IconButton(
            onClick = onDismissSosBanner,
            modifier = Modifier.minimumInteractiveComponentSize().testTag("dismiss_sos_banner_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Close,
              contentDescription = strings.sosCancelBtn,
              tint = colors.redInk,
              modifier = Modifier.size(24.dp),
            )
          }
        }
      }
    }

    // Emergency SOS Action Section
    val contact = state.emergencyContact
    val primarySub =
      if (contact.action == SosAction.SMS) {
        String.format(java.util.Locale.US, strings.emergencySosSmsSub, contact.name)
      } else {
        String.format(java.util.Locale.US, strings.emergencySosCallSub, contact.name)
      }
    val altAction = if (contact.action == SosAction.SMS) SosAction.CALL else SosAction.SMS
    val altLabel = if (altAction == SosAction.CALL) strings.sosActionCall else strings.sosActionSms
    val altIcon =
      if (altAction == SosAction.CALL) Icons.Filled.Call else Icons.AutoMirrored.Filled.Message

    Surface(
      shape = RoundedCornerShape(20.dp),
      color = colors.redBg,
      border = BorderStroke(2.dp, colors.red),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Button(
          onClick = onEmergencySos,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = Color(0xFFB91C1C),
              contentColor = Color.White,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 72.dp).testTag("emergency_sos_button"),
        ) {
          Icon(
            imageVector = Icons.Filled.NotificationsActive,
            contentDescription = null,
            modifier = Modifier.size(28.dp),
          )
          Spacer(Modifier.width(12.dp))
          Column(modifier = Modifier.weight(1f)) {
            Text(
              text = strings.emergencySosBtn,
              fontSize = 22.sp,
              fontWeight = FontWeight.Black,
              color = Color.White,
            )
            Text(
              text = primarySub,
              fontSize = 20.sp,
              fontWeight = FontWeight.SemiBold,
              color = Color.White.copy(alpha = 0.94f),
            )
          }
        }

        OutlinedButton(
          onClick = { onTriggerAlternateSos(altAction) },
          border = BorderStroke(1.5.dp, colors.red),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = colors.cardSurface,
              contentColor = colors.redInk,
            ),
          shape = RoundedCornerShape(14.dp),
          modifier =
            Modifier.fillMaxWidth().heightIn(min = 52.dp).testTag("emergency_sos_alt_button"),
        ) {
          Icon(imageVector = altIcon, contentDescription = null, modifier = Modifier.size(22.dp))
          Spacer(Modifier.width(8.dp))
          Text(
            text = "$altLabel (${contact.name})",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
          )
        }
      }
    }
  }
}

private data class RiskVisuals(
  val bg: Color,
  val border: Color,
  val accent: Color,
  val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

@Composable
private fun TranscriptBubbleItem(bubble: TranscriptBubble) {
  val colors = SavdhanTheme.colors
  val intervals = ScamDetector.mergeIntervals(bubble.matches)
  val annotated = buildAnnotatedString {
    if (intervals.isEmpty()) {
      append(bubble.text)
    } else {
      var cursor = 0
      for (span in intervals) {
        if (span.first > cursor) {
          append(bubble.text.substring(cursor, span.first))
        }
        withStyle(
          SpanStyle(
            background = colors.highlightBg,
            color = colors.highlightInk,
            fontWeight = FontWeight.ExtraBold,
          )
        ) {
          append(bubble.text.substring(span.first, span.last + 1))
        }
        cursor = span.last + 1
      }
      if (cursor < bubble.text.length) {
        append(bubble.text.substring(cursor))
      }
    }
  }

  val hasTriggers = intervals.isNotEmpty()
  Box(
    modifier =
      Modifier.fillMaxWidth(0.96f)
        .clip(RoundedCornerShape(18.dp, 18.dp, 18.dp, 4.dp))
        .background(if (hasTriggers) colors.amberBg.copy(alpha = 0.65f) else colors.softSurface)
        .border(
          2.dp,
          if (hasTriggers) colors.amber else colors.border,
          RoundedCornerShape(18.dp, 18.dp, 18.dp, 4.dp),
        )
        .padding(14.dp),
  ) {
    Text(text = annotated, fontSize = 20.sp, color = colors.ink, lineHeight = 29.sp)
  }
}

@Composable
fun SummaryScreen(
  state: SavdhanUiState,
  strings: AppStrings,
  onBackHome: () -> Unit,
  onReadAloud: () -> Unit,
) {
  BackHandler { onBackHome() }
  val colors = SavdhanTheme.colors

  Column(
    modifier = Modifier.fillMaxSize().verticalScroll(rememberScrollState()),
    verticalArrangement = Arrangement.spacedBy(18.dp),
  ) {
    BackToHomeButton(label = strings.backToHome, onClick = onBackHome)

    Text(
      text = strings.summaryTitle,
      style = MaterialTheme.typography.headlineMedium,
      color = colors.ink,
    )

    val (riskBg, riskBorder, riskAccent, riskIcon) =
      when (state.riskLevel) {
        RiskLevel.SAFE -> RiskVisuals(colors.greenBg, colors.green, colors.green, Icons.Filled.VerifiedUser)
        RiskLevel.CAREFUL -> RiskVisuals(colors.amberBg, colors.amber, colors.amber, Icons.Filled.WarningAmber)
        RiskLevel.DANGER -> RiskVisuals(colors.redBg, colors.red, colors.red, Icons.Filled.Report)
      }
    Surface(
      shape = RoundedCornerShape(20.dp),
      color = riskBg,
      border = BorderStroke(3.dp, riskBorder),
      shadowElevation = 3.dp,
      modifier = Modifier.fillMaxWidth(),
    ) {
      Row(
        modifier = Modifier.padding(20.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
      ) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(12.dp),
          modifier = Modifier.weight(1f).padding(end = 8.dp),
        ) {
          Icon(
            imageVector = riskIcon,
            contentDescription = null,
            tint = riskAccent,
            modifier = Modifier.size(34.dp),
          )
          Text(
            text = strings.levels.getValue(state.riskLevel),
            style = MaterialTheme.typography.headlineMedium,
            color = colors.ink,
          )
        }
        Surface(
          shape = RoundedCornerShape(999.dp),
          color = colors.cardSurface,
          border = BorderStroke(2.dp, colors.strongBorder),
        ) {
          Text(
            text = "${state.score} / 100",
            fontSize = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color = colors.ink,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 6.dp),
          )
        }
      }
    }

    Button(
      onClick = onReadAloud,
      colors = ButtonDefaults.buttonColors(containerColor = colors.brandBlue, contentColor = Color.White),
      shape = RoundedCornerShape(18.dp),
      modifier = Modifier.fillMaxWidth().heightIn(min = 68.dp).testTag("read_aloud_button"),
    ) {
      Icon(Icons.AutoMirrored.Filled.VolumeUp, contentDescription = null, modifier = Modifier.size(26.dp))
      Spacer(Modifier.width(10.dp))
      Text(text = strings.readAloudBtn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
    }

    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
      border = BorderStroke(2.dp, colors.border),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = strings.signalsHeading, style = MaterialTheme.typography.titleLarge, color = colors.ink)
        if (state.caughtSignals.isEmpty()) {
          Text(text = strings.noSignalsText, fontSize = 20.sp, color = colors.ink)
        } else {
          state.caughtSignals.values.forEach { signal ->
            Column(
              modifier =
                Modifier.fillMaxWidth()
                  .clip(RoundedCornerShape(14.dp))
                  .background(colors.softSurface)
                  .border(2.dp, colors.border, RoundedCornerShape(14.dp))
                  .padding(14.dp),
              verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
              Text(
                text = "${strings.categories.getValue(signal.category)} (+${signal.category.points})",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = colors.ink,
              )
              Text(
                text = strings.phrasesLabel + signal.phrases.joinToString(", "),
                fontSize = 20.sp,
                color = colors.ink,
              )
            }
          }
        }
      }
    }

    Card(
      shape = RoundedCornerShape(20.dp),
      colors = CardDefaults.cardColors(containerColor = colors.cardSurface),
      border = BorderStroke(2.dp, colors.border),
      elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
      modifier = Modifier.fillMaxWidth(),
    ) {
      Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = strings.tipsHeading, style = MaterialTheme.typography.titleLarge, color = colors.ink)
        strings.tips.forEachIndexed { idx, tip ->
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(colors.softSurface)
                .border(1.5.dp, colors.border, RoundedCornerShape(14.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
          ) {
            Box(
              modifier =
                Modifier.size(34.dp)
                  .clip(CircleShape)
                  .background(colors.brandBlue),
              contentAlignment = Alignment.Center,
            ) {
              Text(
                text = "${idx + 1}",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.White,
              )
            }
            Text(
              text = tip,
              fontSize = 20.sp,
              fontWeight = FontWeight.SemiBold,
              color = colors.ink,
              modifier = Modifier.weight(1f),
            )
          }
        }
      }
    }
  }
}

@Composable
fun WarningOverlay(
  level: RiskLevel?,
  strings: AppStrings,
  onHangUp: () -> Unit,
  onCallCyberCrimeHelpline: () -> Unit = {},
  onKnowCaller: () -> Unit,
) {
  val colors = SavdhanTheme.colors
  AnimatedVisibility(visible = level != null, enter = fadeIn(), exit = fadeOut()) {
    val isDanger = level == RiskLevel.DANGER
    val bgColor = if (isDanger) colors.red else colors.amber
    val fgColor = if (isDanger) Color.White else CarefulAmberInk

    Box(
      modifier =
        Modifier.fillMaxSize()
          .background(bgColor)
          .statusBarsPadding()
          .navigationBarsPadding()
          .padding(24.dp),
      contentAlignment = Alignment.Center,
    ) {
      Column(
        modifier =
          Modifier.widthIn(max = 460.dp)
            .fillMaxWidth()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp),
      ) {
        Icon(
          imageVector = if (isDanger) Icons.Filled.Report else Icons.Filled.WarningAmber,
          contentDescription = null,
          tint = fgColor,
          modifier = Modifier.size(68.dp),
        )
        Text(
          text = if (isDanger) strings.dangerTitle else strings.carefulTitle,
          fontSize = 36.sp,
          fontWeight = FontWeight.Black,
          color = fgColor,
          textAlign = TextAlign.Center,
          lineHeight = 42.sp,
        )
        Text(
          text = if (isDanger) strings.dangerBody else strings.carefulBody,
          fontSize = 24.sp,
          fontWeight = FontWeight.Bold,
          color = fgColor,
          textAlign = TextAlign.Center,
          lineHeight = 32.sp,
        )
        Button(
          onClick = onHangUp,
          colors =
            ButtonDefaults.buttonColors(
              containerColor = if (isDanger) Color.White else NavyInk,
              contentColor = if (isDanger) Color(0xFFB91C1C) else Color.White,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("overlay_hangup_button"),
        ) {
          Text(text = strings.hangUpBtn, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold)
        }
        if (isDanger) {
          Button(
            onClick = onCallCyberCrimeHelpline,
            colors =
              ButtonDefaults.buttonColors(
                containerColor = NavyInk,
                contentColor = Color.White,
              ),
            border = BorderStroke(1.5.dp, Color.White),
            shape = RoundedCornerShape(16.dp),
            modifier =
              Modifier.fillMaxWidth()
                .heightIn(min = 64.dp)
                .testTag("overlay_call_helpline_1930_button"),
          ) {
            Icon(
              imageVector = Icons.Filled.Call,
              contentDescription = null,
              modifier = Modifier.size(22.dp),
            )
            Spacer(Modifier.width(10.dp))
            Text(
              text = strings.callHelpline1930Btn,
              fontSize = 20.sp,
              fontWeight = FontWeight.ExtraBold,
              textAlign = TextAlign.Center,
            )
          }
        }
        OutlinedButton(
          onClick = onKnowCaller,
          border = BorderStroke(2.dp, if (isDanger) Color.White else NavyInk),
          colors =
            ButtonDefaults.outlinedButtonColors(
              containerColor = if (isDanger) Color.Transparent else Color.White,
              contentColor = if (isDanger) Color.White else NavyInk,
            ),
          shape = RoundedCornerShape(16.dp),
          modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("overlay_know_caller_button"),
        ) {
          Text(text = strings.knowCallerBtn, fontSize = 20.sp, fontWeight = FontWeight.Bold)
        }
      }
    }
  }
}

@Composable
fun FamilyAlertSlideCard(
  visible: Boolean,
  strings: AppStrings,
  onDismiss: () -> Unit,
) {
  val colors = SavdhanTheme.colors
  Box(
    modifier = Modifier.fillMaxSize().navigationBarsPadding().padding(16.dp),
    contentAlignment = Alignment.BottomCenter,
  ) {
    AnimatedVisibility(
      visible = visible,
      enter = slideInVertically(initialOffsetY = { it }) + fadeIn(),
      exit = slideOutVertically(targetOffsetY = { it }) + fadeOut(),
    ) {
      Surface(
        shape = RoundedCornerShape(22.dp),
        color = NavyInk,
        border = BorderStroke(3.dp, Color.White),
        shadowElevation = 12.dp,
        modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
      ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
          Box(
            modifier =
              Modifier.clip(RoundedCornerShape(999.dp))
                .background(colors.green)
                .padding(horizontal = 12.dp, vertical = 4.dp),
          ) {
            Text(
              text = strings.familyAlertBadge,
              fontSize = 20.sp,
              fontWeight = FontWeight.Bold,
              color = Color.White,
            )
          }
          Text(text = strings.familyAlertText, fontSize = 20.sp, color = Color.White)
          Button(
            onClick = onDismiss,
            colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = NavyInk),
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth().heightIn(min = 64.dp).testTag("dismiss_family_alert_button"),
          ) {
            Text(text = strings.familyAlertDismiss, fontSize = 20.sp, fontWeight = FontWeight.Bold)
          }
        }
      }
    }
  }
}
