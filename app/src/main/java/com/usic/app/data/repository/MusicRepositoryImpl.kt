package com.usic.app.data.repository

import com.usic.app.data.local.MediaStoreScanner
import com.usic.app.data.local.TrackDao
import com.usic.app.data.local.TrackEntity
import com.usic.app.data.model.Track
import com.usic.app.domain.repository.MusicRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class MusicRepositoryImpl @Inject constructor(
    private val dao: TrackDao,
    private val scanner: MediaStoreScanner
) : MusicRepository {

    override fun observeTracks(): Flow<List<Track>> =
        dao.getAllTracks().map { list -> list.map { it.toDomain() } }

    override fun observeLiked(): Flow<List<Track>> =
        dao.getLikedTracks().map { list -> list.map { it.toDomain() } }

    override fun observeRecentlyPlayed(): Flow<List<Track>> =
        dao.getRecentlyPlayed().map { list -> list.map { it.toDomain() } }

    override fun search(query: String): Flow<List<Track>> =
        dao.search("%$query%").map { list -> list.map { it.toDomain() } }

    override suspend fun scanDevice() {
        val tracks = scanner.scan()
        if (tracks.isNotEmpty()) dao.insertTracks(tracks)
    }

    override suspend fun toggleLike(trackId: String, liked: Boolean) =
        dao.setLiked(trackId, liked)

    override suspend fun updateLastPlayed(trackId: String) =
        dao.updateLastPlayed(trackId, System.currentTimeMillis())
}

private fun TrackEntity.toDomain() = Track(
    id = id,
    title = title,
    artist = artist,
    album = album,
    albumArtUrl = albumArtUrl,
    audioUri = audioUri,
    durationMs = durationMs,
    isLiked = isLiked
)
