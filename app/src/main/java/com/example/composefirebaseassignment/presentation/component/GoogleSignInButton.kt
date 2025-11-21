package com.example.composefirebaseassignment.presentation.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composefirebaseassignment.R

@Composable
fun GoogleSignInButton(
    modifier: Modifier,
    primaryName: String,
    secondaryName: String,
    loadingState: Boolean = false,
    onClick: () -> Unit
) {

    val list  by lazy {
        mutableStateOf(listOf("price,name"))
    }


    var buttonText by remember { mutableStateOf(primaryName) }
    LaunchedEffect(key1 = loadingState) {
        buttonText = if (loadingState) secondaryName else primaryName
    }


    Button(
        onClick = { onClick() },
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 40.dp, end = 40.dp)
    ) {
        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            Image(
                painter = painterResource(R.drawable.ic_google),
                contentDescription = "signIn button"
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "${list.value.size}",
                textAlign = TextAlign.Center,
                style = MaterialTheme.typography.bodyLarge
            )
            if (loadingState) {
                Spacer(modifier = Modifier.width(5.dp))
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    strokeWidth = 2.dp,
                    color = MaterialTheme.colorScheme.primary
                )
            }

        }
    }
}

@Preview
@Composable
fun GoogleSignInButtonPreview() {
    GoogleSignInButton(
        modifier = Modifier,
        primaryName = "",
        secondaryName = "",
        loadingState = false,
        onClick = {}
    )
}