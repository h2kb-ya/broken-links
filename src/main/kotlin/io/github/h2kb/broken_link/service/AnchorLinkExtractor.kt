package io.github.h2kb.broken_link.service

import io.github.h2kb.broken_link.model.article.Article
import io.github.h2kb.broken_link.model.LinkData
import org.jsoup.Jsoup
import org.springframework.stereotype.Component

@Component
class AnchorLinkExtractor : LinkExtractor {
    companion object {
        private const val HREF = "href"
        private const val NAME_ATTRIBUTE = "data-user-text"
    }

    override fun extract(element: Article.ArticleElement): List<LinkData> {
        return extractAnchorLinks(element.value)
    }

    private fun extractAnchorLinks(html: String): List<LinkData> {
        val document = Jsoup.parse(html)
        val anchorElements = document.select("a[${HREF}]")

        return anchorElements.map { anchor ->
            val url = anchor.attr(HREF)
            val title = anchor.attr(NAME_ATTRIBUTE)
            LinkData(url, title)
        }
    }
}