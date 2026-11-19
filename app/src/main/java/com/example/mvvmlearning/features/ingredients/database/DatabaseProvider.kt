package com.example.mvvmlearning.features.ingredients.database

import android.content.Context
import androidx.room.Room
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

object DatabaseProvider {//object creates one shared provider.
    private var database: IngredientsDatabase? = null
    private val migration1To2 = object : Migration(1, 2) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                "ALTER TABLE ingredients " +
                        "ADD COLUMN isBought INTEGER NOT NULL DEFAULT 0"
            )
        }
    }
    @Synchronized//- prevents simultaneous calls from creating multiple instances.
    fun getDatabase(context: Context): IngredientsDatabase {
        return database ?: Room.databaseBuilder(//returns the existing database or builds it on the first call
            context.applicationContext,//gives Room an app-wide context.
            IngredientsDatabase::class.java,
            "ingredients.db",//is the database filename on the device.
        ).addMigrations(migration1To2)
            .build().also {
            database = it
        }
    }
}