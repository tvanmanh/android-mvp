package com.example.mvp.android.model.services.rest.task

import com.example.mvp.android.model.services.rest.interfaces.AuthRestAPI
import com.example.mvp.android.model.services.rest.model.request.LoginRequest
import io.reactivex.Single
import retrofit2.Retrofit

class LoginRESTTask(private val loginRequest: LoginRequest): BaseRestSingle() {
    override fun getAPI(retrofit: Retrofit?): Single<Any>? {
        return retrofit?.create(AuthRestAPI::class.java)?.login(loginRequest)
    }
}