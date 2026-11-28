package com.example

import android.Manifest
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.Translations
import com.example.model.AppScreen
import com.example.ui.EmergencySosDialog
import com.example.ui.FamilyAlertSlideCard
import com.example.ui.HomeScreen
import com.example.ui.LanguagePickerModal
import com.example.ui.LiveCallScreen
import com.example.ui.NoticeBanner
import com.example.ui.SavdhanViewModel
import com.example.ui.ScenariosScreen
import com.example.ui.SummaryScreen
import com.example.ui.TranscribeAudioScreen
import com.example.ui.VoiceCommandsModal
import com.example.ui.WarningOverlay
import com.example.ui.theme.SavdhanAwaazTheme
import com.example.ui.theme.SavdhanTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      SavdhanAwaazRoot(activity = this)
    }
  }
}

@Composable
fun SavdhanAwaazRoot(
  activity: ComponentActivity,
  viewModel: SavdhanViewModel = viewModel(),
) {
  val state by viewModel.uiState.collectAsStateWithLifecycle()

  SideEffect {
    val barStyle =
      if (state.isDarkTheme) {
        SystemBarStyle.dark(Color.Transparent.toArgb())
      } else {
        SystemBarStyle.light(Color.Transparent.toArgb(), Color.Transparent.toArgb())
      }
    activity.enableEdgeToEdge(statusBarStyle = barStyle, navigationBarStyle = barStyle)
  }

  SavdhanAwaazTheme(darkTheme = state.isDarkTheme) {
    SavdhanAwaazApp(viewModel = viewModel, state = state)
  }
}

