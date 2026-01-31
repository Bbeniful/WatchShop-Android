package com.bbeniful.di

import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.presentation.navigation.openWatchDetails
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.multibindings.IntoSet

@Module
@InstallIn(ActivityRetainedComponent::class)
object WatchDetailsModule {

    @IntoSet
    @Provides
    fun provideWatchDetailsEntryBuilder(): EntryProviderScope<Any>.() -> Unit = {
        openWatchDetails()
    }
}