package com.rohitkhandelwal.dynamicuianalyzer.domain.engine

import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiAction

data class ActionHandlerResult(
    val toastMessage: String? = null,
    val navigationTarget: String? = null,
    val stateUpdates: List<Pair<String, String>> = emptyList()
)

class ActionHandler {

    fun handle(actions: List<UiAction>): ActionHandlerResult {
        var toastMessage: String? = null
        var navigationTarget: String? = null
        val stateUpdates = mutableListOf<Pair<String, String>>()

        actions.forEach { action ->
            when (action) {
                is UiAction.Navigate -> {
                    navigationTarget = action.target
                }

                is UiAction.ShowToast -> {
                    toastMessage = action.message
                }

                is UiAction.UpdateState -> {
                    stateUpdates.add(action.stateKey to action.value)
                }
            }
        }

        return ActionHandlerResult(
            toastMessage = toastMessage,
            navigationTarget = navigationTarget,
            stateUpdates = stateUpdates
        )
    }
}
