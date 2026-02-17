package com.instagdev.data.datasource.api

import com.instagdev.data.response.UserResponse
import retrofit2.http.GET

interface ApiServices {

    @GET("doLogin/.json")
    suspend fun doLogin(): List<UserResponse>
}