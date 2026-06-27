package com.example.todoapp.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.todoapp.data.Todo

@Composable
fun TodoItem(
    todo: Todo,
    onCheckedChange: (Todo) -> Unit,
    onDeleteClick: (Todo) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {

        Checkbox(
            checked = todo.isCompleted,
            onCheckedChange = {
                onCheckedChange(todo)
            }
        )

        Text(
            text = todo.title,
            modifier = Modifier.weight(1f),
            fontSize = 16.sp
        )

        IconButton(
            onClick = {
                onDeleteClick(todo)
            }
        ) {
            Icon(
                imageVector = Icons.Default.Delete,
                contentDescription = "Delete"
            )
        }
    }
}