package com.example.vayntra.dashboard.owner.db

import androidx.lifecycle.LiveData
import androidx.room.*

@Dao
interface OwnerDao {

    @Query("SELECT * FROM owner_table WHERE ownerId = 1")
    fun observeOwner(): LiveData<OwnerEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOwner(owner: OwnerEntity)

    @Update
    suspend fun updateOwner(owner: OwnerEntity)
}
