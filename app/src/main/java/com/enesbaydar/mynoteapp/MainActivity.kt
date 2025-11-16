package com.enesbaydar.mynoteapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.enesbaydar.mynoteapp.data.local.NoteDatabase
import com.enesbaydar.mynoteapp.ui.screens.AddEditNoteScreen
import com.enesbaydar.mynoteapp.ui.screens.NoteListScreen
import com.enesbaydar.mynoteapp.ui.theme.MyNoteAppTheme
import com.enesbaydar.mynoteapp.viewmodel.NoteViewModel

import com.enesbaydar.mynoteapp.viewmodel.NoteViewModelFactory
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        setContent {
            val viewModel: NoteViewModel = hiltViewModel()


            MyNoteAppTheme {
                val noteViewModel: NoteViewModel by viewModels()

            var showAddScreen by remember { mutableStateOf(false) }

            if (showAddScreen) {
                AddEditNoteScreen(noteViewModel = noteViewModel) {
                    showAddScreen = false
                }
            } else {
                NoteListScreen(noteViewModel = noteViewModel) {
                    showAddScreen = true
                }
            }
        }
    }
}
}
