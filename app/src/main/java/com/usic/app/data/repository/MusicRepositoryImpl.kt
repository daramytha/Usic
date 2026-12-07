package com.usic.app.data.repository

import com.usic.app.data.local.TrackDao
import com.usic.app.data.local.TrackEntity
import com.usic.app.data.model.Track
import com.usic.app.data.remote.MusicApi
import com.usic.app.domain.repository.MusicRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MusicRepositoryImpl @Inject constructor(
    private val dao: TrackDao,
    private val api: MusicApi
) : MusicRepository {

    override fun observeTracks(): Flow<List<Track>> =
        dao.getAllTracks().map { list -> list.map { it.toDomain() } }

    override fun observeLiked(): Flow<List<Track>> =
        dao.getLikedTracks().map { list -> list.map { it.toDomain() } }

    override suspend fun refreshFromNetwork() {
        val response = api.getTracks(clientId = "YOUR_JAMENDO_CLIENT_ID")
        val entities = response.results.map {
            TrackEntity(
                id = it.id,
                title = it.name,
                artist = it.artist_name,
                albumArtUrl = it.image,
                audioUrl = it.audio,
                durationMs = it.duration * 1000L
            )
        }
        dao.insertTracks(entities)
    }

    override suspend fun toggleLike(trackId: String, liked: Boolean) {
        dao.setLiked(trackId, liked)
    }

    override suspend fun updateLastPlayed(trackId: String) {
        dao.updateLastPlayed(trackId, System.currentTimeMillis())
    }
}

private fun TrackEntity.toDomain() = Track(
    id = id,
    title = title,
    artist = artist,
    albumArtUrl = albumArtUrl,
    audioUrl = audioUrl,
    durationMs = durationMs,
    isLiked = isLiked
)
