package com.uog.healthyrecipes.data

import android.R
import android.accessibilityservice.GestureDescription

data class recipe (
    val id: Int,
    val title: String,
    val description: String,
    val ingredients: List<String>,
    val ImageResID: Int
)