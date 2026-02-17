package com.instagdev.view.auth.login


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.instagdev.R
import com.instagdev.view.core.componets.InstagButton
import com.instagdev.view.core.componets.InstagButtonSecondary
import com.instagdev.view.core.componets.InstagText
import com.instagdev.view.core.componets.InstagTextField

@Composable
fun LoginScreen(
    loginViewModel: LoginViewModel = hiltViewModel(),
    navigateToRegister: () -> Unit
) {
    val uiState: LoginUiState by loginViewModel.uiState.collectAsStateWithLifecycle()

    Scaffold { padding ->
        Column(
            Modifier
                .background(MaterialTheme.colorScheme.background)
                .padding(padding)
                .padding(horizontal = 24.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            InstagText(
                text = stringResource(R.string.login_screen_text_spain),
                modifier = Modifier.padding(top = 22.dp)
            )
            Spacer(Modifier.weight(1f))
            Image(
                modifier = Modifier.requiredSize(50.dp), painter = painterResource(R.drawable.logo),
                contentDescription = "Logo InstagDev"
            )
            Spacer(Modifier.weight(1f))

            InstagTextField(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(30),
                value = uiState.email,
                label = { Text(stringResource(R.string.login_screen_textfield_email)) },
                onValueChange = { loginViewModel.onEmailChanced(it) })

            Spacer(Modifier.height(10.dp))

            InstagTextField(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(30),
                value = uiState.password,
                label = { Text(stringResource(R.string.login_screen_textfield_password)) },
                onValueChange = { loginViewModel.onPasswordChanced(it) })

            Spacer(Modifier.height(10.dp))

            InstagButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.login_screen_button_login),
                onClick = {loginViewModel.onClickSelector()},
                enabled = uiState.isLoginEnabled
            )

            TextButton(onClick = {})
            {
                InstagText(
                    text = stringResource(R.string.login_screen_button_forgot_password),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            Spacer(Modifier.weight(1.3f))

            InstagButtonSecondary(
                modifier = Modifier.fillMaxWidth(),
                onClick = { navigateToRegister() },
                title = stringResource(R.string.login_screen_button_create_account)
            )


            Icon(
                modifier = Modifier
                    .width(60.dp)
                    .padding(vertical = 22.dp),
                painter = painterResource(R.drawable.meta),
                contentDescription = "Image Meta",
                tint = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

