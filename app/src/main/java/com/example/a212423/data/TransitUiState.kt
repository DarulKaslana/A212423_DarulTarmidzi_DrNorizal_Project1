package com.example.a212423.data

/**
 * Data model for an individual added/booked transit pass item.
 */
data class TransitPassItem(
    val ticketId: String,
    val passengerName: String,
    val origin: String,
    val destination: String,
    val distanceKm: Double,
    val discountPercent: Double,
    val transportType: String,
    val totalFare: Double,
    val co2SavedKg: Double,
    val bookingTimestamp: String
)

/**
 * Project 1 UI State Model (Managed in-memory via ViewModel)
 * Strictly follows Project 1 guidelines (No Room / Cloud services)
 */
data class TransitUiState(
    val passengerName: String = "A212423 Student",
    val origin: String = "Kolej Pendeta Za'ba",
    val destination: String = "FST Block A",
    val distanceInput: String = "2.5",
    val discountInput: String = "10",
    val roundUpFare: Boolean = false,
    val selectedTransportType: String = "Bas UKM - T01 Blue Line",
    val baseFare: Double = 2.00,
    val discountAmount: Double = 0.20,
    val totalFare: Double = 1.80,
    val co2SavedKg: Double = 1.20,
    val greenPoints: Int = 120,
    val bookedPassesList: List<TransitPassItem> = listOf(
        TransitPassItem(
            ticketId = "UKM-SDG-1024",
            passengerName = "A212423 Student",
            origin = "Kolej Keris Mas",
            destination = "PUSANIKA Hub",
            distanceKm = 1.8,
            discountPercent = 10.0,
            transportType = "Bas UKM - T01 Blue Line",
            totalFare = 1.30,
            co2SavedKg = 0.86,
            bookingTimestamp = "Today, 08:30 AM"
        )
    )
)
