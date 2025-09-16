package com.vijayi.vidyakulxml.sealed

import com.vijayi.vidyakulxml.models.Users

sealed class MainItem {
    data class TypeA(val users: List<Users>) : MainItem() //data for xml
    data class TypeB(val users: List<Users>) : MainItem() // data for compose
}
