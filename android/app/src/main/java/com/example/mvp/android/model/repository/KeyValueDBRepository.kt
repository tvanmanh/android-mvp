package com.example.mvp.android.model.repository

import android.content.Context
import com.example.mvp.android.model.database.KeyValueDB
import com.example.mvp.android.model.model.CredentialUser

interface KeyValueDBRepository {
    fun getUserCredentials(context: Context): CredentialUser
    fun saveUserCredentials(context: Context, credential: CredentialUser)
}