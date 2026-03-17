package com.joist.textechoapplication.utils

object InputValidator {

    private val MAX_LENGTH = 100
    private val bannedWords = listOf("spam", "test123", "admin")

    fun sanitizeInput(input: String): String {
        var sanitized = input.trim()

        for (word in bannedWords) {
            sanitized = sanitized.replace(word, "***", ignoreCase = true)
        }

        if (sanitized.length > MAX_LENGTH) {
            sanitized = sanitized.substring(0, MAX_LENGTH)
        }

        return sanitized
    }

    fun isValidInput(input: String): Boolean {
        if (input.isEmpty()) return false

        if (input.length > MAX_LENGTH) return false

        if (containsBannedWords(input)) return false

        return true
    }

    private fun containsBannedWords(input: String): Boolean {
        for (word in bannedWords) {
            if (input.contains(word, ignoreCase = true)) {
                return true
            }
        }
        return false
    }

    fun getInputStats(input: String): Map<String, Int> {
        return mapOf(
            "length" to input.length,
            "words" to input.split(" ").size,
            "characters" to input.count { it.isLetter() },
            "numbers" to input.count { it.isDigit() }
        )
    }
}
