package com.vijayi.vidyakulxml.sealed

sealed class MyMediaItem {
    data class Image(val url: String) : MyMediaItem()
    data class Video(val url: String) : MyMediaItem()
}