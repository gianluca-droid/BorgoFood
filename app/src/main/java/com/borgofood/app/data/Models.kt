package com.borgofood.app.data

data class Borgo(
    val id: String,
    val name: String,
    val region: String,
    val description: String,
    val specialties: List<String>
)

data class Restaurant(
    val id: String,
    val borgoId: String,
    val name: String,
    val cuisine: String,
    val priceRange: String,
    val rating: Double,
    val distance: String,
    val description: String,
    val tags: List<String>,
    val menu: List<MenuItem>
)

data class MenuItem(
    val name: String,
    val description: String,
    val price: String,
    val dietaryTags: List<String>
)
