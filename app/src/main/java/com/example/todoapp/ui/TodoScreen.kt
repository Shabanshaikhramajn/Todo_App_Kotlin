package com.example.todoapp.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.runtime.collectAsState
import com.example.todoapp.viewmodel.TodoViewModel


@Composable
fun TodoScreen (
    viewModel: TodoViewModel
) {

    val todos by viewModel.todos.collectAsState()

    var todoText by remember {
        mutableStateOf("")
    }

    Column  (
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        OutlinedTextField (
            value = todoText,
            onValueChange = {
                todoText = it
            },
            modifier = Modifier.fillMaxWidth(),
            label = {
                 Text("Enter Todo")

            }

        )
        Spacer(modifier = Modifier.height(8.dp))

        LazyColumn {
            items(todos) { todo ->
                TodoItem(
                    todo = todo,
                    onCheckedChange = {
                        viewModel.toggleCompleted(todo)
                    },
                    onDeleteClick = {
                        viewModel.delete(todo)
                    }
                )

            }
        }
   }

}