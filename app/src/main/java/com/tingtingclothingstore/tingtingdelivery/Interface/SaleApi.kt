package com.tingtingclothingstore.tingtingdelivery.Interface

import com.tingtingclothingstore.tingtingdelivery.Models.Sale
import okhttp3.ResponseBody
import org.json.JSONObject
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface SaleApi {

    @GET("sale")
    suspend fun getSale(): Response<List<Sale>>

    @PUT("sale/{SALEID}")
    suspend fun updateSale(
        @Path("SALEID") saleId: String,
        @Body payload: Sale
    ): Response<ResponseBody>
}