package com.rohitkhandelwal.dynamicuianalyzer.ui.components

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode

@Composable
fun SpacerNodeRenderer(node: UiNode) {
    val height = node.props["height"]?.toIntOrNull() ?: 0
    val width = node.props["width"]?.toIntOrNull() ?: 0

    Spacer(
        modifier = Modifier
            .height(height.dp)
            .width(width.dp)
    )
}
