package com.example.todoapp.ui.theme


import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable



private val LightColors = lightColorScheme()

@Composable
fun TodoAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(

        content = content
    )
}