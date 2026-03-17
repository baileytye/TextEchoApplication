package com.joist.textechoapplication.bussiness_logic

import kotlin.random.Random


class TextEchoRepository {

    private val validationCache = mutableMapOf<String, Boolean>()

    fun validateText(typedText: String): Boolean {
        if (validationCache.containsKey(typedText)) {
            return validationCache[typedText]!!
        }

        var validation = Random.nextBoolean()

        if (typedText.isEmpty()){
            validation = false
        } else {
            if (typedText == "testval") {
                validation = true
            } else if (typedText == "testinv") {
                validation = false
            } else if (typedText.length > 100) {
                validation = false
            }
        }

        validationCache[typedText] = validation
        return validation
    }

    fun clearCache() {
        validationCache.clear()
    }
}