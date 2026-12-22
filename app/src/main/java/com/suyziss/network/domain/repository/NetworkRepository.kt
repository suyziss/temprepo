package com.suyziss.network.domain.repository

import com.suyziss.network.domain.model.NetworkSnapshot
import kotlinx.coroutines.flow.Flow

interface NetworkRepository {
    fun observeNetwork(): Flow<NetworkSnapshot>
    suspend fun currentNetwork(): NetworkSnapshot
}
