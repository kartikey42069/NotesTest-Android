package com.example.notestest

import retrofit2.Call
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    // 10.0.2.2 is the special IP to talk to your laptop from the emulator
    private const val BASE_URL = "https://notestest-pv4k.onrender.com/"

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create()) // Converts JSON strings to Note objects
            .build()
            .create(ApiService::class.java) //
    }

    fun onResponse(call: Call<Note>, response: Response<Note>) {
        if (response.isSuccessful) {
            println("REAL SUCCESS: ${response.body()}")
        } else {
            // This will tell us if it's a 404, 500, or 403 error
            println("SERVER ERROR: ${response.code()} - ${response.errorBody()?.string()}")
        }
    }
}