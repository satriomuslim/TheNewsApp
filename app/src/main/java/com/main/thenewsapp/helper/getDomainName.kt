package com.main.thenewsapp.helper

import java.net.URL

fun getDomainName(url: String): String {
    return try {
        URL(url).host
    } catch (_: Exception) {
        ""
    }
}