package com.rohitkhandelwal.dynamicuianalyzer.ui.renderer

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiModifierSpec
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.ButtonNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.CardNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.ColumnNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.LazyColumnNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.LazyRowNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.RowNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.SpacerNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.TextFieldNodeRenderer
import com.rohitkhandelwal.dynamicuianalyzer.ui.components.TextNodeRenderer

@Composable
fun DynamicScreenRenderer(
    node: UiNode,
    onFirstRenderObserved: () -> Unit = {},
    onLazyItemTracked: (String, String) -> Unit = { _, _ -> },
    onButtonClick: (UiNode) -> Unit = {},
    textFieldValueProvider: (String) -> String = { "" },
    onTextFieldValueChange: (String, String) -> Unit = { _, _ -> },
    textResolver: (String) -> String = { it }
) {
    SideEffect {
        onFirstRenderObserved()
    }

    val renderChild: @Composable (UiNode) -> Unit = { child ->
        DynamicScreenRenderer(
            node = child,
            onFirstRenderObserved = onFirstRenderObserved,
            onLazyItemTracked = onLazyItemTracked,
            onButtonClick = onButtonClick,
            textFieldValueProvider = textFieldValueProvider,
            onTextFieldValueChange = onTextFieldValueChange,
            textResolver = textResolver
        )
    }

    when (node.type) {
        "column" -> {
            ColumnNodeRenderer(node = node, renderChild = renderChild)
        }

        "row" -> {
            RowNodeRenderer(node = node, renderChild = renderChild)
        }

        "lazyColumn" -> {
            LazyColumnNodeRenderer(
                node = node,
                onLazyItemTracked = onLazyItemTracked,
                renderChild = renderChild
            )
        }

        "lazyRow" -> {
            LazyRowNodeRenderer(
                node = node,
                onLazyItemTracked = onLazyItemTracked,
                renderChild = renderChild
            )
        }

        "card" -> {
            CardNodeRenderer(node = node, renderChild = renderChild)
        }

        "text" -> {
            TextNodeRenderer(node = node, textResolver = textResolver)
        }

        "button" -> {
            ButtonNodeRenderer(node = node, onClick = onButtonClick)
        }

        "textField" -> {
            TextFieldNodeRenderer(
                node = node,
                textFieldValueProvider = textFieldValueProvider,
                onTextFieldValueChange = onTextFieldValueChange
            )
        }

        "spacer" -> {
            SpacerNodeRenderer(node = node)
        }

        else -> {
            Text(
                text = "Unsupported component: ${node.type}",
                modifier = node.modifiers.toComposeModifier()
            )
        }
    }
}

fun UiNode.countNodes(): Int {
    return 1 + children.sumOf { it.countNodes() }
}

data class LazyStructureMetrics(
    val lazyContainerCount: Int,
    val lazyItemCount: Int
)

fun UiNode.countComponentTypes(): Map<String, Int> {
    val counts = mutableMapOf(type to 1)

    children.forEach { child ->
        child.countComponentTypes().forEach { (childType, count) ->
            counts[childType] = (counts[childType] ?: 0) + count
        }
    }

    return counts
}

fun UiNode.collectLazyStructureMetrics(): LazyStructureMetrics {
    val isLazyContainer = type == "lazyColumn" || type == "lazyRow"
    val currentContainerCount = if (isLazyContainer) 1 else 0
    val currentLazyItemCount = if (isLazyContainer) children.size else 0

    return children.fold(
        LazyStructureMetrics(
            lazyContainerCount = currentContainerCount,
            lazyItemCount = currentLazyItemCount
        )
    ) { accumulatedMetrics, child ->
        val childMetrics = child.collectLazyStructureMetrics()

        LazyStructureMetrics(
            lazyContainerCount = accumulatedMetrics.lazyContainerCount + childMetrics.lazyContainerCount,
            lazyItemCount = accumulatedMetrics.lazyItemCount + childMetrics.lazyItemCount
        )
    }
}

fun List<UiModifierSpec>.toComposeModifier(): Modifier {
    var modifier: Modifier = Modifier

    forEach { modifierSpec ->
        modifier = when (modifierSpec.type) {
            "padding" -> modifier.padding((modifierSpec.value ?: "0").toInt().dp)
            "paddingTop" -> modifier.padding(top = (modifierSpec.value ?: "0").toInt().dp)
            "fillMaxWidth" -> modifier.fillMaxWidth()
            "fillMaxSize" -> modifier.fillMaxSize()
            "height" -> modifier.height((modifierSpec.value ?: "0").toInt().dp)
            else -> modifier
        }
    }

    return modifier
}
