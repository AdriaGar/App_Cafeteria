package com.adrig.cafeteria.data.database

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CestaDao {

    @Query("SELECT * FROM Cesta")
    fun getAll(): Flow<List<CestaEntity>>

    @Insert
    suspend fun insert(item: CestaEntity)

    @Update
    suspend fun update(item: CestaEntity)

    @Delete
    suspend fun delete(item: CestaEntity)

    @Query("SELECT * FROM Cesta WHERE productoId = :productoId LIMIT 1")
    suspend fun getItemByProductoId(productoId: Int): CestaEntity?

    @Query("DELETE FROM Cesta")
    suspend fun deleteAll()
}
