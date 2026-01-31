package com.bbeniful.di

import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.NavKey
import com.bbeniful.presentation.navigation.openWatches
import com.bbeniful.presentation.navigator.Navigator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.multibindings.IntoSet

@Module
@InstallIn(ActivityRetainedComponent::class)
object FeatureWatchesModule {

    @IntoSet
    @Provides
    fun provideWatchesEntryBuilder(navigator: Navigator) : EntryProviderScope<Any>.() -> Unit = {
        openWatches(backstack = navigator.backStack)
    }
}