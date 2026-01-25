package com.bbeniful.di

import android.content.Context
import com.bbeniful.data.provider.NetworkProviderImpl
import com.bbeniful.domian.provider.NetworkProvider
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class ProviderModule {

    @Provides
    fun provideNetworkProvider(@ApplicationContext context: Context): NetworkProvider =
        NetworkProviderImpl(context = context)
}
