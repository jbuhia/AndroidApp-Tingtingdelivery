package com.tingtingclothingstore.tingtingdelivery.Retrofit

import com.tingtingclothingstore.tingtingdelivery.Interface.CustomerApi
import com.tingtingclothingstore.tingtingdelivery.Interface.DeliveryApi
import com.tingtingclothingstore.tingtingdelivery.Interface.LoginApi
import com.tingtingclothingstore.tingtingdelivery.Interface.OrderApi
import com.tingtingclothingstore.tingtingdelivery.Interface.SaleApi
import com.tingtingclothingstore.tingtingdelivery.Interface.UserApi
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL = "https://api.tingtingclothingstore.com/api/"

    val customer: CustomerApi by lazy {

        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(CustomerApi::class.java)
    }

    val user: UserApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(UserApi::class.java)
    }

    val login: LoginApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(LoginApi::class.java)
    }


    val order: OrderApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(OrderApi::class.java)
    }

    val sale: SaleApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(SaleApi::class.java)
    }

    val delivery: DeliveryApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(DeliveryApi::class.java)
    }
}