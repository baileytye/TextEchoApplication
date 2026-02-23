package com.joist.textechoapplication.bussiness_logic

import kotlin.random.Random


class TextEchoRepository {
    fun validateText(typedText: String): Boolean {
        var validation = Random.nextBoolean()
        if (typedText.isEmpty()){
            validation = false
        } else {
            if (typedText == "testval") {
                validation = true
            } else if (typedText == "testinv") {
                validation = false
            }
        }
        return validation
    }
}