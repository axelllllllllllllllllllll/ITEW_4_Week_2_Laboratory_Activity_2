package com.example.studentrecords.util

// Returns an error message, or null when the input is valid.
fun validateStudent(name: String, course: String, yearText: String): String? {
    if (name.isBlank()) return "Name cannot be blank"
    if (course.isBlank()) return "Course cannot be blank"
    val year = yearText.trim().toIntOrNull()
        ?: return "Year level must be a number"
    if (year !in 1..5) return "Year level must be from 1 to 5"
    return null
}