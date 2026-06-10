package com.tingtingclothingstore.tingtingdelivery.Interface

import com.tingtingclothingstore.tingtingdelivery.Models.User
import retrofit2.Response
import retrofit2.http.GET

interface UserApi {

    @GET("users")
    suspend fun getUsers(): Response<List<User>>
}