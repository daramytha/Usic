package com.usic.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.usic.app.core.theme.UsicDeepBlack
import com.usic.app.core.theme.UsicTheme
import com.usic.app.feature.navigation.UsicNavGraph
import com.usic.app.player.PlayerController
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    @Inject lateinit var playerController: PlayerController

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        playerController.connect()
        setContent {
            UsicTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = UsicDeepBlack) {
                    val navController = rememberNavController()
                    UsicNavGraph(navController)
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        playerController.release()
    }
}
