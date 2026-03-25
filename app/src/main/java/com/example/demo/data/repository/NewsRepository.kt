package com.example.demo.data.repository

import com.example.demo.data.remote.ApiClient

class NewsRepository {

    suspend fun getNews() = ApiClient.api.getNews()
}