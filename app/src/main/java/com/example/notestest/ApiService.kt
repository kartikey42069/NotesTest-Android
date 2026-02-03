package com.example.notestest

import retrofit2.Call

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path
import retrofit2.http.PUT



interface ApiService {
    @GET("api/notes")
    fun getNotes(): Call<List<Note>>

    @POST("api/notes")
    fun addNote(@Body note: Note): Call<Note>

    @DELETE("api/notes/{id}")
    fun deleteNote(@Path("id") id: String) : Call<Void>

    @PUT("api/notes/{id}")
    fun updateNote(@Path("id") id: String, @Body note: Note): Call<Note>
}