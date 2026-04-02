package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun TextNodeRenderer(
    node: UiNode,
    textResolver: (String) -> String
) {
    Text(
        text = textResolver(node.props["text"].orEmpty()),
        modifier = node.modifiers.toComposeModifier()
    )
}
