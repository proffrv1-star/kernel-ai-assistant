package com.kernel.ai.core.model.availability

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp

/**
 * Compact state badge chip for model availability.
 *
 * Uses M3 `AssistChip` shape at 28dp height with an icon + label.
 * Maps [ModelAvailabilityState] to the appropriate icon and color scheme.
 *
 * @param state The availability state to render.
 * @param waitingForWifi True when a Preparing download is queued until Wi-Fi; shows "Ожидание".
 * @param modifier Modifier for the chip.
 */
@Composable
fun StateBadge(
    state: ModelAvailabilityState,
    waitingForWifi: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val (label, icon, containerColor, contentColor) = when (state) {
        is ModelAvailabilityState.Ready -> BadgeValues(
            label = "Готово",
            icon = Icons.Default.CheckCircle,
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        )
        is ModelAvailabilityState.Preparing -> BadgeValues(
            label = if (state.isAutoQueued || waitingForWifi) "Ожидание" else "Загрузка",
            icon = Icons.Default.HourglassEmpty,
            containerColor = MaterialTheme.colorScheme.secondaryContainer,
            contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
        )
        is ModelAvailabilityState.ActionRequired -> BadgeValues(
            label = when (state.reason) {
                is ActionReason.LicenseRequired -> "Лицензия"
                is ActionReason.ApprovalPending -> "Ожидание"
                is ActionReason.AccessApprovalRequired -> "Доступ"
                is ActionReason.InsufficientStorage -> "Место"
                is ActionReason.DownloadFailed -> "Ошибка"
            },
            icon = Icons.Default.WarningAmber,
            containerColor = MaterialTheme.colorScheme.errorContainer,
            contentColor = MaterialTheme.colorScheme.onErrorContainer,
        )
        is ModelAvailabilityState.Unavailable -> BadgeValues(
            label = when (state.reason) {
                is UnavailableReason.AccessDenied -> "Отказано"
                is UnavailableReason.ProviderUnavailable -> "Недоступно"
                is UnavailableReason.ModelRemoved -> "Удалено"
                is UnavailableReason.UnsupportedDevice -> "Не поддерживается"
                is UnavailableReason.NotBundled -> "Недоступно"
            },
            icon = Icons.Default.Block,
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        ModelAvailabilityState.NotDisplayed -> return // Don't render a badge
    }

    Surface(
        shape = RoundedCornerShape(8.dp),
        color = containerColor,
        modifier = modifier,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                modifier = Modifier.size(14.dp),
                tint = contentColor,
            )
            Spacer(Modifier.width(4.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = contentColor,
            )
        }
    }
}

private data class BadgeValues(
    val label: String,
    val icon: ImageVector,
    val containerColor: Color,
    val contentColor: Color,
)
