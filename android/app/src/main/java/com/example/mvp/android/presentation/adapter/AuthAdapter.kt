package com.example.mvp.android.presentation.adapter

import com.example.mvp.android.model.services.rest.model.request.LoginRequest
import com.example.mvp.android.model.services.rest.model.request.SignUpRequest

object AuthAdapter {
    fun toLoginRequest(email: String, password: String): LoginRequest {
        return LoginRequest(
             email,
            password
        )
    }

    fun toSignUpRequest(name: String, email: String, password: String): SignUpRequest {
        return SignUpRequest(
            name,
            email,
            password
        )
    }
}