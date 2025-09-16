package com.vijayi.vidyakulxml.helper

import android.content.Context
import androidx.annotation.OptIn
import androidx.media3.common.util.UnstableApi
import androidx.media3.database.StandaloneDatabaseProvider
import androidx.media3.datasource.cache.LeastRecentlyUsedCacheEvictor
import androidx.media3.datasource.cache.SimpleCache
import java.io.File

// Provide ExoPlayer cache (singleton in your app)
@UnstableApi
object ExoPlayerCache {
    private var simpleCache: SimpleCache? = null

    @OptIn(UnstableApi::class)
    fun getInstance(context: Context): SimpleCache {
        if (simpleCache == null) {
            val cacheDir = File(context.cacheDir, "exo_cache")
            val evictor = LeastRecentlyUsedCacheEvictor(100 * 1024 * 1024) // 100MB
            simpleCache = SimpleCache(cacheDir, evictor, StandaloneDatabaseProvider(context))
        }
        return simpleCache!!
    }
}
