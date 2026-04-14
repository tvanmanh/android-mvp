package com.example.mvp.android.model.repository

import com.example.mvp.android.model.services.rest.model.request.LoginRequest
import com.example.mvp.android.model.services.rest.model.request.SignUpRequest
import com.example.mvp.android.model.services.rest.model.response.LoginResponse
import io.reactivex.disposables.Disposable

interface AuthRepository {
    fun login(loginRequest: LoginRequest, onSuccess: (LoginResponse) -> Unit, onError: (Throwable) -> Unit): Disposable?
    fun signUp(signUpRequest: SignUpRequest, onSuccess: () -> Unit, onError: (Throwable) -> Unit): Disposable?
}