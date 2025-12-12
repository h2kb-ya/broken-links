package io.github.h2kb.broken_link.service

import io.github.h2kb.broken_link.mapper.ArticleMapper
import io.github.h2kb.broken_link.model.LinkCheckResult
import io.github.h2kb.broken_link.model.article.Article
import org.springframework.stereotype.Service

@Service
class ArticleFetcherService(
    articleMapper: ArticleMapper,
    articleLinkExtractionService: ArticleLinkExtractionService,
    private val externalLinkValidator: ExternalLinkValidator
) {
    private val articleJson: String = getJson()
    private val firstArticle: Article = articleMapper.mapToArticle(articleJson)
    private val links = articleLinkExtractionService.extractLinks(firstArticle)

    fun checkAllLinks(): List<LinkCheckResult> {
        return links.map { externalLinkValidator.validate(it) }
    }

    val result = checkAllLinks()

    init {
        result.forEach { res ->
            println("link: ${res.link}, isBroken: ${res.isBroken}")
        }
    }


    private fun getJson(): String {
        return """
            {
              "id": 1,
              "version": 2,
              "title": "Статья с множеством ссылок",
              "language": "ru",
              "elements": [
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/404\" data-user-text=\"Ссылка на несуществующую страницу\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/500\" data-user-text=\"Ссылка на ошибку сервера\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/403\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/502\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/503\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/504\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/400\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/401\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/405\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/418\" data-user-text=\"Ссылка на ошибку\"></a>" },
                { "value": "<a href=\"http://httpbin.org/status/200\" data-user-text=\"Ссылка на рабочий ресурс\"></a>" }
              ]
            }
        """.trimIndent()
    }
}
