package com.konvert.app.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.SwapVert
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.konvert.app.R
import com.konvert.app.domain.models.UnitCategory
import com.konvert.app.ui.components.CategoryChip
import com.konvert.app.ui.components.ConversionResultCard
import com.konvert.app.ui.components.UnitSelector
import com.konvert.app.ui.viewmodels.MainEvent
import com.konvert.app.ui.viewmodels.MainViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun MainScreen(
    onNavigateToSettings: () -> Unit,
    viewModel: MainViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val focusManager = LocalFocusManager.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(
                        onClick = onNavigateToSettings,
                        modifier = Modifier.semantics {
                            contentDescription = "Settings"
                        }
                    ) {
                        Icon(Icons.Outlined.Settings, contentDescription = "Settings")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState())
                .imePadding()
        ) {
            // Category chips
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                UnitCategory.entries.forEach { category ->
                    CategoryChip(
                        category = category,
                        selected = state.selectedCategory == category,
                        onClick = { viewModel.onEvent(MainEvent.SelectCategory(category)) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Input field
            OutlinedTextField(
                value = state.inputText,
                onValueChange = { viewModel.onEvent(MainEvent.UpdateInput(it)) },
                label = { Text(stringResource(R.string.enter_value)) },
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Decimal,
                    imeAction = ImeAction.Done
                ),
                keyboardActions = KeyboardActions(
                    onDone = { focusManager.clearFocus() }
                ),
                isError = state.inputError,
                supportingText = if (state.inputError) {
                    { Text(stringResource(R.string.invalid_number)) }
                } else null,
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = "Value input field" }
            )

            Spacer(modifier = Modifier.height(16.dp))

            // From unit selector
            UnitSelector(
                label = stringResource(R.string.from_unit),
                selectedUnit = state.fromUnit,
                units = state.availableUnits,
                onUnitSelected = { viewModel.onEvent(MainEvent.SelectFromUnit(it)) },
                modifier = Modifier.fillMaxWidth()
            )

            // Swap button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(
                    onClick = { viewModel.onEvent(MainEvent.SwapUnits) },
                    modifier = Modifier.semantics {
                        contentDescription = "Swap units"
                    }
                ) {
                    Icon(
                        Icons.Outlined.SwapVert,
                        contentDescription = "Swap",
                        tint = MaterialTheme.colorScheme.primary
                    )
                }
            }

            // To unit selector
            UnitSelector(
                label = stringResource(R.string.to_unit),
                selectedUnit = state.toUnit,
                units = state.availableUnits,
                onUnitSelected = { viewModel.onEvent(MainEvent.SelectToUnit(it)) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Result card
            ConversionResultCard(
                result = state.result,
                isFavorite = viewModel.isFavorite(),
                onToggleFavorite = { viewModel.onEvent(MainEvent.ToggleFavorite) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
