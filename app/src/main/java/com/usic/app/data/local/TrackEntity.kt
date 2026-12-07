package com.usic.app.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tracks")
data class TrackEntity(
    @PrimaryKey val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val albumArtUrl: String,
    val audioUri: String,
    val durationMs: Long,
    val isLiked: Boolean = false,
    val lastPlayedAt: Long = 0
)
