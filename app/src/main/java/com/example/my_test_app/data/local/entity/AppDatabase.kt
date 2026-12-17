package com.example.my_test_app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.my_test_app.data.local.dao.AppDetailsDao
import com.example.my_test_app.data.local.entity.AppEntity

@Database(entities = [AppEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDetailsDao(): AppDetailsDao
}