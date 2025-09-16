package com.vijayi.vidyakulxml.repository

import androidx.lifecycle.ViewModel
import com.vijayi.vidyakulxml.sealed.MediaItem
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MediaViewModel @Inject constructor(
    private val repository: MediaRepository
) : ViewModel() {

    private val _mediaItems = MutableStateFlow<List<MediaItem>>(emptyList())
    val mediaItems: StateFlow<List<MediaItem>> = _mediaItems.asStateFlow()

    init {
        viewModelScope.launch {
            val items = repository.getMediaItems() // fetch from API or local
            _mediaItems.value = items
        }
    }
}