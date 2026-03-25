package com.example.demo.data.remote

import com.example.demo.data.model.NewsResponse
import retrofit2.http.GET

interface ApiService {

    @GET("Akaizz/static/master/newsfeed.json")
    suspend fun getNews(): NewsResponse
}