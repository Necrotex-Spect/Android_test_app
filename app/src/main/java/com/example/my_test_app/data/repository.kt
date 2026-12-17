package com.example.my_test_app.data

import com.example.my_test_app.data.api.AppApi
import com.example.my_test_app.data.local.dao.AppDetailsDao
import com.example.my_test_app.data.mapper.AppMapper
import com.example.my_test_app.domain.AppInfo
import com.example.my_test_app.domain.AppRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class AppRepositoryImpl @Inject constructor(
    private val api: AppApi,
    private val mapper: AppMapper,
    private val appDetailsDao: AppDetailsDao
) : AppRepository {

    override suspend fun getApps(): List<AppInfo> {
        val catalog = api.getCatalog()
        return catalog.map { mapper.toDomain(it) }
    }

    override suspend fun getShowcaseApps(): List<AppInfo> {
        val catalog = api.getCatalog()
        return catalog.take(9).map { mapper.toDomain(it) }
    }

    override suspend fun getAppDetails(id: String): AppInfo {
        val details = api.getAppDetails(id)
        val domain = mapper.toDomain(details)
        // Сохраняем в БД, чтобы работал observe
        appDetailsDao.insertAppDetails(mapper.toEntity(domain))
        return domain
    }

    override fun observeAppDetails(id: String): Flow<AppInfo> {
        return appDetailsDao.getAppDetails(id)
            .map { entity -> mapper.toDomain(entity!!) }
    }

    override suspend fun toggleWishlist(id: String) {
        val currentEntity = appDetailsDao.getAppDetails(id).first()
        currentEntity?.let {
            appDetailsDao.updateWishlistStatus(id, !it.isInWishlist)
        }
    }
}