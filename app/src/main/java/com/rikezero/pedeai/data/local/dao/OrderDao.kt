package com.rikezero.pedeai.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.rikezero.pedeai.data.local.entity.OrderEntity
import com.rikezero.pedeai.data.local.entity.OrderItemEntity
import com.rikezero.pedeai.data.local.entity.OrderWithItems
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {

    @Insert
    suspend fun insertOrder(order: OrderEntity): Long

    @Insert
    suspend fun insertItems(items: List<OrderItemEntity>)

    @Transaction
    suspend fun insertOrderWithItems(order: OrderEntity, items: List<OrderItemEntity>) {
        val orderId = insertOrder(order)
        insertItems(items.map { it.copy(orderId = orderId) })
    }

    @Transaction
    @Query("SELECT * FROM orders ORDER BY id DESC")
    fun observeOrdersWithItems(): Flow<List<OrderWithItems>>
}
