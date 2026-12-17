package com.example.my_test_app.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.my_test_app.domain.AppInfo
import com.example.my_test_app.domain.InstallState
import com.example.my_test_app.domain.usecase.ObserveAppDetailsUseCase
import com.example.my_test_app.domain.usecase.ToggleWishlistUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AppDetailsUiState(
    val appInfo: AppInfo? = null,
    val installState: InstallState = InstallState.NotInstalled,
    val isLoading: Boolean = true
)

@HiltViewModel
class AppDetailsViewModel @Inject constructor(
    private val observeAppDetailsUseCase: ObserveAppDetailsUseCase,
    private val toggleWishlistUseCase: ToggleWishlistUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(AppDetailsUiState())
    val uiState = _uiState.asStateFlow()

    private var installJob: Job? = null

    fun observeAppDetails(id: String) {
        viewModelScope.launch {
            observeAppDetailsUseCase(id)
                .catch { _uiState.value = _uiState.value.copy(isLoading = false) }
                .collect { appInfo ->
                    _uiState.value = _uiState.value.copy(appInfo = appInfo, isLoading = false)
                }
        }
    }

    fun toggleWishlist() {
        _uiState.value.appInfo?.let { app ->
            viewModelScope.launch {
                toggleWishlistUseCase(app.id)
            }
        }
    }

    fun onInstallClick() {
        if (_uiState.value.installState is InstallState.Installing) {
            installJob?.cancel()
            installJob = null
            _uiState.value = _uiState.value.copy(installState = InstallState.NotInstalled)
        } else {
            installJob = viewModelScope.launch {
                emulateInstall()
            }
        }
    }

    private suspend fun emulateInstall() {
        try {
            for (progress in 0..100 step 5) {
                delay(150)
                _uiState.value = _uiState.value.copy(installState = InstallState.Installing(progress))
            }
            _uiState.value = _uiState.value.copy(installState = InstallState.Installed)
        } catch (e: Exception) {
            // Отменено
        }
    }
}