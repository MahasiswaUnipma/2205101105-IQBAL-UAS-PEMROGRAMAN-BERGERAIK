package com.example.sewamotor.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [RiwayatSewa::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun riwayatSewaDao(): RiwayatSewaDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "sewa_ps_db"
                )
                    .fallbackToDestructiveMigration() // 🔥 INI PENTING
                    .build()

                INSTANCE = instance
                instance
            }
        }
    }
}
