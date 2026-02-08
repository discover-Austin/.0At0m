package com.konvert.app.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AvTimer
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.Speed
import androidx.compose.material.icons.outlined.SquareFoot
import androidx.compose.material.icons.outlined.Straighten
import androidx.compose.material.icons.outlined.Storage
import androidx.compose.material.icons.outlined.Thermostat
import androidx.compose.material.icons.outlined.WaterDrop
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.konvert.app.domain.models.UnitCategory

@Composable
fun CategoryChip(
    category: UnitCategory,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    FilterChip(
        selected = selected,
        onClick = onClick,
        label = { Text(category.displayName) },
        leadingIcon = {
            Icon(
                imageVector = categoryIcon(category),
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        },
        modifier = modifier.semantics {
            contentDescription = "${category.displayName} category"
        }
    )
}

fun categoryIcon(category: UnitCategory): ImageVector = when (category) {
    UnitCategory.LENGTH -> Icons.Outlined.Straighten
    UnitCategory.WEIGHT -> Icons.Outlined.Balance
    UnitCategory.TEMPERATURE -> Icons.Outlined.Thermostat
    UnitCategory.VOLUME -> Icons.Outlined.WaterDrop
    UnitCategory.SPEED -> Icons.Outlined.Speed
    UnitCategory.AREA -> Icons.Outlined.SquareFoot
    UnitCategory.TIME -> Icons.Outlined.AvTimer
    UnitCategory.DATA -> Icons.Outlined.Storage
}
