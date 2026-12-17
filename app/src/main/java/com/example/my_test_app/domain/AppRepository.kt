package com.example.my_test_app.domain

import kotlinx.coroutines.flow.Flow

interface AppRepository {
    suspend fun getApps(): List<AppInfo>
    suspend fun getShowcaseApps(): List<AppInfo>
    suspend fun getAppDetails(id: String): AppInfo

    // Методы для Wishlist
    fun observeAppDetails(id: String): Flow<AppInfo>
    suspend fun toggleWishlist(id: String)
}