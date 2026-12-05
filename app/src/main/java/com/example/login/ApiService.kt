package com.example.login

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    @POST("api/Home/Login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>
}