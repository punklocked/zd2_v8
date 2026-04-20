package com.example.zd2_1_v8_nabrodov.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface OrderDao {
    @Query("SELECT * FROM orders ORDER BY id DESC")
    fun getAllOrders(): LiveData<List<OrderEntity>>

    @Insert
    fun insert(order: OrderEntity)

    @Delete
    fun delete(order: OrderEntity)

    @Query("DELETE FROM orders")
    fun deleteAll()
}
