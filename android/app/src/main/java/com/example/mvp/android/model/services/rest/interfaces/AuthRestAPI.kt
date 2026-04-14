package com.example.mvp.android.model.services.rest.interfaces

import com.example.mvp.android.model.services.rest.model.request.LoginRequest
import com.example.mvp.android.model.services.rest.model.request.SignUpRequest
import io.reactivex.Completable
import io.reactivex.Single
import retrofit2.http.Body
import retrofit2.http.POST

interface AuthRestAPI {
    @POST("auth/signin")
    fun login(@Body loginRequest: LoginRequest): Single<Any>?
    @POST("auth/signup")
    fun signUp(@Body signUpRequest: SignUpRequest): Completable?
}