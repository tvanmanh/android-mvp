package com.example.mvp.android.model.services.rest.task

import com.example.mvp.android.model.services.rest.interfaces.AuthRestAPI
import com.example.mvp.android.model.services.rest.model.request.SignUpRequest

class SignUpRESTTask(private val signUpRequest: SignUpRequest): BaseRestCompletable() {
    override fun getAPI(retrofit: retrofit2.Retrofit?): io.reactivex.Completable? {
        return retrofit?.create(AuthRestAPI::class.java)?.signUp(signUpRequest)
    }
}