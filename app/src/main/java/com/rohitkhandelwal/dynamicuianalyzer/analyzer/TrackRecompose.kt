package com.rohitkhandelwal.dynamicuianalyzer.analyzer

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect

@Composable
fun TrackRecompose(
    nodeId: String,
    onTracked: (String) -> Unit
) {
    SideEffect {
        onTracked(nodeId)
    }
}
