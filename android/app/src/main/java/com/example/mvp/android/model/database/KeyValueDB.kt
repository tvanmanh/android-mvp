package com.example.mvp.android.model.database

import android.content.Context
import android.content.SharedPreferences

object KeyValueDB {
    private const val PREF_NAME = "prefs-mvp"
    private const val USER_EMAIL = "user_email"
    private const val USER_ID = "user_id"
    private const val USER_TOKEN = "user_token"

    private fun getPrefs(context: Context): SharedPreferences {
        return context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }

    fun putUserEmail(context: Context, email: String) {
        val editor = getPrefs(context).edit()
        editor.putString(USER_EMAIL, email)
        editor.apply()
    }

    fun getUserEmail(context: Context): String? {
        return getPrefs(context).getString(USER_EMAIL, "")
    }

    fun putUserID(context: Context, id: String) {
        val editor = getPrefs(context).edit()
        editor.putString(USER_ID, id)
        editor.apply()
    }

    fun getUserId(context: Context): String? {
        return getPrefs(context).getString(USER_ID, "")
    }

    fun putUserToken(context: Context, token: String) {
        val editor = getPrefs(context).edit()
        editor.putString(USER_TOKEN, token)
        editor.apply()
    }

    fun getUserToken(context: Context): String? {
        return getPrefs(context).getString(USER_TOKEN, "")
    }
}