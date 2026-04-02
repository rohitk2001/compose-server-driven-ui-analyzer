package com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto

import kotlinx.serialization.Serializable

@Serializable
data class UiActionDto(
    val type: String,
    val target: String? = null,
    val message: String? = null,
    val stateKey: String? = null,
    val value: String? = null
)