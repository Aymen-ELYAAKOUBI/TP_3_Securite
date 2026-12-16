package com.example.tp3_scurit.network

import com.example.tp3_scurit.model.Post
import com.example.tp3_scurit.model.PostRequest
import com.example.tp3_scurit.model.User
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ApiService {
    @GET("users")
    suspend fun getUsers(): List<User>

    @POST("posts")
    suspend fun createPost(@Body post: PostRequest): Response<Post>

    @GET("posts")
    suspend fun getPosts(): List<Post>

    @DELETE("posts/{id}")
    suspend fun deletePost(@Path("id") id: Int): Response<Unit>
}
