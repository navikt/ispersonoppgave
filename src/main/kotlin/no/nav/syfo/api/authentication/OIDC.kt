package no.nav.syfo.api.authentication

import io.ktor.client.call.*
import io.ktor.client.request.*
import kotlinx.coroutines.runBlocking
import no.nav.syfo.infrastructure.clients.httpClientProxy

fun getWellKnown(wellKnownUrl: String) = runBlocking {
    httpClientProxy().use { client ->
        client.get(wellKnownUrl).body<WellKnown>()
    }
}

data class WellKnown(
    val authorization_endpoint: String,
    val token_endpoint: String,
    val jwks_uri: String,
    val issuer: String
)
