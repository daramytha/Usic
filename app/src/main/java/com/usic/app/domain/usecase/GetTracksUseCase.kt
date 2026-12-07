package com.usic.app.domain.usecase

import com.usic.app.data.model.Track
import com.usic.app.domain.repository.MusicRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTracksUseCase @Inject constructor(
    private val repository: MusicRepository
) {
    operator fun invoke(): Flow<List<Track>> = repository.observeTracks()
}
