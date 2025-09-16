package com.vijayi.vidyakulxml.api

import com.vijayi.vidyakulxml.helper.Constants.users_api
import com.vijayi.vidyakulxml.models.Users
import retrofit2.http.GET

interface ApiService {

    @GET(users_api)
    suspend fun getUsers(): List<Users>
}