package com.tingtingclothingstore.tingtingdelivery.Models

import java.util.Date

data class User(
    val id: Int,
    val name: String,
    val email: String,
    val token: String?,
    val email_verified_at: Date?,
    val created_at: Date,
    val updated_at: Date
)

