package com.example.movesmart.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [CachedRouteEntity::class, CachedSegmentEntity::class],
    version = 1,
    exportSchema = false
)
abstract class MoveSmartDatabase : RoomDatabase() {
    abstract fun routeDao(): RouteDao

    companion object {
        @Volatile
        private var INSTANCE: MoveSmartDatabase? = null

        fun getInstance(context: Context): MoveSmartDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    MoveSmartDatabase::class.java,
                    "movesmart.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}