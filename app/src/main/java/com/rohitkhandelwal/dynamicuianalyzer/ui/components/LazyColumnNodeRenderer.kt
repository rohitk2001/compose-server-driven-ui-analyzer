package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.rohitkhandelwal.dynamicuianalyzer.analyzer.TrackRecompose
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun LazyColumnNodeRenderer(
    node: UiNode,
    onLazyItemTracked: (String, String) -> Unit,
    renderChild: @Composable (UiNode) -> Unit
) {
    LazyColumn(
        modifier = node.modifiers.toComposeModifier(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(node.children, key = { it.id }) { child ->
            TrackRecompose(
                nodeId = child.id,
                onTracked = { itemId ->
                    onLazyItemTracked("lazyColumn", itemId)
                }
            )

            renderChild(child)
        }
    }
}
