package com.tingtingclothingstore.tingtingdelivery.Interface

import com.tingtingclothingstore.tingtingdelivery.Models.Order
import com.tingtingclothingstore.tingtingdelivery.Models.Sale
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface DeliveryApi {
    @PUT("delivery/{SALEID}")
    suspend fun itemDelivered(
        @Path("SALEID") saleId: String,
        @Body payload: Order
    ): Response<ResponseBody>
}