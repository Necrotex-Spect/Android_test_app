package com.example.my_test_app.domain

data class AppInfo(
    val id: String,
    val name: String,
    val description: String,
    val category: String,
    val iconUrl: String,
    val isInWishlist: Boolean = false
)