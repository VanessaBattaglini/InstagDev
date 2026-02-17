package com.instagdev.view.core.componets

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape


@Composable
fun InstagTextField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    shape: Shape = MaterialTheme.shapes.medium,
    label: @Composable () -> Unit
) {
    OutlinedTextField(
        modifier = modifier,
        shape = shape,
        value = value,
        label = label,
        onValueChange = { onValueChange(it) }
    )
}
