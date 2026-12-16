package com.example.tp3_scurit.model

data class Post(
    val id: Int,
    val userId: Int,
    val title: String,
    val body: String
)

data class PostRequest(
    val userId: Int,
    val title: String,
    val body: String
)
