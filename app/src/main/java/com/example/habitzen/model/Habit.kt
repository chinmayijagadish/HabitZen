package com.example.habitzen.model

data class Habit(
    val name: String,
    val category: String,
    var isFavorite: Boolean = false,
    var isExpanded: Boolean = false
)