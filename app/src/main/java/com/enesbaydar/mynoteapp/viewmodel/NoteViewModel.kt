package com.enesbaydar.mynoteapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.enesbaydar.mynoteapp.data.local.Note
import com.enesbaydar.mynoteapp.data.local.NoteDao
import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class NoteViewModel @Inject constructor (private val dao: NoteDao) : ViewModel() {

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes

    init {
        viewModelScope.launch {
            dao.getAllNotes().collect {
                _notes.value = it
            }
        }
    }

    fun insertNote(title: String, content: String) {
        viewModelScope.launch {
            val note = Note(title = title, content = content)
            dao.insertNote(note)
        }
    }

    fun deleteNote(note: Note) {
        viewModelScope.launch {
            dao.deleteNote(note)
        }
    }

    fun updateNote(note: Note) {
        viewModelScope.launch {
            dao.updateNote(note)
        }
    }
}

// ViewModel Factory
class NoteViewModelFactory(private val dao: NoteDao) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(NoteViewModel::class.java)) {
            return NoteViewModel(dao) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

//Neden Factory’li olan daha iyi?
//
//Temiz mimariye uygun:
//ViewModel sadece iş mantığını bilir. Database veya context’le ilgilenmez.
//
//Test etmesi kolay:
//İleride test yazmak istersen dao’yu kolayca “fake” bir versiyonla değiştirebilirsin.
//
//Bağımlılıklar dışarıdan gelir (Dependency Injection):
//Bu sayede kod daha düzenli ve sürdürülebilir olur.
//
//Gerçek uygulamalarda standart yaklaşım:
//Profesyonel projelerde — ister Room, ister API olsun — ViewModel’ler Factory (veya Hilt) ile oluşturulur.