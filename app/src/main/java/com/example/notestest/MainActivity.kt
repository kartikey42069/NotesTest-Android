package com.example.notestest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel




class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: NoteViewModel= viewModel()
            var searchQuery by rememberSaveable { mutableStateOf("") }

// 3. Use the 'viewModel' instance you already created, NOT the function viewModel()
            val filteredNotes = if (searchQuery.isEmpty()) {
                viewModel.notesList
            } else {
                viewModel.notesList.filter {
                    it.title.contains(searchQuery, ignoreCase = true) ||
                            it.description.contains(searchQuery, ignoreCase = true)
                }
            }



            val notesList= viewModel.notesList
            var title by rememberSaveable { mutableStateOf("") }
            var description by rememberSaveable { mutableStateOf("") }

            LaunchedEffect(Unit) {
                viewModel.fetchNotes()
            }






            Scaffold(
                topBar = {
                    TopAppBar(
                        colors = TopAppBarDefaults.topAppBarColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        ),
                        title = { Text(text = "My Notes") }
                    )
                }



            ) { innerPadding->
                Column(
                    modifier = Modifier
                        .padding(innerPadding)
                        .padding(16.dp)
                        .fillMaxSize()
                ) {
                    OutlinedTextField(
                        value = title,
                        onValueChange = {title=it},
                        modifier = Modifier.fillMaxWidth(),
                        label = {Text("Title")},

                    )

                    OutlinedTextField(
                        value = description,
                        onValueChange = {description=it},
                        modifier = Modifier.fillMaxWidth(),
                        label = {Text("Description")},

                    )
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp),
                        label = { Text("Search your notes...") },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                        shape = RoundedCornerShape(12.dp),
                        singleLine = true
                    )

                    Button(
                        onClick = {
                            if (title.isNotEmpty() && description.isNotEmpty()){
                                viewModel.addNote(title,description)
                                title=""
                                description=""
                            }
                        },
                        Modifier
                            .fillMaxWidth()
                            .padding(top = 10.dp)
                    ) {
                        Text("Save Note")
                    }
                    LazyColumn(
                        modifier = Modifier.padding(top=10.dp).weight(1f),

                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        items(filteredNotes){ note->
                            NoteItem(
                                note = note,
                                onRemove = { viewModel.removeNotes(note) },
                                onToggle = {viewModel.toggleNoteDone(note)}
                            )

                        }
                    }
                }

            }


        }
    }




}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NoteItem(note: Note, onRemove:()-> Unit, onToggle:()->Unit){
    Card(
        modifier = Modifier.fillMaxWidth().padding(8.dp).clickable{onToggle()},
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(text=note.title, fontWeight = FontWeight.Bold,
                    style = if (note.isDone) TextStyle(textDecoration = TextDecoration.LineThrough)
                else LocalTextStyle.current
                )
                Text(text=note.description,
                    style = if(note.isDone) TextStyle(textDecoration = TextDecoration.LineThrough)
                else LocalTextStyle.current)

                
            }

            IconButton(onClick = onRemove) {
                Icon(imageVector = Icons.Default.Delete, contentDescription = "Delete")

            }
        }
    }



}



