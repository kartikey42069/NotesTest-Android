package com.example.notestest

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import retrofit2.Retrofit

class NoteViewModel : ViewModel() {

    var notesList = mutableStateListOf<Note>()

    fun addNote(title: String, description: String) {
        val newNote = Note(title = title, description = description, isDone = false)

        val call = RetrofitClient.instance.addNote(newNote)


        call.enqueue(object : retrofit2.Callback<Note> {
            override fun onResponse(call: retrofit2.Call<Note>, response: retrofit2.Response<Note>) {
                if (response.isSuccessful) {
                    response.body()?.let { savedNote ->
                        notesList.add(savedNote)
                        println("Success: Note saved to Cloud!")
                    }
                } else {
                    println("Server Error: ${response.code()}")
                }
            }

            override fun onFailure(call: retrofit2.Call<Note>, t: Throwable) {
                println("Connection Failed: ${t.message}")
            }
        })
    }

    fun fetchNotes() {

        val call = RetrofitClient.instance.getNotes()

        call.enqueue(object : retrofit2.Callback<List<Note>> {
            override fun onResponse(call: retrofit2.Call<List<Note>>, response: retrofit2.Response<List<Note>>) {
                if (response.isSuccessful) {
                    response.body()?.let { cloudNotes ->

                        notesList.clear()
                        notesList.addAll(cloudNotes)
                        println("Fetch Success: ${cloudNotes.size} notes loaded")
                    }
                } else {
                    println("Fetch Error: ${response.code()}")
                }
            }

            override fun onFailure(call: retrofit2.Call<List<Note>>, t: Throwable) {
                println("Fetch Failed: ${t.message}")
            }
        })
    }


    fun removeNotes(note: Note) {

        val noteId=note.id ?: return


        val call = RetrofitClient.instance.deleteNote(noteId)

        call.enqueue(object : retrofit2.Callback<Void> {
            override fun onResponse(call: retrofit2.Call<Void>, response: retrofit2.Response<Void>) {
                if (response.isSuccessful) {
                    notesList.remove(note)
                    println("Success: Deleted from Cloud!")
                } else {
                    println("Delete Error: ${response.code()}")
                }
            }

            override fun onFailure(call: retrofit2.Call<Void>, t: Throwable) {
                println("Delete Failed: ${t.message}")
            }
        })
    }



    fun toggleNoteDone(note: Note) {
        val noteId=note.id?: return
        val updatedStatus= !note.isDone

        val updatedNote= note.copy(isDone = updatedStatus)

        val call= RetrofitClient.instance.updateNote(noteId,updatedNote)

        call.enqueue(object : retrofit2.Callback<Note> {
            override fun onResponse(call: retrofit2.Call<Note>, response: retrofit2.Response<Note>) {
                if (response.isSuccessful) {
                    // Only update the UI list if the server confirms it saved!
                    val index = notesList.indexOf(note)
                    if (index != -1) {
                        notesList[index] = updatedNote
                    }
                    println("Success: Toggle synced to Cloud!")
                }
            }

            override fun onFailure(call: retrofit2.Call<Note>, t: Throwable) {
                println("Update Failed: Check your server connection.")
            }
        })
    }
}


