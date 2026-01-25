package com.example.notestest

import retrofit2.Call

import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST




interface ApiService {
    @GET("api/notes")
    fun getNotes(): Call<List<Note>> // Remove 'suspend', add 'Call'

    @POST("api/notes")
    fun addNote(@Body note: Note): Call<Note> // Remove 'suspend', add 'Call'
}