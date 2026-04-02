package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.rohitkhandelwal.dynamicuianalyzer.analyzer.TrackRecompose
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.toComposeModifier

@Composable
fun LazyRowNodeRenderer(
    node: UiNode,
    onLazyItemTracked: (String, String) -> Unit,
    renderChild: @Composable (UiNode) -> Unit
) {
    LazyRow(
        modifier = node.modifiers.toComposeModifier(),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(node.children, key = { it.id }) { child ->
            TrackRecompose(
                nodeId = child.id,
                onTracked = { itemId ->
                    onLazyItemTracked("lazyRow", itemId)
                }
            )

            renderChild(child)
        }
    }
}
