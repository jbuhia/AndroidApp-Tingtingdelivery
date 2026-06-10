package com.tingtingclothingstore.tingtingdelivery.Interface

import com.tingtingclothingstore.tingtingdelivery.Models.Login
import com.tingtingclothingstore.tingtingdelivery.Models.LoginResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface LoginApi {
    @POST("login")
    suspend fun loginUser(@Body payload: Login): Response<LoginResponse>
}