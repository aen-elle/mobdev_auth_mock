package com.mobdev.msc.project_app

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.google.firebase.FirebaseApp
import com.mobdev.msc.project_app.screens.HomeScreen
import com.mobdev.msc.project_app.screens.SignInScreen
import com.mobdev.msc.project_app.screens.SignInViewModel
import com.mobdev.msc.project_app.ui.theme.Project_appTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        FirebaseApp.initializeApp(this)
        enableEdgeToEdge()
        setContent {
            Project_appTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                        MainApp(
                            modifier = Modifier.fillMaxSize().padding(innerPadding),
                            SignInViewModel()
                        )
                }
            }
        }
    }
}

@Composable
fun MainApp(modifier: Modifier = Modifier, signInViewModel: SignInViewModel ) {
    val user by signInViewModel.user.collectAsState()

    if (user != null) {
        val username = user!!.displayName
        HomeScreen(username)
    } else {
        SignInScreen(modifier = modifier.fillMaxSize())
    }
}
