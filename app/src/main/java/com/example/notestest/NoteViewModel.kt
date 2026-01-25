package com.example.notestest

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NoteViewModel : ViewModel() {

    var notesList = mutableStateListOf<Note>()

    fun addNote(title: String, description: String) {
        val newNote = Note(title = title, description = description, isDone = false)

        // This creates the network 'ticket'
        val call = RetrofitClient.instance.addNote(newNote)

        // This actually sends the ticket to the server in the background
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


    fun removeNotes(note: Note) {
        viewModelScope.launch {
            try {

                notesList.remove(note)


                println("Removed note: ${note.title}")
            } catch (e: Exception) {
                println("Error removing note: ${e.message}")
            }
        }
    }


    fun toggleNoteDone(note: Note) {
        val index = notesList.indexOf(note)
        if (index != -1) {

            val updatedNote = note.copy(isDone = !note.isDone)
            notesList[index] = updatedNote


        }
    }
}


