package com.tingtingclothingstore.tingtingdelivery.Helper

import android.content.Context
import android.content.SharedPreferences
import com.tingtingclothingstore.tingtingdelivery.Models.User

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("app_session", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_USER_ID = "user_id"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_TOKEN = "token"
    }

    var Users: List<User>? = null
    var loggedInUser: User? = null
    var DeliveredBy: Int = 1

    fun saveLoginSession(userid: Int, email: String, token: String) {
        prefs.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putInt(KEY_USER_ID, userid)
            .putString(KEY_USER_EMAIL, email)
            .putString(KEY_TOKEN, token)
            .apply()
    }

    fun isLoggedIn(): Boolean {
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false)
    }

    fun getUserId(): Int {
        return prefs.getInt(KEY_USER_ID, 0)
    }

    fun getUserEmail(): String? {
        return prefs.getString(KEY_USER_EMAIL, null)
    }

    fun getToken(): String? {
        return prefs.getString(KEY_TOKEN, null)
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}