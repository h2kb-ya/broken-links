package io.github.h2kb.broken_link.service

import io.github.h2kb.broken_link.model.article.Article
import io.github.h2kb.broken_link.model.LinkData
import org.springframework.stereotype.Service

@Service
class ArticleLinkExtractionService(
    private val extractors: List<LinkExtractor>
) {
    fun extractLinks(article: Article): List<LinkData> {
        val elements = article.elements

        return elements
            .flatMap { element ->
                extractors.flatMap { extractor ->
                    extractor.extract(element)
                }
            }
    }
}