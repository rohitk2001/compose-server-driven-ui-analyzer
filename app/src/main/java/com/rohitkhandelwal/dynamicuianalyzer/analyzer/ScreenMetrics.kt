package com.rohitkhandelwal.dynamicuianalyzer.analyzer

data class ScreenMetrics(
    val screenId: String = "",
    val loadDurationMs: Long = 0L,
    val parseDurationMs: Long = 0L,
    val firstRenderDurationMs: Long = 0L,
    val renderedNodeCount: Int = 0,
    val lazyContainerCount: Int = 0,
    val lazyItemCount: Int = 0,
    val componentTypeCounts: Map<String, Int> = emptyMap(),
    val textFieldUpdateCount: Int = 0,
    val buttonClickCount: Int = 0,
    val navigationCount: Int = 0,
    val lazyColumnItemRecompositionCounts: Map<String, Int> = emptyMap(),
    val lazyRowItemRecompositionCounts: Map<String, Int> = emptyMap()
)
