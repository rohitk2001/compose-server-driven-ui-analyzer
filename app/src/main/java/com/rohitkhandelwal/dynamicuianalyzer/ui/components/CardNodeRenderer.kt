package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun CardNodeRenderer(
    node: UiNode,
    renderChild: @Composable (UiNode) -> Unit
) {
    Card(
        modifier = node.modifiers.toComposeModifier()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            node.children.forEach { child ->
                renderChild(child)
            }
        }
    }
}
