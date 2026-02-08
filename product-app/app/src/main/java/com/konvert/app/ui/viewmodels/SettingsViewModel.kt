package com.konvert.app.ui.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.konvert.app.data.repository.ConversionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: ConversionRepository
) : ViewModel() {

    val darkMode: StateFlow<String> = repository.darkMode
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), "system")

    fun setDarkMode(mode: String) {
        viewModelScope.launch {
            repository.setDarkMode(mode)
        }
    }
}
