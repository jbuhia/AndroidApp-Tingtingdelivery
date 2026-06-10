package com.tingtingclothingstore.tingtingdelivery.Models

import android.os.Parcelable

data class LoginResponse(
    val status: Boolean,
    val message: String,
    val data: User
)

