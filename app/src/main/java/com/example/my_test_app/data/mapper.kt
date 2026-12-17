package com.example.my_test_app.data.mapper

import com.example.my_test_app.data.dto.CatalogDto
import com.example.my_test_app.data.local.entity.AppEntity
import com.example.my_test_app.domain.AppInfo
import javax.inject.Inject

class AppMapper @Inject constructor() {
    fun toDomain(dto: CatalogDto): AppInfo {
        return AppInfo(
            id = dto.id,
            name = dto.name,
            description = dto.description,
            category = dto.category,
            iconUrl = dto.iconUrl
        )
    }

    fun toDomain(entity: AppEntity): AppInfo {
        return AppInfo(
            id = entity.id,
            name = entity.name,
            description = entity.description,
            category = entity.category,
            iconUrl = entity.iconUrl,
            isInWishlist = entity.isInWishlist
        )
    }

    fun toEntity(domain: AppInfo): AppEntity {
        return AppEntity(
            id = domain.id,
            name = domain.name,
            description = domain.description,
            category = domain.category,
            iconUrl = domain.iconUrl,
            isInWishlist = domain.isInWishlist
        )
    }
}