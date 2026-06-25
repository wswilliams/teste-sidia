package com.sidia.tracker.core.security

import android.util.Base64
import org.json.JSONObject

class JwtDecoder {
    fun decodePayload(token: String): JSONObject? {
        val payload = token.split(".").getOrNull(1) ?: return null
        return runCatching {
            val decoded = Base64.decode(payload, Base64.URL_SAFE or Base64.NO_PADDING or Base64.NO_WRAP)
            JSONObject(String(decoded))
        }.getOrNull()
    }
}
