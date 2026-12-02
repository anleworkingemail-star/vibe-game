package com.example.ui.shell

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.EmojiEvents
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MilitaryTech
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.rounded.EmojiEvents
import androidx.compose.material.icons.rounded.Explore
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.MilitaryTech
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.core.designsystem.ModulePreviewDialog
import com.example.ui.navigation.PuzzleWorldRoute
import com.example.ui.screens.AchievementsScreen
import com.example.ui.screens.ChallengesScreen
import com.example.ui.screens.ExploreScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.SettingsScreen

private data class ShellDestination(
  val route: PuzzleWorldRoute,
  val labelRes: Int,
  val selectedIcon: ImageVector,
  val unselectedIcon: ImageVector,
  val testTag: String,
)

private val PrimaryDestinations =
  listOf(
    ShellDestination(
      route = PuzzleWorldRoute.Home,
      labelRes = R.string.nav_home,
      selectedIcon = Icons.Rounded.Home,
      unselectedIcon = Icons.Outlined.Home,
      testTag = "nav_home",
    ),
    ShellDestination(
      route = PuzzleWorldRoute.Explore,
      labelRes = R.string.nav_explore,
      selectedIcon = Icons.Rounded.Explore,
      unselectedIcon = Icons.Outlined.Explore,
      testTag = "nav_explore",
    ),
    ShellDestination(
      route = PuzzleWorldRoute.Challenges,
      labelRes = R.string.nav_challenges,
      selectedIcon = Icons.Rounded.EmojiEvents,
      unselectedIcon = Icons.Outlined.EmojiEvents,
      testTag = "nav_challenges",
    ),
    ShellDestination(
      route = PuzzleWorldRoute.Achievements,
      labelRes = R.string.nav_achievements,
      selectedIcon = Icons.Rounded.MilitaryTech,
      unselectedIcon = Icons.Outlined.MilitaryTech,
      testTag = "nav_achievements",
    ),
    ShellDestination(
      route = PuzzleWorldRoute.Profile,
      labelRes = R.string.nav_profile,
      selectedIcon = Icons.Rounded.Person,
      unselectedIcon = Icons.Outlined.Person,
      testTag = "nav_profile",
    ),
    ShellDestination(
      route = PuzzleWorldRoute.Settings,
      labelRes = R.string.nav_settings,
      selectedIcon = Icons.Rounded.Settings,
      unselectedIcon = Icons.Outlined.Settings,
      testTag = "nav_settings",
    ),
  )

@Composable
fun PuzzleWorldApp(
  uiState: ShellUiState,
  viewModel: PuzzleWorldShellViewModel,
  navController: NavHostController = rememberNavController(),
) {
  val backStackEntry by navController.currentBackStackEntryAsState()
  val currentDestination = backStackEntry?.destination

  fun navigateTopLevel(route: PuzzleWorldRoute) {
    navController.navigate(route) {
      popUpTo(navController.graph.findStartDestination().id) { saveState = true }
      launchSingleTop = true
      restoreState = true
    }
  }

  BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
    val useNavigationRail = maxWidth >= 600.dp

    Scaffold(
      modifier = Modifier.fillMaxSize(),
      containerColor = MaterialTheme.colorScheme.background,
      contentWindowInsets = WindowInsets.safeDrawing,
      bottomBar = {
        if (!useNavigationRail) {
          NavigationBar(
            containerColor = MaterialTheme.colorScheme.surface,
            tonalElevation = 0.dp,
          ) {
            PrimaryDestinations.forEach { dest ->
              val selected = currentDestination?.hasRoute(dest.route::class) == true
              val labelText = stringResource(dest.labelRes)
              NavigationBarItem(
                selected = selected,
                onClick = { navigateTopLevel(dest.route) },
                modifier = Modifier.testTag(dest.testTag),
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = labelText,
                  )
                },
                label = {
                  Text(
                    text = labelText,
                    fontSize = 10.sp,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
              )
            }
          }
        }
      },
    ) { innerPadding ->
      Row(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
        if (useNavigationRail) {
          NavigationRail(
            modifier = Modifier.fillMaxHeight().windowInsetsPadding(WindowInsets(0)),
            containerColor = MaterialTheme.colorScheme.surface,
          ) {
            PrimaryDestinations.forEach { dest ->
              val selected = currentDestination?.hasRoute(dest.route::class) == true
              val labelText = stringResource(dest.labelRes)
              NavigationRailItem(
                selected = selected,
                onClick = { navigateTopLevel(dest.route) },
                modifier = Modifier.testTag(dest.testTag),
                icon = {
                  Icon(
                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                    contentDescription = labelText,
                  )
                },
                label = {
                  Text(
                    text = labelText,
                    maxLines = 1,
                    softWrap = false,
                    overflow = TextOverflow.Ellipsis,
                  )
                },
              )
            }
          }
        }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
          when (uiState) {
            is ShellUiState.Loading -> {
              Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(modifier = Modifier.testTag("shell_loading"))
              }
            }
            is ShellUiState.Ready -> {
              Box(modifier = Modifier.widthIn(max = 840.dp).fillMaxSize()) {
                NavHost(
                  navController = navController,
                  startDestination = PuzzleWorldRoute.Home,
                ) {
                  composable<PuzzleWorldRoute.Home> {
                    HomeScreen(
                      state = uiState,
                      onInspectGame = viewModel::inspectGame,
                      onOpenExplore = { navigateTopLevel(PuzzleWorldRoute.Explore) },
                      onOpenChallenges = { navigateTopLevel(PuzzleWorldRoute.Challenges) },
                    )
                  }
                  composable<PuzzleWorldRoute.Explore> {
                    ExploreScreen(
                      state = uiState,
                      onSearchQueryChanged = viewModel::onSearchQueryChanged,
                      onCategorySelected = viewModel::onCategorySelected,
                      onToggleMvpOnly = viewModel::onToggleMvpOnly,
                      onInspectGame = viewModel::inspectGame,
                    )
                  }
                  composable<PuzzleWorldRoute.Challenges> {
                    ChallengesScreen(
                      state = uiState,
                      onInspectGameById = viewModel::inspectGameById,
                    )
                  }
                  composable<PuzzleWorldRoute.Achievements> {
                    AchievementsScreen(state = uiState)
                  }
                  composable<PuzzleWorldRoute.Profile> { ProfileScreen(state = uiState) }
                  composable<PuzzleWorldRoute.Settings> {
                    SettingsScreen(
                      state = uiState,
                      onSoundChanged = viewModel::setSoundEnabled,
                      onMusicChanged = viewModel::setMusicEnabled,
                      onHapticsChanged = viewModel::setHapticsEnabled,
                      onThemeModeChanged = viewModel::setThemeMode,
                      onReducedMotionChanged = viewModel::setReducedMotion,
                      onHighContrastChanged = viewModel::setHighContrast,
                      onLanguageChanged = viewModel::setLanguage,
                    )
                  }
                }
              }

              val inspected = uiState.inspectedGame
              if (inspected != null) {
                ModulePreviewDialog(
                  game = inspected,
                  levels = uiState.inspectedLevels,
                  onDismiss = viewModel::dismissInspectedGame,
                )
              }
            }
          }
        }
      }
    }
  }
}
