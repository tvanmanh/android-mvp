package com.example.mvp.android.model.dagger

import com.example.mvp.android.model.repository.AuthRepository
import com.example.mvp.android.model.repository.AuthRepositoryImpl
import com.example.mvp.android.model.repository.KeyValueDBRepository
import com.example.mvp.android.model.repository.KeyValueDBRepositoryImpl
import com.example.mvp.android.presentation.activity.auth.signIn.SignInAbstraction
import com.example.mvp.android.presentation.activity.auth.signIn.SignInPresenter
import com.example.mvp.android.presentation.activity.auth.signUp.SignUpAbstraction
import com.example.mvp.android.presentation.activity.auth.signUp.SignUpPresenter
import dagger.Module
import dagger.Provides

@Module
class AuthModule {
    @Provides
    fun provideSignInPresenter(
        view: SignInAbstraction.View,
        keyValueRepository: KeyValueDBRepository,
        authRepository: AuthRepository
    ): SignInPresenter {
        return SignInPresenter(view, keyValueRepository, authRepository)
    }

    @Provides
    fun provideSignUpPresenter(
        view: SignUpAbstraction.View,
        authRepository: AuthRepository
    ): SignUpPresenter {
        return SignUpPresenter(view, authRepository)
    }
}