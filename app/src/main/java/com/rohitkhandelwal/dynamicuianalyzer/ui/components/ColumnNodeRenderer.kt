package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun ColumnNodeRenderer(
    node: UiNode,
    renderChild: @Composable (UiNode) -> Unit
) {
    val isScrollable = node.props["scrollable"] == "true"

    Column(
        modifier = node.modifiers
            .toComposeModifier()
            .then(
                if (isScrollable) {
                    Modifier.verticalScroll(rememberScrollState())
                } else {
                    Modifier
                }
            ),
        verticalArrangement = Arrangement.spacedBy(0.dp)
    ) {
        node.children.forEach { child ->
            renderChild(child)
        }
    }
}
