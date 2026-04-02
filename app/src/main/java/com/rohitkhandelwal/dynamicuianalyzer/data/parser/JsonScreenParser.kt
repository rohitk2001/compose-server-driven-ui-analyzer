package com.rohitkhandelwal.dynamicuianalyzer.data.parser

import com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto.UiScreenDto
import kotlinx.serialization.json.Json

class JsonScreenParser {

    private val json = Json {
        ignoreUnknownKeys = true
    }

    fun parse(jsonString: String): ParseResult {
        val start = System.currentTimeMillis()
        val screenDto = json.decodeFromString<UiScreenDto>(jsonString)
        val screen = screenDto.toDomain()
        val end = System.currentTimeMillis()

        return ParseResult(
            screen = screen,
            parseDurationMs = end - start
        )
    }
}
