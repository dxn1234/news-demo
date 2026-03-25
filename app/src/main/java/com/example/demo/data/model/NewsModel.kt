package com.example.demo.data.model


data class NewsResponse(
    val items: List<NewsItem>
)

data class NewsItem(
    val document_id: String,
    val title: String,
    val description: String,
    val published_date: String,
    val avatar: Avatar?
)

data class Avatar(
    val href: String
)