package com.usic.app.feature.player

import androidx.lifecycle.ViewModel
import com.usic.app.player.PlayerController
import com.usic.app.player.PlayerState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val playerController: PlayerController
) : ViewModel() {

    val state: StateFlow<PlayerState> = playerController.state

    fun togglePlayPause() = playerController.togglePlayPause()
    fun next() = playerController.next()
    fun previous() = playerController.previous()
    fun seekTo(ms: Long) = playerController.seekTo(ms)
    fun seekBy(deltaMs: Long) = playerController.seekBy(deltaMs)
}
