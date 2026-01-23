package com.example.notestest

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.lifecycle.ViewModel



class NoteViewModel: ViewModel() {
    val myNotes=
        mutableStateListOf(Note("DSA","Do this daily"),
            Note("Rule","Allow yourself to mistakes"),
            Note("App dev","Upskill yourself")

        )

    fun removeNotes(note: Note){
        myNotes.remove(note);
    }

    fun toggleNoteDone(note:Note){
        val index=myNotes.indexOf(note)
        if(index!=-1){
            myNotes[index]=note.copy(isDone = !note.isDone)
        }
    }



}


