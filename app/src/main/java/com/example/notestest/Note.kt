package com.example.notestest

import com.google.gson.annotations.SerializedName



data class Note(

    @SerializedName("_id") val id: String?=null,
    val title: String,
    val description: String,
    val isDone: Boolean=false,
    val date:String?=null


)


