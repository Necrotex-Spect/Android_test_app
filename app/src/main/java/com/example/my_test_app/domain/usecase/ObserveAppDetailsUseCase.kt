package com.example.my_test_app.domain.usecase

import com.example.my_test_app.domain.AppInfo
import com.example.my_test_app.domain.AppRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveAppDetailsUseCase @Inject constructor(
    private val repository: AppRepository
) {
    operator fun invoke(id: String): Flow<AppInfo> {
        return repository.observeAppDetails(id)
    }
}