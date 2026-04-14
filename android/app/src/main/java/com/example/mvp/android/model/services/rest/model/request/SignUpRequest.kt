package com.example.mvp.android.model.services.rest.model.request

import com.google.gson.annotations.SerializedName

data class SignUpRequest(
    @SerializedName("name")
    val userName: String,
    @SerializedName("email")
    val userEmail: String,
    @SerializedName("password")
    val userPassword: String
)
