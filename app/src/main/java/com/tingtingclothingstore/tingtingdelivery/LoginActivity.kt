package com.tingtingclothingstore.tingtingdelivery

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.util.AttributeSet
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.tingtingclothingstore.tingtingdelivery.Helper.SessionManager
import com.tingtingclothingstore.tingtingdelivery.Models.Login
import com.tingtingclothingstore.tingtingdelivery.Models.User
import com.tingtingclothingstore.tingtingdelivery.Retrofit.RetrofitClient
import com.google.gson.Gson
import com.tingtingclothingstore.tingtingdelivery.Models.ApiResponse
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Deferred
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.launch


class LoginActivity : AppCompatActivity() {

    lateinit var sessionManager:SessionManager
    private lateinit var progressBar: ProgressBar
    private lateinit var contentLayout: View
    var deliveryBy = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        sessionManager = SessionManager(this@LoginActivity)
        progressBar = findViewById(R.id.progressBar)
        contentLayout = findViewById(R.id.contentLayout)

        loadLoggedInUser()

    }

    private fun loadLoggedInUser() {

        progressBar.visibility = View.VISIBLE
        contentLayout.visibility = View.GONE

        // API call
        lifecycleScope.launch {
            try {
                val response = RetrofitClient.user.getUsers()

                if (response.isSuccessful) {

                    progressBar.visibility = View.GONE
                    contentLayout.visibility = View.VISIBLE

                    val UserList =  response.body() ?: emptyList()

                    sessionManager.Users = UserList

                    Log.d("Fetch users is success", "$UserList")

                    LoadLoginPage()
                }else{
                    Log.d("Fetch users is Error: ", "${response.message().toString()}")
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun LoadLoginPage(){
        val btnLogin = findViewById<Button>(R.id.btnLogin)

        btnLogin.setOnClickListener {

            val LogEmail = findViewById<EditText>(R.id.etUsername).text.toString().lowercase().trim()
            val LogPassword = findViewById<EditText>(R.id.etPassword).text.toString().trim()

            if(!LogEmail.isNullOrEmpty() && !LogPassword.isNullOrEmpty())
            {
                // Validate username/password here
                val u: User? = sessionManager.Users?.firstOrNull({it.email.trim().lowercase() == LogEmail})

                Log.d("UserSearch:", "Found Name: ${u?.name}, Email: ${u?.email}")

                if(u != null){

                    val intent = Intent(this, MainActivity::class.java)

                    var IsFailedLogin = false

                    lifecycleScope.launch {

                        Log.d("Initial Login", "Start")

                        try {
                            val payload = Login(
                                email = LogEmail,
                                password = LogPassword
                            )

                            val response = RetrofitClient.login.loginUser(payload)

                            Log.d("Initial Login", "Result = $response")

                            if (response.isSuccessful) {

                                Log.d("LOGIN", "CODE = ${response.code()}")

                                if (response.isSuccessful) {

                                    val body = response.body()

                                    Log.d("LOGIN", "BODY = $body")

                                    Log.e("LOGIN STATUS", "ERROR = ${response.body().toString()}")


                                    if (body != null) {

                                        val status = body.status

                                        if(status == true){
                                            Log.d("LOGIN", "LOGIN SUCCESS")

                                            startActivity(intent)

                                            finish()

                                        }else{
                                            Log.e("LOGIN STATUS", "ERROR = ${response.body().toString()}")
                                        }

                                    }

                                } else {

                                    Log.e("LOGIN", "ERROR = ${response.errorBody()?.string()}")
                                }


                            } else {
                                IsFailedLogin = true
                                Log.d("LOGIN FAILED", "LOGIN FAILED")
                            }

                        } catch (e: Exception) {
                            IsFailedLogin = true
                            Log.e("Initial Login", "Error: ${e.message}", e)
                        }

                    }

                    if(IsFailedLogin){
                        Toast.makeText(
                            this,
                            "Invalid Password.",
                            Toast.LENGTH_LONG
                        ).show()
                    }

                }else{
                    Toast.makeText(
                        this,
                        "User email is not found.",
                        Toast.LENGTH_LONG
                    ).show()
                }


            }else{
                Toast.makeText(
                    this,
                    "Prease provide required user Email and Password.",
                    Toast.LENGTH_LONG
                ).show()
            }

        }

    }

    private fun LoginAsync(u: User, logPassword: String): Deferred<Boolean> {
        return CoroutineScope(Dispatchers.IO).async {
            try {
                val payload = Login(u.email, logPassword)
                val response = RetrofitClient.login.loginUser(payload)

                Log.d("LOGIN", "Code = ${response.code()}")
                Log.d("LOGIN", "Success = ${response.isSuccessful}")

                response.isSuccessful

            } catch (e: Exception) {
                Log.e("LOGIN", "Error: ${e.message}", e)
                false
            }
        }
    }

    private fun Login(u: User, LogPassword: String): Boolean {

        var result = false

        var responseMessage: String? = null

        val login: Login = Login(u.email,LogPassword)

        lifecycleScope.launch {

            try {

                val response = RetrofitClient.login.loginUser(login)

                result = response.isSuccessful

                if (response.isSuccessful) {

                    val body = response.body().toString()

                    Log.d("LOGIN SUCCESS", "Success: $body")

                    val loginResponse = Gson().fromJson(
                        body,
                        ApiResponse::class.java
                    )

                    sessionManager.saveLoginSession(
                        userid = u.id,
                        email = u.email,
                        token = loginResponse.Data.token.toString()
                    )

                }else{
                    responseMessage = response.toString()
                    Log.e("LOGIN", "Error code: ${response.code()}")
                }

            } catch (e: Exception) {

                //e.printStackTrace()
                responseMessage = e.message.toString()
            }
        }

        if(!responseMessage.isNullOrEmpty()){
            Log.d("Login Error: ",responseMessage.toString())
        }

        return result
    }

    private fun fetchUsers():Boolean {

        var result = false


        lifecycleScope.launch {

            try {

                val response = RetrofitClient.user.getUsers()

                if (response.isSuccessful) {

                    val UserList =  response.body() ?: emptyList()

                    sessionManager.Users = UserList

                    Log.d("Fetch users is success", "$UserList")

                    result = true
                }

            } catch (e: Exception) {

                e.printStackTrace()
            }
        }

        return result
    }

}