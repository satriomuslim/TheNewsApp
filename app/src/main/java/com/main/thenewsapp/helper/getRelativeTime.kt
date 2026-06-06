package com.main.thenewsapp.helper

import java.text.SimpleDateFormat
import java.util.Locale
import java.util.TimeZone

fun getRelativeTime(dateString: String): String {
    return try {
        val format = SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss'Z'", Locale.getDefault())
        format.timeZone = TimeZone.getTimeZone("UTC")
        val past = format.parse(dateString) ?: return ""
        val now = System.currentTimeMillis()
        val diff = now - past.time

        val minutes = diff / (1000 * 60)
        val hours = minutes / 60
        val days = hours / 24

        when {
            days > 0 -> "$days days ago"
            hours > 0 -> "$hours hours ago"
            minutes > 0 -> "$minutes mins ago"
            else -> "Just now"
        }
    } catch (_: Exception) {
        dateString.take(10)
    }
}