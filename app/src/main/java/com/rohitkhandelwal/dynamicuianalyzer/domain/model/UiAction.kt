package com.rohitkhandelwal.dynamicuianalyzer.domain.model

sealed interface UiAction {
    data class Navigate(
        val target: String
    ) : UiAction

    data class ShowToast(
        val message: String
    ) : UiAction

    data class UpdateState(
        val stateKey: String,
        val value: String
    ) : UiAction
}