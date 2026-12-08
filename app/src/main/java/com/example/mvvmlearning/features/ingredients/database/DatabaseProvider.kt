package com.example.mvvmlearning.features.ingredients.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.mvvmlearning.features.ingredients.model.ShoppingList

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

    private val migration2To3 = object : Migration(2, 3) {
        override fun migrate(db: SupportSQLiteDatabase) {
            db.execSQL(
                """
                CREATE TABLE shopping_lists (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    name TEXT NOT NULL
                )
                """.trimIndent()
            )
            insertDefaultShoppingList(db)

            db.execSQL(
                """
                CREATE TABLE ingredients_new (
                    id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                    name TEXT NOT NULL,
                    isBought INTEGER NOT NULL DEFAULT 0,
                    listId INTEGER NOT NULL,
                    FOREIGN KEY (listId) REFERENCES shopping_lists(id)
                )
                """.trimIndent()
            )
            db.execSQL(
                """
                INSERT INTO ingredients_new (id, name, isBought, listId)
                SELECT id, name, isBought, ? FROM ingredients
                """.trimIndent(),
                arrayOf<Any>(ShoppingList.DEFAULT_ID),
            )
            db.execSQL("DROP TABLE ingredients")
            db.execSQL("ALTER TABLE ingredients_new RENAME TO ingredients")
            db.execSQL("CREATE INDEX index_ingredients_listId ON ingredients (listId)")
        }
    }

    private val seedDefaultList = object : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            insertDefaultShoppingList(db)
        }
    }

    private fun insertDefaultShoppingList(db: SupportSQLiteDatabase) {
        db.execSQL(
            "INSERT INTO shopping_lists (id, name) VALUES (?, ?)",
            arrayOf<Any>(ShoppingList.DEFAULT_ID, "My Groceries"),
        )
    }

    @Synchronized//- prevents simultaneous calls from creating multiple instances.
    fun getDatabase(context: Context): IngredientsDatabase {
        return database ?: Room.databaseBuilder(//returns the existing database or builds it on the first call
            context.applicationContext,//gives Room an app-wide context.
            IngredientsDatabase::class.java,
            "ingredients.db",//is the database filename on the device.
        ).addMigrations(migration1To2, migration2To3)
            .addCallback(seedDefaultList)
            .build().also {
            database = it
        }
    }
}
