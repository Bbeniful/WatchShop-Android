package com.bbeniful.nav

import androidx.navigation3.runtime.NavKey
import com.bbeniful.domian.model.Watch
import kotlinx.serialization.Serializable

@Serializable
data class WatchDetailsRoute(val watch: Watch): NavKey