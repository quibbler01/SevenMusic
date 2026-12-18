package com.quibbler.sevenmusic.utils

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Extension functions for Date and time formatting.
 * Used throughout the app for displaying timestamps in a user-friendly format.
 */

/**
 * Format a timestamp to a relative time string (e.g., "just now", "5 min ago").
 *
 * @return a human-readable relative time string
 */
fun Long.toRelativeTimeString(): String {
    val now = System.currentTimeMillis()
    val diff = now - this

    return when {
        diff < 60_000 -> "刚刚"
        diff < 3600_000 -> "${diff / 60_000}分钟前"
        diff < 86400_000 -> "${diff / 3600_000}小时前"
        diff < 604800_000 -> "${diff / 86400_000}天前"
        else -> {
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            sdf.format(Date(this))
        }
    }
}

/**
 * Format a duration in milliseconds to "mm:ss" format.
 * Commonly used for displaying music playback progress.
 *
 * @return formatted duration string
 */
fun Long.formatDuration(): String {
    val totalSeconds = this / 1000
    val minutes = totalSeconds / 60
    val seconds = totalSeconds % 60
    return "%02d:%02d".format(minutes, seconds)
}

/**
 * Format a file size in bytes to a human-readable string.
 *
 * @return formatted file size (e.g., "12.5 MB")
 */
fun Long.formatFileSize(): String {
    return when {
        this < 1024 -> "$this B"
        this < 1024 * 1024 -> "${"%.1f".format(this / 1024.0)} KB"
        this < 1024 * 1024 * 1024 -> "${"%.1f".format(this / (1024.0 * 1024))} MB"
        else -> "${"%.1f".format(this / (1024.0 * 1024 * 1024))} GB"
    }
}
