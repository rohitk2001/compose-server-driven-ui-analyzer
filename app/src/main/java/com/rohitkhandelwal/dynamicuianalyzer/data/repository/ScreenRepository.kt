package com.rohitkhandelwal.dynamicuianalyzer.data.repository

import com.rohitkhandelwal.dynamicuianalyzer.data.parser.ParseResult

interface ScreenRepository {
    fun getScreen(screenId: String): ParseResult
}