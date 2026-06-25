package com.sidia.tracker.core.utils

object Constants {
    // For Android Emulator: 10.0.2.2 maps to the host machine's localhost
    // For physical device: replace with the host machine's IP on the local network
    const val API_BASE_URL = "http://192.168.100.11:8080/api/"
    const val LOCATION_RATE_LIMIT_MS = 10_000L
}
