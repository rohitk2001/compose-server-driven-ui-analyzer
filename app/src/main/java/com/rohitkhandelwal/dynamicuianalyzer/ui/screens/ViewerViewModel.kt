package com.rohitkhandelwal.dynamicuianalyzer.ui.screens

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.rohitkhandelwal.dynamicuianalyzer.data.repository.ScreenRepository
import com.rohitkhandelwal.dynamicuianalyzer.domain.engine.ActionHandler
import com.rohitkhandelwal.dynamicuianalyzer.domain.engine.TextBindingResolver
import com.rohitkhandelwal.dynamicuianalyzer.domain.engine.UiStateStore
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode

class ViewerViewModel(
    private val screenRepository: ScreenRepository
) : ViewModel() {

    var uiState by mutableStateOf(ViewerUiState())
        private set

    private val textBindingResolver = TextBindingResolver()
    private val actionHandler = ActionHandler()
    private val uiStateStore = UiStateStore()

    init {
        loadScreen("home")
    }

    fun loadScreen(screenId: String) {
        val existingFieldValues = uiState.fieldValues
        val previousMetrics = uiState.screenMetrics
        val loadStart = System.currentTimeMillis()

        uiState = uiState.copy(
            isLoading = true,
            screen = null,
            errorMessage = null,
            screenMetrics = previousMetrics.copy(
                screenId = screenId,
                loadDurationMs = 0L,
                parseDurationMs = 0L,
                firstRenderDurationMs = 0L,
                renderedNodeCount = 0,
                lazyContainerCount = 0,
                lazyItemCount = 0,
                componentTypeCounts = emptyMap(),
                lazyColumnItemRecompositionCounts = emptyMap(),
                lazyRowItemRecompositionCounts = emptyMap()
            )
        )

        uiState = try {
            val parseResult = screenRepository.getScreen(screenId)
            val loadEnd = System.currentTimeMillis()

            ViewerUiState(
                isLoading = false,
                screen = parseResult.screen,
                fieldValues = existingFieldValues,
                screenMetrics = previousMetrics.copy(
                    screenId = parseResult.screen.id,
                    loadDurationMs = loadEnd - loadStart,
                    parseDurationMs = parseResult.parseDurationMs,
                    firstRenderDurationMs = 0L,
                    renderedNodeCount = 0,
                    lazyContainerCount = 0,
                    lazyItemCount = 0,
                    componentTypeCounts = emptyMap(),
                    lazyColumnItemRecompositionCounts = emptyMap(),
                    lazyRowItemRecompositionCounts = emptyMap()
                )
            )
        } catch (exception: Exception) {
            ViewerUiState(
                isLoading = false,
                errorMessage = exception.message ?: "Something went wrong",
                fieldValues = existingFieldValues,
                screenMetrics = previousMetrics.copy(
                    screenId = screenId,
                    loadDurationMs = 0L,
                    parseDurationMs = 0L,
                    firstRenderDurationMs = 0L,
                    renderedNodeCount = 0,
                    lazyContainerCount = 0,
                    lazyItemCount = 0,
                    componentTypeCounts = emptyMap(),
                    lazyColumnItemRecompositionCounts = emptyMap(),
                    lazyRowItemRecompositionCounts = emptyMap()
                )
            )
        }
    }

    fun getFieldValue(key: String): String {
        return uiStateStore.getValue(
            fieldValues = uiState.fieldValues,
            key = key
        )
    }

    fun updateFieldValue(key: String, value: String) {
        uiState = uiState.copy(
            fieldValues = uiStateStore.updateValue(
                fieldValues = uiState.fieldValues,
                key = key,
                value = value
            ),
            screenMetrics = uiState.screenMetrics.copy(
                textFieldUpdateCount = uiState.screenMetrics.textFieldUpdateCount + 1
            )
        )
    }

    fun trackLazyItemRecomposition(
        containerType: String,
        nodeId: String
    ) {
        val currentMetrics = uiState.screenMetrics
        val currentCounts = when (containerType) {
            "lazyRow" -> currentMetrics.lazyRowItemRecompositionCounts
            else -> currentMetrics.lazyColumnItemRecompositionCounts
        }
        val updatedCounts = currentCounts + (nodeId to ((currentCounts[nodeId] ?: 0) + 1))

        uiState = uiState.copy(
            screenMetrics = currentMetrics.copy(
                lazyColumnItemRecompositionCounts = if (containerType == "lazyColumn") {
                    updatedCounts
                } else {
                    currentMetrics.lazyColumnItemRecompositionCounts
                },
                lazyRowItemRecompositionCounts = if (containerType == "lazyRow") {
                    updatedCounts
                } else {
                    currentMetrics.lazyRowItemRecompositionCounts
                }
            )
        )
    }

    fun onNodeClicked(node: UiNode): String? {
        uiState = uiState.copy(
            screenMetrics = uiState.screenMetrics.copy(
                buttonClickCount = uiState.screenMetrics.buttonClickCount + 1
            )
        )

        val result = actionHandler.handle(node.actions)
        val updatedFieldValues = uiStateStore.applyUpdates(
            fieldValues = uiState.fieldValues,
            updates = result.stateUpdates
        )

        val stateUpdateCount = result.stateUpdates.size

        uiState = uiState.copy(
            fieldValues = updatedFieldValues,
            screenMetrics = uiState.screenMetrics.copy(
                textFieldUpdateCount = uiState.screenMetrics.textFieldUpdateCount + stateUpdateCount
            )
        )

        result.navigationTarget?.let { target ->
            uiState = uiState.copy(
                screenMetrics = uiState.screenMetrics.copy(
                    navigationCount = uiState.screenMetrics.navigationCount + 1
                )
            )
            loadScreen(target)
        }

        return result.toastMessage
    }

    fun updateScreenStructureMetrics(
        renderedNodeCount: Int,
        componentTypeCounts: Map<String, Int>,
        lazyContainerCount: Int,
        lazyItemCount: Int
    ) {
        val currentMetrics = uiState.screenMetrics

        if (
            currentMetrics.renderedNodeCount == renderedNodeCount &&
            currentMetrics.componentTypeCounts == componentTypeCounts &&
            currentMetrics.lazyContainerCount == lazyContainerCount &&
            currentMetrics.lazyItemCount == lazyItemCount
        ) {
            return
        }

        uiState = uiState.copy(
            screenMetrics = currentMetrics.copy(
                renderedNodeCount = renderedNodeCount,
                componentTypeCounts = componentTypeCounts,
                lazyContainerCount = lazyContainerCount,
                lazyItemCount = lazyItemCount
            )
        )
    }

    fun updateFirstRenderDuration(firstRenderDurationMs: Long) {
        if (uiState.screenMetrics.firstRenderDurationMs != 0L) return

        uiState = uiState.copy(
            screenMetrics = uiState.screenMetrics.copy(
                firstRenderDurationMs = firstRenderDurationMs
            )
        )
    }

    fun resolveText(rawText: String): String {
        return textBindingResolver.resolve(
            rawText = rawText,
            fieldValues = uiState.fieldValues
        )
    }
}
