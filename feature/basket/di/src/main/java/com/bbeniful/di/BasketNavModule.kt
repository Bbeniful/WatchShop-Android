package com.bbeniful.di

import androidx.navigation3.runtime.EntryProviderScope
import com.bbeniful.nav.WatchDetailsRoute
import com.bbeniful.presentation.navigation.openBasket
import com.bbeniful.presentation.navigator.Navigator
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ActivityRetainedComponent
import dagger.multibindings.IntoSet

@Module
@InstallIn(ActivityRetainedComponent::class)
object BasketNavModule {

    @IntoSet
    @Provides
    fun provideBasketEntryBuilder(navigator: Navigator): EntryProviderScope<Any>.() -> Unit = {
        openBasket(
            onWatchClicked = { watch ->
                navigator.goTo(WatchDetailsRoute(watch))
            }
        )
    }
}