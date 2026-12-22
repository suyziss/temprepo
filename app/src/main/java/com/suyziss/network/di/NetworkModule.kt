package com.suyziss.network.di

import com.suyziss.network.data.repository.AndroidNetworkRepository
import com.suyziss.network.domain.repository.NetworkRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class NetworkModule {
    @Binds
    @Singleton
    abstract fun bindNetworkRepository(
        implementation: AndroidNetworkRepository
    ): NetworkRepository
}
