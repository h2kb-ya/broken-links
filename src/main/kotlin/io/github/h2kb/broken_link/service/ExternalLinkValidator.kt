package io.github.h2kb.broken_link.service

import io.github.h2kb.broken_link.model.LinkCheckResult
import io.github.h2kb.broken_link.model.LinkData
import org.slf4j.LoggerFactory
import org.springframework.http.HttpHeaders
import org.springframework.http.HttpStatusCode
import org.springframework.stereotype.Component
import org.springframework.web.client.RestClient
import java.net.URI

@Component

class ExternalLinkValidator(
    val restClient: RestClient
) {
    private val log = LoggerFactory.getLogger(ExternalLinkValidator::class.java)

    companion object {
        private const val USER_AGENT =
            "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/122.0.0.0 Safari/537.36"
    }

    fun validate(link: LinkData): LinkCheckResult {
        val statusCode = callApi(link)

        return statusCode
            .takeIf { it.is2xxSuccessful || it.is3xxRedirection }
            ?.let { LinkCheckResult(link, false) }
            ?: LinkCheckResult(link, true)
    }

    fun callApi(link: LinkData): HttpStatusCode {
        val uri = try {
            URI.create(link.url)
        } catch (e: Exception) {
            log.warn("Link is not valid URI: ${link.url}", e)
            return HttpStatusCode.valueOf(500)
        }

        return restClient.head()
            .uri(uri)
            .header(HttpHeaders.USER_AGENT, USER_AGENT)
            .exchange { req, res ->
                res.statusCode
            }
    }

}