package com.example.networkkit.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserInfoDto(
    val id: String? = null,

    @SerialName("fullname")
    val fullName: String,

    @SerialName("username")
    val userName: String,

    @SerialName("phonenumber")
    val phoneNumber: String,

    @SerialName("userpic")
    val userpic: String? = null

)


