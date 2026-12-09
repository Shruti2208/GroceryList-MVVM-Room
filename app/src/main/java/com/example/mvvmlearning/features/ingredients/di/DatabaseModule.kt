package com.example.mvvmlearning.features.ingredients.di

import android.content.Context
import com.example.mvvmlearning.features.ingredients.database.DatabaseProvider
import com.example.mvvmlearning.features.ingredients.database.IngredientDao
import com.example.mvvmlearning.features.ingredients.database.IngredientsDatabase
import com.example.mvvmlearning.features.ingredients.database.ShoppingListDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides//Use @Provides for objects you get from a factory or a method call.
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): IngredientsDatabase =
        DatabaseProvider.getDatabase(context)

    @Provides
    fun provideShoppingListDao(database: IngredientsDatabase): ShoppingListDao =
        database.shoppingListDao()

    @Provides
    fun provideIngredientDao(database: IngredientsDatabase): IngredientDao =
        database.ingredientDao()
}