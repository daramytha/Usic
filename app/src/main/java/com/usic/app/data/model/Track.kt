package com.usic.app.data.model

data class Track(
    val id: String,
    val title: String,
    val artist: String,
    val album: String,
    val albumArtUrl: String,   // bisa "content://media/external/audio/albumart/..." atau ""
    val audioUri: String,      // content:// dari MediaStore, atau file://
    val durationMs: Long,
    val isLiked: Boolean = false
)
