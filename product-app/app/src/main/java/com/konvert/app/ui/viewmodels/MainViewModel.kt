package com.konvert.app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.konvert.app.data.repository.ConversionRepository
import com.konvert.app.domain.models.ConversionResult
import com.konvert.app.domain.models.FavoriteConversion
import com.konvert.app.domain.models.UnitCategory
import com.konvert.app.domain.models.UnitDef
import com.konvert.app.domain.models.UnitRegistry
import com.konvert.app.domain.usecases.ConvertUnitUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class MainUiState(
    val selectedCategory: UnitCategory = UnitCategory.LENGTH,
    val availableUnits: List<UnitDef> = emptyList(),
    val fromUnit: UnitDef? = null,
    val toUnit: UnitDef? = null,
    val inputText: String = "",
    val result: ConversionResult? = null,
    val favorites: Set<FavoriteConversion> = emptySet(),
    val inputError: Boolean = false
)

sealed class MainEvent {
    data class SelectCategory(val category: UnitCategory) : MainEvent()
    data class SelectFromUnit(val unit: UnitDef) : MainEvent()
    data class SelectToUnit(val unit: UnitDef) : MainEvent()
    data class UpdateInput(val text: String) : MainEvent()
    data object SwapUnits : MainEvent()
    data object ToggleFavorite : MainEvent()
}

@HiltViewModel
class MainViewModel @Inject constructor(
    private val convertUnitUseCase: ConvertUnitUseCase,
    private val repository: ConversionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())

    val uiState: StateFlow<MainUiState> = combine(
        _uiState,
        repository.favorites
    ) { state, favs ->
        state.copy(favorites = favs)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), MainUiState())

    init {
        viewModelScope.launch {
            repository.lastCategory.collect { category ->
                selectCategory(category, isInit = true)
            }
        }
    }

    fun onEvent(event: MainEvent) {
        when (event) {
            is MainEvent.SelectCategory -> selectCategory(event.category)
            is MainEvent.SelectFromUnit -> selectFromUnit(event.unit)
            is MainEvent.SelectToUnit -> selectToUnit(event.unit)
            is MainEvent.UpdateInput -> updateInput(event.text)
            is MainEvent.SwapUnits -> swapUnits()
            is MainEvent.ToggleFavorite -> toggleFavorite()
        }
    }

    private fun selectCategory(category: UnitCategory, isInit: Boolean = false) {
        val units = UnitRegistry.getUnitsForCategory(category)
        _uiState.update { state ->
            state.copy(
                selectedCategory = category,
                availableUnits = units,
                fromUnit = units.getOrNull(0),
                toUnit = units.getOrNull(1),
                result = null,
                inputText = if (isInit) state.inputText else ""
            )
        }
        if (!isInit) {
            viewModelScope.launch { repository.saveLastCategory(category) }
        }
        performConversion()
    }

    private fun selectFromUnit(unit: UnitDef) {
        _uiState.update { it.copy(fromUnit = unit) }
        performConversion()
    }

    private fun selectToUnit(unit: UnitDef) {
        _uiState.update { it.copy(toUnit = unit) }
        performConversion()
    }

    private fun updateInput(text: String) {
        val sanitized = text.replace(",", "")
        val isValid = sanitized.isEmpty() || sanitized.toDoubleOrNull() != null
        _uiState.update { it.copy(inputText = text, inputError = !isValid) }
        if (isValid) performConversion()
    }

    private fun swapUnits() {
        _uiState.update { state ->
            state.copy(
                fromUnit = state.toUnit,
                toUnit = state.fromUnit
            )
        }
        performConversion()
    }

    private fun toggleFavorite() {
        val state = _uiState.value
        val from = state.fromUnit ?: return
        val to = state.toUnit ?: return
        val fav = FavoriteConversion(from.id, to.id, state.selectedCategory)
        viewModelScope.launch {
            if (state.favorites.contains(fav)) {
                repository.removeFavorite(fav)
            } else {
                repository.addFavorite(fav)
            }
        }
    }

    private fun performConversion() {
        val state = _uiState.value
        val from = state.fromUnit ?: return
        val to = state.toUnit ?: return
        val sanitized = state.inputText.replace(",", "")
        val value = sanitized.toDoubleOrNull()
        if (value == null) {
            _uiState.update { it.copy(result = null) }
            return
        }
        val result = convertUnitUseCase(value, from, to)
        _uiState.update { it.copy(result = result) }
    }

    fun isFavorite(): Boolean {
        val state = uiState.value
        val from = state.fromUnit ?: return false
        val to = state.toUnit ?: return false
        return state.favorites.contains(
            FavoriteConversion(from.id, to.id, state.selectedCategory)
        )
    }
}
