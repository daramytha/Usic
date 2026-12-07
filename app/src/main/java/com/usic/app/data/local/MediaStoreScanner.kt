package com.usic.app.data.local

import android.content.ContentUris
import android.content.Context
import android.provider.MediaStore
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

/**
 * Membaca semua file audio dari MediaStore (folder Music, Downloads, WhatsApp Audio, dll).
 * Tidak butuh internet, hanya butuh izin READ_MEDIA_AUDIO.
 */
class MediaStoreScanner @Inject constructor(
    @ApplicationContext private val context: Context
) {
    suspend fun scan(): List<TrackEntity> = withContext(Dispatchers.IO) {
        val list = mutableListOf<TrackEntity>()
        val collection = MediaStore.Audio.Media.EXTERNAL_CONTENT_URI
        val projection = arrayOf(
            MediaStore.Audio.Media._ID,
            MediaStore.Audio.Media.TITLE,
            MediaStore.Audio.Media.ARTIST,
            MediaStore.Audio.Media.ALBUM,
            MediaStore.Audio.Media.ALBUM_ID,
            MediaStore.Audio.Media.DURATION,
            MediaStore.Audio.Media.DATA
        )
        val selection = "${MediaStore.Audio.Media.IS_MUSIC} != 0"
        val sortOrder = "${MediaStore.Audio.Media.TITLE} ASC"

        context.contentResolver.query(collection, projection, selection, null, sortOrder)?.use { cursor ->
            val idCol     = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media._ID)
            val titleCol  = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.TITLE)
            val artistCol = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ARTIST)
            val albumCol  = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM)
            val albumIdCol= cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.ALBUM_ID)
            val durCol    = cursor.getColumnIndexOrThrow(MediaStore.Audio.Media.DURATION)

            while (cursor.moveToNext()) {
                val id       = cursor.getLong(idCol)
                val title    = cursor.getString(titleCol) ?: "Unknown"
                val artist   = cursor.getString(artistCol) ?: "Unknown Artist"
                val album    = cursor.getString(albumCol) ?: "Unknown Album"
                val albumId  = cursor.getLong(albumIdCol)
                val duration = cursor.getLong(durCol)

                // content:// untuk audio
                val audioUri = ContentUris.withAppendedId(collection, id).toString()
                // content:// untuk album art (bisa kosong kalau tidak ada)
                val albumArtUri = "content://media/external/audio/albumart/$albumId"

                list.add(
                    TrackEntity(
                        id = id.toString(),
                        title = title,
                        artist = artist,
                        album = album,
                        albumArtUrl = albumArtUri,
                        audioUri = audioUri,
                        durationMs = duration
                    )
                )
            }
        }
        list
    }
}
