package com.vijayi.vidyakulxml.ui

import android.content.Context
import android.net.Uri
import androidx.annotation.OptIn
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.PagerDefaults
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import com.vijayi.vidyakulxml.sealed.MyMediaItem
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.PageSize
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.vijayi.vidyakulxml.helper.ExoPlayerCache
import com.vijayi.vidyakulxml.viewmodels.MediaViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@Composable
fun MediaCarousel(viewModel: MediaViewModel = hiltViewModel()) {
    val mediaItems by viewModel.mediaItems.collectAsState()
    val pagerState = rememberPagerState(initialPage = 0, pageCount = { mediaItems.size })
    val context = LocalContext.current

    val exoPlayers = remember(mediaItems) {
        mediaItems.map { item ->
            if (item is MyMediaItem.Video) {
                ExoPlayer.Builder(context).build().apply {
                    setMediaItem(MediaItem.fromUri(item.url))
                    prepare()
                }
            } else null
        }
    }

    HorizontalPager(
        state = pagerState,
        pageSize = PageSize.Fill,
        contentPadding = PaddingValues(horizontal = 48.dp),
        pageSpacing = 16.dp,
        flingBehavior = PagerDefaults.flingBehavior(state = pagerState)
    ) { page ->
        val item = mediaItems[page]

        val scale by animateFloatAsState(
            targetValue = if (pagerState.currentPage == page) 1f else 0.8f,
            label = "scale"
        )

        Box(
            modifier = Modifier
                .graphicsLayer { scaleX = scale; scaleY = scale }
                .fillMaxWidth(0.8f)
                .aspectRatio(1f)
        ) {
            when (item) {
                is MyMediaItem.Image -> {
                    AsyncImage(
                        model = item.url,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                is MyMediaItem.Video -> {
                    val player = exoPlayers[page]!!

                    // Play only current page
                    LaunchedEffect(pagerState.currentPage) {
                        exoPlayers.forEachIndexed { index, p ->
                            p?.playWhenReady = index == pagerState.currentPage
                        }
                    }

                    AndroidView(
                        factory = { PlayerView(context).apply { this.player = player; useController = false } },
                        modifier = Modifier.fillMaxSize()
                    )
                }
            }
        }
    }

    // Preload next 1-2 videos
    LaunchedEffect(pagerState.currentPage) {
        val nextRange = (pagerState.currentPage + 1)..(pagerState.currentPage + 2)
        nextRange.forEach { index ->
            if (index < mediaItems.size) {
                val nextItem = mediaItems[index]
                if (nextItem is MyMediaItem.Video) {
                    val player = exoPlayers[index]!!
                    if (!player.isPlaying) player.prepare() // prepare if not yet
                }
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            exoPlayers.forEach { it?.release() }
        }
    }
}

