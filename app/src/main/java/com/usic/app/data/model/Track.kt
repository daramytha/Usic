package com.usic.app.data.model

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val albumArtUrl: String,
    val audioUrl: String,
    val durationMs: Long,
    val isLiked: Boolean = false
)
