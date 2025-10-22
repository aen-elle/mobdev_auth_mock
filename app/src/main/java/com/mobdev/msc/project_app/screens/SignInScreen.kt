package com.mobdev.msc.project_app.screens

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun SignInScreen(modifier: Modifier = Modifier) {
    val toast = Toast.makeText(LocalContext.current, "Sign-in button was clicked.", Toast.LENGTH_SHORT)
    Column(
        modifier = modifier
    ) {
        Button(
            onClick = { toast.show() }
        ) {
            Text("Login with Google")
        }
    }
}