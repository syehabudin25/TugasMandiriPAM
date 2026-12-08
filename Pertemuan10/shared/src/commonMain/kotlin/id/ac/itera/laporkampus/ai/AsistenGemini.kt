package id.ac.itera.laporkampus.ai

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.timeout
import io.ktor.client.request.header
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import kotlinx.serialization.json.Json

const val GEMINI_MODEL = "gemini-3.5-flash-lite"
const val URL_GEMINI =
    "https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent"

private val json = Json { ignoreUnknownKeys = true }

class AsistenGemini(
    private val client: HttpClient,
    private val kunci: String
) : AsistenLaporan {
    override suspend fun sarankan(isi: String) = runCatching {
        val jawab: GeminiResponse = client.post(URL_GEMINI) {
            header("x-goog-api-key", kunci)
            contentType(ContentType.Application.Json)
            setBody(permintaan(susunPrompt(isi)))
            timeout { requestTimeoutMillis = 30_000 } 
        }.body()
        val teks = jawab.candidates?.firstOrNull()
            ?.content?.parts?.firstOrNull()?.text
            ?: error("Gemini tidak memberi jawaban")
        json.decodeFromString<SaranLaporan>(teks)
    }
}
