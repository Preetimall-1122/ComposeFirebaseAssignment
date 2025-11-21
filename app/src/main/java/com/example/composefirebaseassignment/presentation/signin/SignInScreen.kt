package com.example.composefirebaseassignment.presentation.signin

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.PreviewScreenSizes
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.composefirebaseassignment.R
import com.example.composefirebaseassignment.presentation.component.GoogleSignInButton
import com.example.composefirebaseassignment.ui.theme.ComposeFirebaseAssignmentTheme

@Composable
fun SignInScreen(
    windowSize: WindowWidthSizeClass, modifier: Modifier
) {

    when (windowSize) {
        WindowWidthSizeClass.Compact -> {
            Column(
                modifier = modifier
                    .fillMaxSize()
                    .background(color = MaterialTheme.colorScheme.outlineVariant),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(R.drawable.logo),
                    contentDescription = "image_logo",
                    modifier = modifier.size(120.dp)
                )
                Text(
                    text = stringResource(R.string.measurement_text), fontSize = 30.sp
                )
                Text(
                    text = stringResource(R.string.measure_progress_not_perfection_text),
                    fontStyle = FontStyle.Italic,
                    fontSize = 12.sp
                )
                GoogleSignInButton(
                    modifier = modifier,
                    secondaryName = stringResource(R.string.loading_state),
                    primaryName = stringResource(R.string.sign_In_with_google_button),
                    onClick = {

                    })
                WithoutLoginButton(modifier = modifier)

            }
        }

        else -> {
            Row(
                modifier = Modifier.fillMaxSize(),
            ) {
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .weight(1f)
                        .background(color = MaterialTheme.colorScheme.outlineVariant),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = "image_logo",
                        modifier = modifier.size(100.dp)
                    )
                    Text(
                        text = stringResource(R.string.measurement_text), fontSize = 30.sp
                    )
                    Text(
                        text = stringResource(R.string.measure_progress_not_perfection_text),
                        fontStyle = FontStyle.Italic,
                        fontSize = 12.sp
                    )

                }
                Column(
                    modifier = modifier
                        .fillMaxSize()
                        .weight(1f)
                        .background(color = MaterialTheme.colorScheme.outlineVariant),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    GoogleSignInButton(
                        modifier = modifier,
                        secondaryName = stringResource(R.string.loading_state),
                        primaryName = stringResource(R.string.sign_In_with_google_button),
                        onClick = {

                        })
                    WithoutLoginButton(modifier = modifier)

                }


            }


        }
    }

}

@Composable
private fun WithoutLoginButton(modifier: Modifier) {
    Text(
        stringResource(R.string.continue_without_login_button),
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp),
        textAlign = TextAlign.Center,
        fontStyle = FontStyle.Normal
    )
}

@Composable
@PreviewScreenSizes()
fun SignInScreenPreview() {
    ComposeFirebaseAssignmentTheme {
        SignInScreen(modifier = Modifier, windowSize = WindowWidthSizeClass.Medium)
    }
}
