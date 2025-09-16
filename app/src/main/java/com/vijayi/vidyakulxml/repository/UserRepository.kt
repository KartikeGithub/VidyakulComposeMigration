package com.vijayi.vidyakulxml.repository

import com.vijayi.vidyakulxml.api.ApiService
import com.vijayi.vidyakulxml.models.Users
import javax.inject.Inject

class UserRepository @Inject constructor(
    private val api: ApiService,
){

    suspend fun getUsers() : List<Users>{
        return api.getUsers()
    }
}