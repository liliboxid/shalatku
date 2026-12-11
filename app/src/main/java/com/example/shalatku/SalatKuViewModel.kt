package com.example.shalatku

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.shalatku.data.PrayerRepository
import java.io.IOException

import kotlinx.coroutines.Job
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class SalatKuViewModel(
    private val repository: PrayerRepository = PrayerRepository()
) : ViewModel() {

    // UI State
    private val _uiState = MutableStateFlow(SalatKuUiState())

    val uiState: StateFlow<SalatKuUiState> =
        _uiState.asStateFlow()

    // Job untuk mengatur proses loading
    private var loadJob: Job? = null

    // =====================================
    // ASYNCHRONOUS LOADING
    // =====================================

    fun loadPrayers(shouldFail: Boolean = false) {

        // Membatalkan loading sebelumnya
        loadJob?.cancel()

        loadJob = viewModelScope.launch {

            _uiState.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null
                )
            }

            try {
                coroutineScope {

                    // Mengambil data waktu sholat
                    val prayersDeferred = async {
                        if (shouldFail) {
                            repository.getPrayersWithFailure()
                        } else {
                            repository.getPrayers()
                        }
                    }

                    // Mengambil reminder
                    val reminderDeferred = async {
                        repository.getReminder()
                    }

                    // Menunggu hasil keduanya
                    val prayers = prayersDeferred.await()
                    val reminder = reminderDeferred.await()

                    // Memperbarui UI
                    _uiState.update {
                        it.copy(
                            prayers = prayers,
                            reminder = reminder,
                            isLoading = false,
                            errorMessage = null
                        )
                    }
                }

            } catch (e: IOException) {

                // Menampilkan pesan error
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message
                    )
                }
            }
        }
    }

    // Membatalkan proses loading
    fun cancelLoading() {
        loadJob?.cancel()
        loadJob = null

        _uiState.update {
            it.copy(
                isLoading = false
            )
        }
    }

    // =====================================
    // PRAYER TRACKER
    // =====================================

    fun togglePrayer(name: String) {
        _uiState.update { state ->

            val done = if (name in state.donePrayers) {
                state.donePrayers - name
            } else {
                state.donePrayers + name
            }

            state.copy(
                donePrayers = done
            )
        }
    }

    fun clearPrayers() {
        _uiState.update {
            it.copy(
                donePrayers = emptyList()
            )
        }
    }

    fun selectDay(index: Int) {
        _uiState.update {
            it.copy(
                selectedDay = index
            )
        }
    }

    // =====================================
    // TASBIH
    // =====================================

    fun incrementTasbih() {
        _uiState.update { state ->

            val next = state.tasbihCount + 1

            if (next >= state.roundSize) {
                state.copy(
                    tasbihCount = 0,
                    completedRounds = state.completedRounds + 1
                )
            } else {
                state.copy(
                    tasbihCount = next
                )
            }
        }
    }

    fun resetTasbih() {
        _uiState.update {
            it.copy(
                tasbihCount = 0,
                completedRounds = 0
            )
        }
    }

    fun setRoundSize(size: Int) {

        if (size == 33 || size == 99 || size == 100) {

            _uiState.update {
                it.copy(
                    roundSize = size,
                    tasbihCount = 0
                )
            }
        }
    }
}