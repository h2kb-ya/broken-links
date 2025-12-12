package io.github.h2kb.broken_link.service

import io.github.h2kb.broken_link.model.article.Article
import io.github.h2kb.broken_link.model.LinkData

interface LinkExtractor {
    fun extract(element: Article.ArticleElement): List<LinkData>
}