package com.example.mvp.android.model.dagger

import com.example.mvp.android.presentation.activity.auth.signUp.SignUpAbstraction
import com.example.mvp.android.presentation.activity.auth.signUp.SignUpActivity
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [AuthModule::class, PresenterModule::class, RepositoryModule::class])
interface SignUpComponent {
    @Component.Builder
    interface Builder {
        @BindsInstance
        fun view(view: SignUpAbstraction.View): Builder

        fun build(): SignUpComponent
    }
    fun inject(activity: SignUpActivity)
}