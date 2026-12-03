package com.example.my_test_app.domain.usecase

import com.example.my_test_app.domain.AppRepository
import javax.inject.Inject

class ToggleWishlistUseCase @Inject constructor(
    private val repository: AppRepository
) {
    suspend operator fun invoke(id: String) {
        repository.toggleWishlist(id)
    }
}