package com.tingtingclothingstore.tingtingdelivery.Interface

import com.tingtingclothingstore.tingtingdelivery.Models.Order
import retrofit2.Response
import retrofit2.http.GET

interface OrderApi {
    @GET("order")
    suspend fun getOrders(): Response<List<Order>>
}
