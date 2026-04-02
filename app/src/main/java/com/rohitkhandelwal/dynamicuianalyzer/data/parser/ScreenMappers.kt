package com.rohitkhandelwal.dynamicuianalyzer.data.parser

import com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto.UiActionDto
import com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto.UiModifierDto
import com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto.UiNodeDto
import com.rohitkhandelwal.dynamicuianalyzer.data.parser.dto.UiScreenDto
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiAction
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiModifierSpec
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiNode
import com.rohitkhandelwal.dynamicuianalyzer.domain.model.UiScreen

//We added these methods here instead of implementing them in respective data classes for code separation

fun UiScreenDto.toDomain(): UiScreen {
    return UiScreen(
        id = id,
        title = title,
        root = root.toDomain()
    )
}

private fun UiNodeDto.toDomain(): UiNode {
    return UiNode(
        id = id,
        type = type,
        props = props,
        modifiers = modifiers.map(UiModifierDto::toDomain),
        actions = actions.mapNotNull(UiActionDto::toDomainOrNull),
        children = children.map(UiNodeDto::toDomain)
    )
}

private fun UiActionDto.toDomainOrNull(): UiAction? {
    return when (type) {
        "navigate" -> {
            target?.let(UiAction::Navigate)
        }

        "showToast" -> {
            message?.let(UiAction::ShowToast)
        }

        "updateState" -> {
            if (stateKey != null && value != null) {
                UiAction.UpdateState(
                    stateKey = stateKey,
                    value = value
                )
            } else {
                null
            }
        }

        else -> null
    }
}

private fun UiModifierDto.toDomain(): UiModifierSpec {
    return UiModifierSpec(
        type = type,
        value = value
    )
}
