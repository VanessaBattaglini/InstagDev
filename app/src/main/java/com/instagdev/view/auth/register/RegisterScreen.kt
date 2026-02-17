package com.instagdev.view.auth.register

import androidx.compose.animation.AnimatedContent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.instagdev.R
import com.instagdev.view.core.componets.InstagButton
import com.instagdev.view.core.componets.InstagButtonSecondary
import com.instagdev.view.core.componets.InstagText
import com.instagdev.view.core.componets.InstagTextField


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegisterScreen(
    registerViewModel: RegisterViewModel = hiltViewModel(),
    navigateBack: () -> Unit
) {
    val uiState: RegisterUiState by registerViewModel.uiState.collectAsStateWithLifecycle()

    val title: String
    val subtitle: String
    val label: String
    val segurity: String
    val changeModeTitle: String

    when(uiState.isPhoneMode){
        true -> {
            title = stringResource(R.string.register_screen_movil_number)
            subtitle = stringResource(R.string.register_screen_text_movil)
            label = stringResource(R.string.register_screen_textfiedl_movil)
            segurity = stringResource(R.string.register_screen_text2_segurity)
            changeModeTitle = stringResource(R.string.register_screen_button_register_with_phone)
        }
        false -> {
            title = stringResource(R.string.register_screen_email)
            subtitle = stringResource(R.string.register_screen_text_email)
            label = stringResource(R.string.register_screen_textfiedl_email)
            segurity = stringResource(R.string.register_screen_text2_segurity_email)
            changeModeTitle = stringResource(R.string.register_screen_button_register_email)
        }

    }

    Scaffold(
        topBar = {
            TopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                ),
                title = {},
                navigationIcon = {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "arrow_back",
                        tint = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.clickable{ navigateBack()}
                    )
                }
            )
        }
    ) { paddingValue ->
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier
                .padding(paddingValue)
                .padding(horizontal = 16.dp)
                .background(MaterialTheme.colorScheme.background)

        ) {
            AnimatedContent(title){ animatedTitle ->
                InstagText(
                    modifier = Modifier.fillMaxWidth(),
                    text = animatedTitle,
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(8.dp))
            InstagText(
                text = subtitle,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(16.dp))
            InstagTextField(
                modifier = Modifier.fillMaxWidth(),
                value = uiState.value,
                label = { Text(label)},
                onValueChange = { registerViewModel.onRegisterChanged(it) },
            )
            Spacer(modifier = Modifier.height(10.dp))
            InstagText(
                text = segurity,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(modifier = Modifier.height(16.dp))
            InstagButton(
                modifier = Modifier.fillMaxWidth(),
                text = stringResource(R.string.register_screen_button),
                onClick = {},
                enabled = uiState.isRegisterEnabled
            )
            Spacer(modifier = Modifier.height(12.dp))
            InstagButtonSecondary(
                onClick = {registerViewModel.onChangeMode()},
                modifier = Modifier.fillMaxWidth(),
                title = changeModeTitle,
                titleColor = MaterialTheme.colorScheme.onSurfaceVariant,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.onBackground)
            )
            Spacer(modifier = Modifier.weight(1f))
            InstagText(
                modifier = Modifier.padding(4.dp),
                text = stringResource(R.string.register_screen_text_find_my_account),
                color = MaterialTheme.colorScheme.primary,)

        }
    }
}