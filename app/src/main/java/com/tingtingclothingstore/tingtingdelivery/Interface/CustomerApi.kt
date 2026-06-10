package com.tingtingclothingstore.tingtingdelivery.Interface

import com.tingtingclothingstore.tingtingdelivery.Models.Customer
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.PUT
import retrofit2.http.Path

interface CustomerApi {

    @GET("customer")
    suspend fun getCustomers(): Response<List<Customer>>

    @PUT("customer/{CUSTOMERID}")
    suspend fun updateCustomer(
        @Path("CUSTOMERID") CUSTOMERID: String,
        @Body payload: Customer
    ): Response<ResponseBody>

}