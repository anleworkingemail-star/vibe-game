package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.domain.model.ThemeMode
import com.example.ui.shell.PuzzleWorldApp
import com.example.ui.shell.PuzzleWorldShellViewModel
import com.example.ui.shell.ShellUiState
import com.example.ui.theme.PuzzleWorldTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    val appContainer = (application as PuzzleWorldApplication).container
    setContent {
      val shellViewModel: PuzzleWorldShellViewModel =
        viewModel(factory = PuzzleWorldShellViewModel.Factory(appContainer.repository))
      val uiState by shellViewModel.uiState.collectAsStateWithLifecycle()
      val settings = (uiState as? ShellUiState.Ready)?.settings

      PuzzleWorldTheme(
        themeMode = settings?.themeMode ?: ThemeMode.DARK,
        reducedMotion = settings?.reducedMotion ?: false,
        highContrast = settings?.highContrast ?: false,
      ) {
        PuzzleWorldApp(uiState = uiState, viewModel = shellViewModel)
      }
    }
  }
}
