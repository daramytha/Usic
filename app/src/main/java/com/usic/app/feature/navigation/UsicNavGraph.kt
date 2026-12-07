package com.usic.app.feature.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.usic.app.feature.home.HomeScreen
import com.usic.app.feature.player.LyricsScreen
import com.usic.app.feature.player.NowPlayingScreen
import com.usic.app.feature.search.SearchScreen

object Routes {
    const val HOME = "home"
    const val PLAYER = "player"
    const val LYRICS = "lyrics"
    const val SEARCH = "search"
}

@Composable
fun UsicNavGraph(navController: NavHostController) {
    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            HomeScreen(
                onOpenPlayer = { navController.navigate(Routes.PLAYER) },
                onOpenSearch = { navController.navigate(Routes.SEARCH) }
            )
        }
        composable(Routes.PLAYER) {
            NowPlayingScreen(
                onBack = { navController.popBackStack() },
                onOpenLyrics = { navController.navigate(Routes.LYRICS) }
            )
        }
        composable(Routes.LYRICS) {
            LyricsScreen(onBack = { navController.popBackStack() })
        }
        composable(Routes.SEARCH) {
            SearchScreen(onBack = { navController.popBackStack() })
        }
    }
}
