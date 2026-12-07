package com.usic.app.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.usic.app.data.model.Track
import com.usic.app.domain.usecase.GetTracksUseCase
import com.usic.app.player.PlayerController
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    getTracks: GetTracksUseCase,
    private val repository: com.usic.app.domain.repository.MusicRepository,
    private val playerController: PlayerController
) : ViewModel() {

    val tracks: StateFlow<List<Track>> = getTracks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun scanDevice() = viewModelScope.launch { repository.scanDevice() }

    fun play(track: Track) = viewModelScope.launch {
        repository.updateLastPlayed(track.id)
        playerController.play(track)
    }
}
