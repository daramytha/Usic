package com.usic.app.core.di

import android.content.Context
import androidx.room.Room
import com.usic.app.data.local.MediaStoreScanner
import com.usic.app.data.local.TrackDao
import com.usic.app.data.local.UsicDatabase
import com.usic.app.data.repository.MusicRepositoryImpl
import com.usic.app.domain.repository.MusicRepository
import com.usic.app.player.PlayerController
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): UsicDatabase =
        Room.databaseBuilder(ctx, UsicDatabase::class.java, "usic.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides
    fun provideDao(db: UsicDatabase): TrackDao = db.trackDao()

    @Provides @Singleton
    fun provideScanner(@ApplicationContext ctx: Context) = MediaStoreScanner(ctx)

    @Provides @Singleton
    fun provideRepository(dao: TrackDao, scanner: MediaStoreScanner): MusicRepository =
        MusicRepositoryImpl(dao, scanner)

    @Provides @Singleton
    fun providePlayerController(@ApplicationContext ctx: Context) =
        PlayerController(ctx)
}
