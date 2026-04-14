package com.example.mvp.android.model.dagger

import com.example.mvp.android.presentation.activity.auth.signIn.SignInAbstraction
import com.example.mvp.android.presentation.activity.auth.signIn.SignInPresenter
import com.example.mvp.android.presentation.activity.auth.signUp.SignUpAbstraction
import com.example.mvp.android.presentation.activity.auth.signUp.SignUpPresenter
import dagger.Binds
import dagger.Module

@Module
interface PresenterModule {
    @Binds
    fun bindSignInPresenter(impl: SignInPresenter): SignInAbstraction.Presenter

    @Binds
    fun bindSignUpPresenter(impl: SignUpPresenter): SignUpAbstraction.Presenter
}