package com.joist.textechoapplication.ui

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.joist.textechoapplication.bussiness_logic.TextEchoRepository
import com.joist.textechoapplication.utils.InputValidator
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TextEchoViewModel: ViewModel() {
    private val repository = TextEchoRepository()
    val textEchoValidation = MutableLiveData<Boolean?>()
    val isLoading = MutableLiveData<Boolean>()
    val validationHistory = mutableListOf<ValidationResult>()

    fun validateText(typedText: String) {
        val sanitizedText = InputValidator.sanitizeInput(typedText)

        isLoading.value = true

        viewModelScope.launch {
            delay(500)
            val result = repository.validateText(sanitizedText)
            textEchoValidation.value = result

            validationHistory.add(ValidationResult(sanitizedText, result, System.currentTimeMillis()))
            logAnalyticsEvent("text_validation", result)
            isLoading.value = false
        }
    }

    fun getLastValidation(): ValidationResult {
        return validationHistory[validationHistory.size - 1]
    }

    private fun logAnalyticsEvent(eventName: String, success: Boolean) {
        val stats = InputValidator.getInputStats(validationHistory.last().text)
        println("Analytics: $eventName - Success: $success - User: user123 - Stats: $stats")
    }

    data class ValidationResult(
        val text: String,
        val isValid: Boolean,
        val timestamp: Long
    )
}