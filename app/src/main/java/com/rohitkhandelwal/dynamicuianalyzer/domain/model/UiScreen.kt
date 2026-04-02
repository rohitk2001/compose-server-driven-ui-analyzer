package com.rohitkhandelwal.dynamicuianalyzer.domain.model

data class UiScreen(
    val id: String,
    val title: String,
    val root: UiNode
)