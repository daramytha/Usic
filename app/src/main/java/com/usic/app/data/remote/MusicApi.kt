package com.usic.app.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Placeholder API. Ganti dengan Jamendo/Spotify/Deezer.
 * Contoh Jamendo: https://api.jamendo.com/v3.0/tracks/?client_id=YOUR_ID&format=json
 */
interface MusicApi {
    @GET("tracks")
    suspend fun getTracks(
        @Query("client_id") clientId: String,
        @Query("format") format: String = "json",
        @Query("limit") limit: Int = 20
    ): TracksResponse
}

data class TracksResponse(val results: List<TrackDto> = emptyList())
data class TrackDto(
    val id: String,
    val name: String,
    val artist_name: String,
    val image: String,
    val audio: String,
    val duration: Int
)
