package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun ButtonNodeRenderer(
    node: UiNode,
    onClick: (UiNode) -> Unit
) {
    Button(
        onClick = { onClick(node) },
        modifier = node.modifiers.toComposeModifier()
    ) {
        Text(text = node.props["text"].orEmpty())
    }
}
