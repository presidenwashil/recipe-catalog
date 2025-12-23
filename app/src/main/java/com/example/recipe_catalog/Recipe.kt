package com.example.recipe_catalog

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Recipe(
    val name: String,
    val description: String,
    val photo: String,
    val ingredients: String,
    val steps: String,
) : Parcelable
