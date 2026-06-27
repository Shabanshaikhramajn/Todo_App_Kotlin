package com.example.todoapp.viewmodel


import android.app.Application
import androidx.lifecycle.*
import com.example.todoapp.data.Todo
import com.example.todoapp.data.TodoDatabase
import com.example.todoapp.repository.TodoRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class TodoViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val repository: TodoRepository

    val todos: StateFlow<List<Todo>>

    init {
        val dao = TodoDatabase.getDatabase(application).todoDao()
        repository = TodoRepository(dao)
        todos = repository.allTodos
            .asFlow()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(5000),
                initialValue = emptyList()
            )
    }

    fun insert(title: String) {

        viewModelScope.launch {
            repository.insert(
                Todo(title = title)
            )
        }
    }

    fun delete(todo: Todo) {

        viewModelScope.launch {
            repository.delete(todo)
        }
    }

    fun toggleCompleted(todo: Todo) {

        viewModelScope.launch {

            repository.update(
                todo.copy(
                    isCompleted = !todo.isCompleted
                )
            )
        }
    }
}