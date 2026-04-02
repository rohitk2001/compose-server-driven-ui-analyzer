package com.rohitkhandelwal.dynamicuianalyzer.ui.screens

import com.rohitkhandelwal.dynamicuianalyzer.analyzer.ScreenMetrics
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiScreen

data class ViewerUiState(
    val isLoading: Boolean = true,
    val screen: UiScreen? = null,
    val errorMessage: String? = null,
    val fieldValues: Map<String, String> = emptyMap(),
    val screenMetrics: ScreenMetrics = ScreenMetrics()
)
