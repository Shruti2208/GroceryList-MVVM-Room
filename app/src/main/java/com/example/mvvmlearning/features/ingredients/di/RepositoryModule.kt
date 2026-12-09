package com.example.mvvmlearning.features.ingredients.di

import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepository
import com.example.mvvmlearning.features.ingredients.repository.IngredientsRepositoryImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    // Hilt uses the implementation's @Inject constructor to supply the interface.
    @Binds
    abstract fun bindIngredientsRepository(
        implementation: IngredientsRepositoryImpl,
    ): IngredientsRepository
}
