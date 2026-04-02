package com.rohitkhandelwal.dynamicuianalyzer.domain.engine

class UiStateStore {

    fun getValue(
        fieldValues: Map<String, String>,
        key: String
    ): String {
        return fieldValues[key].orEmpty()
    }

    fun updateValue(
        fieldValues: Map<String, String>,
        key: String,
        value: String
    ): Map<String, String> {
        return fieldValues + (key to value)
    }

    fun applyUpdates(
        fieldValues: Map<String, String>,
        updates: List<Pair<String, String>>
    ): Map<String, String> {
        return updates.fold(fieldValues) { currentValues, (key, value) ->
            updateValue(
                fieldValues = currentValues,
                key = key,
                value = value
            )
        }
    }
}
