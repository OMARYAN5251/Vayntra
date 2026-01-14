package com.example.vayntra.dashboard.owner.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [OwnerEntity::class],
    version = 1,
    exportSchema = false
)
abstract class OwnerDatabase : RoomDatabase() {

    abstract fun ownerDao(): OwnerDao

    companion object {
        @Volatile private var INSTANCE: OwnerDatabase? = null

        fun get(context: Context): OwnerDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    OwnerDatabase::class.java,
                    "owner_db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
