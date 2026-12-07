package com.usic.app.domain.repository

import com.usic.app.data.model.Track
import kotlinx.coroutines.flow.Flow

interface MusicRepository {
    fun observeTracks(): Flow<List<Track>>
    fun observeLiked(): Flow<List<Track>>
    fun observeRecentlyPlayed(): Flow<List<Track>>
    fun search(query: String): Flow<List<Track>>
    suspend fun scanDevice()
    suspend fun toggleLike(trackId: String, liked: Boolean)
    suspend fun updateLastPlayed(trackId: String)
}
