package com.example.mvp.android.model.repository

import com.example.mvp.android.app.utils.JsonUtils
import com.example.mvp.android.model.services.rest.model.request.LoginRequest
import com.example.mvp.android.model.services.rest.model.request.SignUpRequest
import com.example.mvp.android.model.services.rest.model.response.LoginResponse
import com.example.mvp.android.model.services.rest.task.LoginRESTTask
import com.example.mvp.android.model.services.rest.task.SignUpRESTTask
import io.reactivex.Observable
import io.reactivex.disposables.Disposable
import javax.inject.Singleton

@Singleton
class AuthRepositoryImpl: AuthRepository {
    override fun login(
        loginRequest: LoginRequest,
        onSuccess: (LoginResponse) -> Unit,
        onError: (Throwable) -> Unit
    ): Disposable? {
       return LoginRESTTask(loginRequest).run()?.subscribe({ response ->
           val loginResponse = JsonUtils.fromJson(
               response,
               LoginResponse::class.java
           )
           onSuccess(loginResponse)
       }, { error ->
           onError(error)
       })
    }

    override fun signUp(
        signUpRequest: SignUpRequest,
        onSuccess: () -> Unit,
        onError: (Throwable) -> Unit
    ): Disposable? {
        return SignUpRESTTask(signUpRequest).run()?.subscribe({
            onSuccess()
        }, { error ->
            onError(error)
        })
    }

}