package com.rohitkhandelwal.dynamicuianalyzer.domain.model

data class UiNode(
    val id: String,
    val type: String,
    val props: Map<String, String> = emptyMap(),
    val modifiers: List<UiModifierSpec> = emptyList(),
    val actions: List<UiAction> = emptyList(),
    val children: List<UiNode> = emptyList()
)