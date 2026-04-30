package org.dermalyzer.core.presentation.util

import androidx.compose.runtime.Composable
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.getString
import org.jetbrains.compose.resources.stringResource

sealed interface UiText {
    data class DynamicString(val value: String) : UiText

    class StringResourceText(
        val resource: StringResource,
        val args: Array<Any> = emptyArray(),
    ) : UiText

    @Composable
    fun asString(): String = when (this) {
        is DynamicString -> value
        is StringResourceText -> stringResource(resource, *args)
    }

    suspend fun asStringAsync(): String = when (this) {
        is DynamicString -> value
        is StringResourceText -> getString(resource, *args)
    }
}
