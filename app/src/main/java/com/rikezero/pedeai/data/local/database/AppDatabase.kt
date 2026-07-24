package com.rikezero.pedeai.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.rikezero.pedeai.data.local.Converters
import com.rikezero.pedeai.data.local.dao.OrderDao
import com.rikezero.pedeai.data.local.entity.OrderEntity
import com.rikezero.pedeai.data.local.entity.OrderItemEntity

@Database(entities = [OrderEntity::class, OrderItemEntity::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun orderDao(): OrderDao
}
