package com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto

import kotlinx.serialization.Serializable

@Serializable
data class UiScreenDto(
    val id: String,
    val title: String,
    val root: UiNodeDto
)