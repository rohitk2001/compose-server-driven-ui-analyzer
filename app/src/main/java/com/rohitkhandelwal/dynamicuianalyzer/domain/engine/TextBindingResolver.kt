package com.rohitkhandelwal.dynamicuianalyzer.domain.engine

class TextBindingResolver {

    fun resolve(
        rawText: String,
        fieldValues: Map<String, String>
    ): String {
        var resolvedText = rawText

        fieldValues.forEach { (key, value) ->
            resolvedText = resolvedText.replace("{{${key}}}", value)
        }

        return resolvedText
            .replace(Regex("\\{\\{[^}]+\\}\\}"), "")
            .replace(Regex("\\s+"), " ")
            .trim()
    }
}
