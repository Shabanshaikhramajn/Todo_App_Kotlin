package com.example.todoapp.repository
import androidx.lifecycle.LiveData

import com.example.todoapp.data.Todo
import com.example.todoapp.data.TodoDao

class TodoRepository (
    private  val todoDao: TodoDao
) {

    val allTodos: LiveData<List<Todo>> =
        todoDao.getAllTodos()


    suspend fun insert(todo: Todo) {
        todoDao.insert(todo)

    }

    suspend fun update(todo: Todo){
        todoDao.update(todo)
    }

    suspend fun delete(todo: Todo){
        todoDao.delete(todo)
    }
}