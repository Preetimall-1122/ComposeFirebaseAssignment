package com.example.composefirebaseassignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.windowsizeclass.ExperimentalMaterial3WindowSizeClassApi
import androidx.compose.material3.windowsizeclass.calculateWindowSizeClass
import androidx.compose.ui.Modifier
import com.example.composefirebaseassignment.presentation.signin.SignInScreen
import com.example.composefirebaseassignment.ui.theme.ComposeFirebaseAssignmentTheme

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3WindowSizeClassApi::class)
class MainActivity : ComponentActivity() {
     override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeFirebaseAssignmentTheme {
                Scaffold(
                    topBar = {
                        TopAppBar(
                            title = { Text("djnfdmfnd", color = MaterialTheme.colorScheme.error) }
                        )
                    },
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    val windowSize = calculateWindowSizeClass(activity = this)
                    SignInScreen(windowSize.widthSizeClass,
                        Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

