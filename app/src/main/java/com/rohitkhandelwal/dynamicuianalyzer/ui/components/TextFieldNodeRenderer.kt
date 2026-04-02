package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun TextFieldNodeRenderer(
    node: UiNode,
    textFieldValueProvider: (String) -> String,
    onTextFieldValueChange: (String, String) -> Unit
) {
    val valueKey = node.props["valueKey"].orEmpty()

    OutlinedTextField(
        value = textFieldValueProvider(valueKey),
        onValueChange = { newValue ->
            onTextFieldValueChange(valueKey, newValue)
        },
        label = {
            Text(text = node.props["label"].orEmpty())
        },
        modifier = node.modifiers.toComposeModifier()
    )
}
