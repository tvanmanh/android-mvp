package com.example.mvp.android.model.services.rest.model.response

import com.google.gson.annotations.SerializedName

data class LoginResponse(
    @SerializedName("userId")
    val userId: String,
    @SerializedName("token")
    val token : String,
)
