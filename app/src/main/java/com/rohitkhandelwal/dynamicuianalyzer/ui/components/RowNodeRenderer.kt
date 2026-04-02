package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun RowNodeRenderer(
    node: UiNode,
    renderChild: @Composable (UiNode) -> Unit
) {
    Row(
        modifier = node.modifiers.toComposeModifier(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        node.children.forEach { child ->
            renderChild(child)
        }
    }
}
