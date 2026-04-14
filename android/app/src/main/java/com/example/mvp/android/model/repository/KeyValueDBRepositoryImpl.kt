package com.example.mvp.android.model.repository

import android.content.Context
import com.example.mvp.android.model.database.KeyValueDB
import com.example.mvp.android.model.model.CredentialUser
import javax.inject.Singleton

@Singleton
class KeyValueDBRepositoryImpl: KeyValueDBRepository {
    override
    fun getUserCredentials(context: Context): CredentialUser {
        // Getting user credentials from KeyValueDB
        val email = KeyValueDB.getUserEmail(context)
        val id = KeyValueDB.getUserId(context)
        val token = KeyValueDB.getUserToken(context)

        return CredentialUser(
           email ?: "",
            id ?: "",
            token ?: ""
        )
    }

    override
    fun saveUserCredentials(context: Context, credential: CredentialUser) {
        // Saving user credentials to SharedPreferences
        KeyValueDB.putUserEmail(context, credential.email)
        KeyValueDB.putUserID(context, credential.id)
        KeyValueDB.putUserToken(context, credential.token)
    }
}