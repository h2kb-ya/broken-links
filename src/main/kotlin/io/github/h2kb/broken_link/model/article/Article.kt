package io.github.h2kb.broken_link.model.article

data class Article(
    val id: Long,
    val version: Int,
    val title: String,
    val language: String,

    val elements: List<ArticleElement>
) {
    data class ArticleElement(
        val value: String
    )
}