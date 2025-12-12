package io.github.h2kb.broken_link.mapper

import com.fasterxml.jackson.databind.ObjectMapper
import io.github.h2kb.broken_link.model.article.Article
import org.springframework.stereotype.Component

@Component
class ArticleMapper(
    private val objectMapper: ObjectMapper
) {
    fun mapToArticle(json: String): Article {
        return objectMapper.readValue(json, Article::class.java)
    }
}