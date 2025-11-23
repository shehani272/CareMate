package com.example.caremate.models

/**
 * Represents a Caregiver entity in the application.
 *
 * @property id Unique identifier for the caregiver (e.g., Firebase UID).
 * @property name The full name of the caregiver.
 * @property experienceYears Number of years of professional experience.
 * @property specialties A list of care specializations (e.g., 'Dementia', 'Post-Op').
 * @property hourlyRate The caregiver's hourly rate in a specific currency unit (using Double for decimal precision).
 * @property rating Average rating score (0.0 to 5.0).
 * @property availableDays Set of days the caregiver is available (e.g., "Mon", "Tue").
 * @property dailyHours String defining the daily working hours (e.g., "9:00 AM - 5:00 PM").
 */
data class Caregiver(
    val id: String,
    val name: String,
    // FIX: Renamed for consistency with docs
    val hourlyRate: Double,
    // FIX: Changed to a more descriptive name and type
    val experienceYears: Int,
    // FIX: Changed to a List for better data structure
    val specialties: List<String>,
    // FIX: Added from docs
    val rating: Double,
    // FIX: Added from docs
    val availableDays: Set<String>,
    // FIX: Added from docs
    val dailyHours: String,
    // NOTE: 'reviews' could be its own data class or fetched separately.
    // Kept 'skills' as 'specialties' is more structured.
)
