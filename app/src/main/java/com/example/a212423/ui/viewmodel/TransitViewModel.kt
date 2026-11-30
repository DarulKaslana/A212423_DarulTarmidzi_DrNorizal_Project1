package com.example.a212423.ui.viewmodel

import androidx.lifecycle.ViewModel
import com.example.a212423.data.TransitPassItem
import com.example.a212423.data.TransitUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlin.math.ceil

/**
 * Project 1 ViewModel
 * Manages shared UI state across all 5 screens in-memory without Room or Cloud dependencies
 */
class TransitViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(TransitUiState())
    val uiState: StateFlow<TransitUiState> = _uiState.asStateFlow()

    fun updatePassengerName(name: String) {
        _uiState.update { currentState ->
            currentState.copy(passengerName = name)
        }
    }

    fun updateOrigin(origin: String) {
        _uiState.update { currentState ->
            currentState.copy(origin = origin)
        }
    }

    fun updateDestination(destination: String) {
        _uiState.update { currentState ->
            currentState.copy(destination = destination)
        }
    }

    fun updateDistance(distanceStr: String) {
        _uiState.update { currentState ->
            val newState = currentState.copy(distanceInput = distanceStr)
            recalculateFareAndCo2(newState)
        }
    }

    fun updateDiscount(discountStr: String) {
        _uiState.update { currentState ->
            val newState = currentState.copy(discountInput = discountStr)
            recalculateFareAndCo2(newState)
        }
    }

    fun updateRoundUp(roundUp: Boolean) {
        _uiState.update { currentState ->
            val newState = currentState.copy(roundUpFare = roundUp)
            recalculateFareAndCo2(newState)
        }
    }

    fun updateTransportType(type: String) {
        _uiState.update { currentState ->
            currentState.copy(selectedTransportType = type)
        }
    }

    private fun recalculateFareAndCo2(state: TransitUiState): TransitUiState {
        val distance = state.distanceInput.toDoubleOrNull() ?: 0.0
        val discountPercent = state.discountInput.toDoubleOrNull() ?: 0.0
        val baseFare = distance * 0.80
        val discountAmount = baseFare * (discountPercent / 100.0)
        val rawFare = (baseFare - discountAmount).coerceAtLeast(0.0)
        val totalFare = if (state.roundUpFare) ceil(rawFare) else rawFare
        val co2Saved = distance * 0.48 // ~0.48 kg CO2 saved per km by choosing public bus over private car
        val points = (distance * 10).toInt()

        return state.copy(
            baseFare = baseFare,
            discountAmount = discountAmount,
            totalFare = totalFare,
            co2SavedKg = co2Saved,
            greenPoints = points
        )
    }

    /**
     * Adds a new booked transit pass item to the ViewModel shared state list
     * Satisfies Project 1 requirement: Users must be able to ADD an item and see it displayed on another screen
     */
    fun addPassToSummaryList() {
        _uiState.update { currentState ->
            val randomId = (1000..9999).random()
            val distance = currentState.distanceInput.toDoubleOrNull() ?: 0.0
            val newPass = TransitPassItem(
                ticketId = "UKM-SDG-$randomId",
                passengerName = currentState.passengerName,
                origin = currentState.origin,
                destination = currentState.destination,
                distanceKm = distance,
                discountPercent = currentState.discountInput.toDoubleOrNull() ?: 0.0,
                transportType = currentState.selectedTransportType,
                totalFare = currentState.totalFare,
                co2SavedKg = distance * 0.48,
                bookingTimestamp = "Just Now"
            )
            currentState.copy(
                bookedPassesList = listOf(newPass) + currentState.bookedPassesList
            )
        }
    }

    /**
     * Removes a booked pass item from the ViewModel shared state list
     */
    fun removePassFromSummaryList(pass: TransitPassItem) {
        _uiState.update { currentState ->
            currentState.copy(
                bookedPassesList = currentState.bookedPassesList - pass
            )
        }
    }
}
