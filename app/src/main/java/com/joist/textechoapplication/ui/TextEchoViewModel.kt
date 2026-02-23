package com.joist.textechoapplication.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.joist.textechoapplication.bussiness_logic.TextEchoRepository

class TextEchoViewModel: ViewModel() {
    private val repository = TextEchoRepository()
    val textEchoValidation = MutableLiveData<Boolean?>()

    fun validateText(typedText: String) {
        textEchoValidation.value = repository.validateText(typedText)
    }
}