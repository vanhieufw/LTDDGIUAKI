package com.example.ltddgiuaki.data.model

data class User(
    val uid: String = "",
    val username: String = "",
    val email: String = "",
    val role: String = "user",      // "admin" hoặc "user"
    val imageUrl: String = ""
)