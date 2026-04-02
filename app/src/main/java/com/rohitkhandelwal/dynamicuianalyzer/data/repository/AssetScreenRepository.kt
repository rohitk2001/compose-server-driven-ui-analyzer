package com.rohitkhandelwal.dynamicuianalyzer.data.repository

import android.content.Context
import com.rohitkhandelwal.dynamicuianalyzer.data.parser.JsonScreenParser
import com.rohitkhandelwal.dynamicuianalyzer.data.parser.ParseResult

class AssetScreenRepository(
    private val context: Context,
    private val parser: JsonScreenParser
) : ScreenRepository {

    override fun getScreen(screenId: String): ParseResult {
        val jsonString = context.assets
            .open("$screenId.json")
            .bufferedReader()
            .use { it.readText() }

        return parser.parse(jsonString)
    }
}
