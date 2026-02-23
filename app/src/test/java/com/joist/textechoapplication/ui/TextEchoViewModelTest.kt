package com.joist.textechoapplication.ui

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.joist.textechoapplication.Utils.getOrAwaitValue
import io.mockk.MockKAnnotations
import org.junit.Assert
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class TextEchoViewModelTest {


    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()

    @Before
    fun onBefore() {
        MockKAnnotations.init(this)
    }

    @Test
    fun `validateText handling of empty string input`() {
        //Given
        val viewModel = TextEchoViewModel()
        val textToValidate = ""

        //When
        viewModel.validateText(textToValidate)
        val result = viewModel.textEchoValidation.getOrAwaitValue()

        //Then
        Assert.assertEquals(false, result)
    }

    @Test
    fun `validateText handling of valid text string input`() {
        //Given
        val viewModel = TextEchoViewModel()
        val textToValidate: String = "testval"

        //When
        viewModel.validateText(textToValidate)
        val result = viewModel.textEchoValidation.getOrAwaitValue()

        //Then
        Assert.assertEquals(true, result)
    }

    @Test
    fun `validateText handling of invalid text string input`() {
        //Given
        val viewModel = TextEchoViewModel()
        val textToValidate: String = "testinv"

        //When
        viewModel.validateText(textToValidate)
        val result = viewModel.textEchoValidation.getOrAwaitValue()

        //Then
        Assert.assertEquals(false, result)
    }
}