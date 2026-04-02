package com.rohitkhandelwal.dynamicuianalyzer.ui.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import com.rohitkhandelwal.dynamicuianalyzer.analyzer.AnalyzerOverlay
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.DynamicScreenRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.collectLazyStructureMetrics
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.countComponentTypes
import com.rohitkhandelwal.dynamicuianalyzer.ui.renderer.countNodes

@Composable
fun ViewerScreen(
    uiState: ViewerUiState,
    viewModel: ViewerViewModel,
    showToast: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier = modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
        ) {
            when {
                uiState.isLoading -> {
                    Text(text = "Loading screen...")
                }

                uiState.errorMessage != null -> {
                    Text(text = "Error: ${uiState.errorMessage}")
                }

                uiState.screen != null -> {
                    val screen = uiState.screen

                    LaunchedEffect(screen.id) {
                        val lazyStructureMetrics = screen.root.collectLazyStructureMetrics()

                        viewModel.updateScreenStructureMetrics(
                            renderedNodeCount = screen.root.countNodes(),
                            componentTypeCounts = screen.root.countComponentTypes(),
                            lazyContainerCount = lazyStructureMetrics.lazyContainerCount,
                            lazyItemCount = lazyStructureMetrics.lazyItemCount
                        )
                    }

                    DynamicScreenRenderer(
                        node = screen.root,
                        onFirstRenderObserved = {
                            viewModel.updateFirstRenderDuration(
                                uiState.screenMetrics.loadDurationMs
                            )
                        },
                        onLazyItemTracked = { containerType, nodeId ->
                            viewModel.trackLazyItemRecomposition(containerType, nodeId)
                        },
                        onButtonClick = { node ->
                            val message = viewModel.onNodeClicked(node)
                            if (message != null) {
                                showToast(message)
                            }
                        },
                        textFieldValueProvider = { key ->
                            viewModel.getFieldValue(key)
                        },
                        onTextFieldValueChange = { key, value ->
                            viewModel.updateFieldValue(key, value)
                        },
                        textResolver = { rawText ->
                            viewModel.resolveText(rawText)
                        }
                    )
                }
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .fillMaxSize()
        ) {
            AnalyzerOverlay(
                screenMetrics = uiState.screenMetrics,
                modifier = Modifier.fillMaxSize()
            )
        }
    }
}
