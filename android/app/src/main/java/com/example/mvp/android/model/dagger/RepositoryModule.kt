package com.example.mvp.android.model.dagger

import com.example.mvp.android.model.repository.AuthRepository
import com.example.mvp.android.model.repository.AuthRepositoryImpl
import com.example.mvp.android.model.repository.KeyValueDBRepository
import com.example.mvp.android.model.repository.KeyValueDBRepositoryImpl
import dagger.Module
import dagger.Provides

@Module
class RepositoryModule {
    @Provides
    fun provideKeyValueRepository(
    ): KeyValueDBRepository {
        return KeyValueDBRepositoryImpl()
    }

    @Provides
    fun provideAuthRepository(
    ): AuthRepository {
        return AuthRepositoryImpl()
    }
}