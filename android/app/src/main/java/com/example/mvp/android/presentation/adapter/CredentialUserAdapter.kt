package com.example.mvp.android.presentation.adapter

import com.example.mvp.android.model.model.CredentialUser

object CredentialUserAdapter {
    fun toCredentialUser(email: String, id: String, token: String): CredentialUser {
        return CredentialUser(
            email = email,
            id = id,
            token = token
        )
    }
}
