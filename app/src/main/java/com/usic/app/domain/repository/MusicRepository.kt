package com.usic.app.domain.repository

import com.usic.app.data.model.Track
import kotlinx.coroutines.flow.Flow

interface MusicRepository {
    fun observeTracks(): Flow<List<Track>>
    fun observeLiked(): Flow<List<Track>>
    suspend fun refreshFromNetwork()
    suspend fun toggleLike(trackId: String, liked: Boolean)
    suspend fun updateLastPlayed(trackId: String)
}
