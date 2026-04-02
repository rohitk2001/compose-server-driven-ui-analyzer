package com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto

import kotlinx.serialization.Serializable

@Serializable
data class UiNodeDto(
    val id: String,
    val type: String,
    val props: Map<String, String> = emptyMap(),
    val modifiers: List<UiModifierDto> = emptyList(),
    val actions: List<UiActionDto> = emptyList(),
    val children: List<UiNodeDto> = emptyList()
)