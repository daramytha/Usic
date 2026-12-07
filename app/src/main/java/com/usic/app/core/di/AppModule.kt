package com.usic.app.core.di

import android.content.Context
import androidx.room.Room
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import com.usic.app.data.local.TrackDao
import com.usic.app.data.local.UsicDatabase
import com.usic.app.data.remote.MusicApi
import com.usic.app.data.repository.MusicRepositoryImpl
import com.usic.app.domain.repository.MusicRepository
import com.usic.app.player.PlayerController
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import java.util.concurrent.TimeUnit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): UsicDatabase =
        Room.databaseBuilder(ctx, UsicDatabase::class.java, "usic.db").build()

    @Provides
    fun provideDao(db: UsicDatabase): TrackDao = db.trackDao()

    @Provides @Singleton
    fun provideOkHttp(): OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        })
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    @Provides @Singleton
    fun provideMusicApi(client: OkHttpClient): MusicApi {
        val json = Json { ignoreUnknownKeys = true }
        return Retrofit.Builder()
            .baseUrl("https://api.jamendo.com/v3.0/")
            .client(client)
            .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
            .build()
            .create(MusicApi::class.java)
    }

    @Provides @Singleton
    fun provideRepository(dao: TrackDao, api: MusicApi): MusicRepository =
        MusicRepositoryImpl(dao, api)

    @Provides @Singleton
    fun providePlayerController(@ApplicationContext ctx: Context) =
        PlayerController(ctx)
}
