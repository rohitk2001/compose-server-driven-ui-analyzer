package com.rohitkhandelwal.dynamicuianalyzer.data.parser

import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiScreen

data class ParseResult(
    val screen: UiScreen,
    val parseDurationMs: Long
)