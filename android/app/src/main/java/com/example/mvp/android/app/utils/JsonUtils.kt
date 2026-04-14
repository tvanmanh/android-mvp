package com.example.mvp.android.app.utils

import com.google.gson.Gson

object JsonUtils {
    fun <T> fromJson(t: Any, clazz: Class<T>) : T {
        val gson = Gson().toJson(t)
        return Gson().fromJson(gson, clazz) as T
    }

    fun toJson(t: Any): String? {
        return Gson().toJson(t)
    }
}