@Composable
fun SavdhanAwaazApp(
  viewModel: SavdhanViewModel,
  state: com.example.ui.SavdhanUiState,
) {
  val strings = Translations.get(state.lang)
  val colors = SavdhanTheme.colors

  val permissionLauncher =
    rememberLauncherForActivityResult(ActivityResultContracts.RequestPermission()) { granted ->
      viewModel.onPermissionResult(granted)
    }

  val requestAudioPermission = {
    permissionLauncher.launch(Manifest.permission.RECORD_AUDIO)
  }

  Scaffold(
    modifier = Modifier.fillMaxSize(),
    containerColor = colors.background,
    contentWindowInsets = WindowInsets.safeDrawing,
  ) { innerPadding ->
    BoxWithConstraints(
      modifier =
        Modifier.fillMaxSize()
          .drawBehind {
            drawRect(
              brush =
                Brush.radialGradient(
                  colors =
                    listOf(
                      colors.brandBlue.copy(alpha = if (colors.isDark) 0.20f else 0.10f),
                      Color.Transparent,
                    ),
                  center = Offset(size.width * 0.5f, 0f),
                  radius = size.width * 0.95f,
                )
            )
          }
          .padding(innerPadding),
      contentAlignment = Alignment.TopCenter,
    ) {
      val contentMaxWidth = if (maxWidth >= 700.dp) 660.dp else 480.dp
      Column(
        modifier = Modifier.widthIn(max = contentMaxWidth).fillMaxSize().padding(16.dp),
      ) {
        if (state.isSelectedVoiceMissing) {
          NoticeBanner(
            text = strings.voiceFallbackNotice,
            bgColor = colors.amberBg,
            borderColor = colors.amber,
            textColor = colors.amberInk,
          )
          Spacer(Modifier.height(12.dp))
        }

        AnimatedContent(
          targetState = state.currentScreen,
          transitionSpec = {
            fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(160))
          },
          label = "screen_transition",
          modifier = Modifier.weight(1f),
        ) { screen ->
          when (screen) {
            AppScreen.HOME ->
              HomeScreen(
                state = state,
                strings = strings,
                onSelectLang = viewModel::setLanguage,
                onOpenLanguagePicker = viewModel::openLanguagePicker,
                onSelectDarkTheme = viewModel::setDarkTheme,
                onToggleGuard = viewModel::setGuardEnabled,
                onStartDemoClick = viewModel::openScenarioPicker,
                onLiveMicClick = { viewModel.startLiveMicMode(requestAudioPermission) },
                onTranscribeAudioClick = viewModel::openTranscribeAudioScreen,
                onVoiceCmdClick = { viewModel.onVoiceCommandClicked(requestAudioPermission) },
                onOpenVoiceGuide = viewModel::openVoiceCommandsModal,
                onEditSosClick = viewModel::openSosSettingsDialog,
                onSelectScenario = viewModel::startDemoScenario,
                onSelectHistoryFilter = viewModel::setHistoryFilter,
              )

            AppScreen.SCENARIOS ->
              ScenariosScreen(
                strings = strings,
                onBackHome = { viewModel.endCall(goToSummary = false) },
                onSelectScenario = viewModel::startDemoScenario,
              )

            AppScreen.LIVE_CALL ->
              LiveCallScreen(
                state = state,
                strings = strings,
                onBackHome = { viewModel.endCall(goToSummary = false) },
                onTurnGuardOn = { viewModel.setGuardEnabled(true) },
                onSubmitManualLine = viewModel::submitManualLine,
                onTogglePause = { viewModel.togglePauseResume(requestAudioPermission) },
                onEndCall = { viewModel.endCall(goToSummary = true) },
                onIsCallRealClick = viewModel::speakVerdict,
                onEmergencySos = { viewModel.triggerEmergencySos() },
                onTriggerAlternateSos = { action -> viewModel.triggerEmergencySos(action) },
                onDismissSosBanner = viewModel::dismissSosBanner,
                onTogglePrivacyMode = viewModel::togglePrivacyMode,
                onSetTranscriptRevealed = viewModel::setTranscriptRevealed,
              )

            AppScreen.SUMMARY ->
              SummaryScreen(
                state = state,
                strings = strings,
                onBackHome = { viewModel.endCall(goToSummary = false) },
                onReadAloud = viewModel::readSummaryAloud,
              )

            AppScreen.TRANSCRIBE_AUDIO ->
              TranscribeAudioScreen(
                transcriptionState = state.transcriptionState,
                strings = strings,
                isPrivacyMode = state.isPrivacyMode,
                isTranscriptRevealed = state.isTranscriptRevealed,
                onTogglePrivacyMode = viewModel::togglePrivacyMode,
                onSetTranscriptRevealed = viewModel::setTranscriptRevealed,
                onBackHome = viewModel::closeTranscribeAudioScreen,
                onStartRecording = { viewModel.startAudioTranscriptionRecording(requestAudioPermission) },
                onStopAndTranscribe = viewModel::stopAndTranscribeAudio,
                onClear = viewModel::clearAudioTranscription,
                onReadAloud = viewModel::readTranscriptionAloud,
              )
          }
        }
      }

      WarningOverlay(
        level = state.activeWarningOverlay,
        strings = strings,
        onHangUp = { viewModel.endCall(goToSummary = true) },
        onCallCyberCrimeHelpline = viewModel::callCyberCrimeHelpline,
        onKnowCaller = viewModel::muteFurtherWarnings,
      )

      FamilyAlertSlideCard(
        visible = state.showFamilyAlert,
        strings = strings,
        onDismiss = viewModel::dismissFamilyAlert,
      )

      VoiceCommandsModal(
        visible = state.showVoiceCommandsModal,
        strings = strings,
        onDismiss = viewModel::dismissVoiceCommandsModal,
        onSpeakCommand = { viewModel.onVoiceCommandClicked(requestAudioPermission) },
      )

      EmergencySosDialog(
        visible = state.showSosEditDialog,
        config = state.emergencyContact,
        strings = strings,
        onDismiss = viewModel::dismissSosSettingsDialog,
        onSave = viewModel::saveEmergencyContact,
      )

      LanguagePickerModal(
        visible = state.showLanguagePickerModal,
        selectedLang = state.lang,
        strings = strings,
        onSelectLang = viewModel::setLanguage,
        onDismiss = viewModel::dismissLanguagePicker,
      )
    }
  }
}
