package com.rohitkhandelwal.dynamicuianalyzer.analyzer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Composable
fun AnalyzerOverlay(
    screenMetrics: ScreenMetrics,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF262626))
            .padding(16.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Runtime Analyzer",
            style = MaterialTheme.typography.titleMedium,
            color = Color.White
        )

        SummaryMetricsRow(
            firstLabel = "Load",
            firstValue = "${screenMetrics.loadDurationMs} ms",
            secondLabel = "Render",
            secondValue = "${screenMetrics.firstRenderDurationMs} ms"
        )

        SummaryMetricsRow(
            firstLabel = "Nodes",
            firstValue = screenMetrics.renderedNodeCount.toString(),
            secondLabel = "Lazy Items",
            secondValue = screenMetrics.lazyItemCount.toString()
        )

        MetricSection(title = "Screen") {
            MetricRow("Screen ID", screenMetrics.screenId)
            MetricRow("Screen Load Time", "${screenMetrics.loadDurationMs} ms")
            MetricRow("JSON Parse Time", "${screenMetrics.parseDurationMs} ms")
            MetricRow("First Render", "${screenMetrics.firstRenderDurationMs} ms")
        }

        MetricSection(title = "Structure") {
            MetricRow("Rendered Nodes", screenMetrics.renderedNodeCount.toString())
            MetricRow("Lazy Containers", screenMetrics.lazyContainerCount.toString())
            MetricRow("Lazy Items Declared", screenMetrics.lazyItemCount.toString())

            screenMetrics.componentTypeCounts
                .toSortedMap()
                .forEach { (type, count) ->
                    MetricRow(type, count.toString())
                }
        }

        MetricSection(title = "Interactions") {
            MetricRow("Text Input Updates", screenMetrics.textFieldUpdateCount.toString())
            MetricRow("Button Clicks", screenMetrics.buttonClickCount.toString())
            MetricRow("Navigations", screenMetrics.navigationCount.toString())
        }

        if (screenMetrics.lazyColumnItemRecompositionCounts.isNotEmpty() ||
            screenMetrics.lazyRowItemRecompositionCounts.isNotEmpty()
        ) {
            MetricSection(title = "Lazy Metrics") {
                MetricRow(
                    "LazyColumn Items Observed",
                    screenMetrics.lazyColumnItemRecompositionCounts.size.toString()
                )
                MetricRow(
                    "LazyRow Items Observed",
                    screenMetrics.lazyRowItemRecompositionCounts.size.toString()
                )
                MetricRow(
                    "Top LazyColumn Count",
                    screenMetrics.lazyColumnItemRecompositionCounts.values.maxOrNull()?.toString() ?: "0"
                )
                MetricRow(
                    "Top LazyRow Count",
                    screenMetrics.lazyRowItemRecompositionCounts.values.maxOrNull()?.toString() ?: "0"
                )
            }
        }

        if (screenMetrics.lazyColumnItemRecompositionCounts.isNotEmpty()) {
            MetricSection(title = "LazyColumn Item Counts") {
                screenMetrics.lazyColumnItemRecompositionCounts
                    .toSortedMap()
                    .forEach { (itemId, count) ->
                        MetricRow(itemId, count.toString())
                    }
            }
        }

        if (screenMetrics.lazyRowItemRecompositionCounts.isNotEmpty()) {
            MetricSection(title = "LazyRow Item Counts") {
                screenMetrics.lazyRowItemRecompositionCounts
                    .toSortedMap()
                    .forEach { (itemId, count) ->
                        MetricRow(itemId, count.toString())
                    }
            }
        }
    }
}

@Composable
private fun SummaryMetricsRow(
    firstLabel: String,
    firstValue: String,
    secondLabel: String,
    secondValue: String
) {
    Row(modifier = Modifier.fillMaxWidth()) {
        SummaryMetricCard(
            label = firstLabel,
            value = firstValue,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(12.dp))

        SummaryMetricCard(
            label = secondLabel,
            value = secondValue,
            modifier = Modifier.weight(1f)
        )
    }
}

@Composable
private fun SummaryMetricCard(
    label: String,
    value: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF303030))
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = Color(0xFFBDBDBD)
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = Color.White
            )
        }
    }
}

@Composable
private fun MetricSection(
    title: String,
    content: @Composable () -> Unit
) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleSmall,
            color = Color(0xFFBDBDBD)
        )

        content()

        HorizontalDivider(color = Color(0xFF4A4A4A))
    }
}

@Composable
private fun MetricRow(
    label: String,
    value: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = Color(0xFFE0E0E0)
        )

        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = Color.White
        )
    }
}
