package com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto

import kotlinx.serialization.Serializable

@Serializable
data class UiModifierDto(
    val type: String,
    val value: String? = null
)