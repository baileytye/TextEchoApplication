package com.joist.textechoapplication.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.joist.textechoapplication.ui.TextEchoViewModel
import com.joist.textechoapplication.R


@Composable
fun HomeScreen(modifier: Modifier = Modifier, viewModel: TextEchoViewModel?){

    var text by remember { mutableStateOf("") }
    val textEchoValidation by viewModel!!.textEchoValidation.observeAsState(null)
    val isLoading by viewModel.isLoading.observeAsState(false)

    Column (modifier
        .fillMaxSize()
        .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        OutlinedTextField(
            value = text,
            onValueChange = { text = it },
            label = {
                Text(
                    text = stringResource(R.string.text_input_hint),
                    color = colorResource(R.color.cursor_color),
                    fontWeight = FontWeight.Bold
                )
            },
            shape = RoundedCornerShape(12.dp),
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = colorResource(R.color.focused_color),
                unfocusedIndicatorColor = colorResource(R.color.unfocused_color),
                cursorColor =  colorResource(R.color.cursor_color),
                focusedLabelColor = colorResource(R.color.cursor_color),
                unfocusedLabelColor = colorResource(R.color.unfocused_label_color)
            ),
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            enabled = !isLoading
        )

        Button(
            onClick = {
                if (text.isNotEmpty()) {
                    viewModel.validateText(text)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = colorResource(R.color.cursor_color),
                contentColor = Color.White,
                disabledContainerColor = colorResource(R.color.unfocused_color),
                disabledContentColor = Color.LightGray
            ),
            elevation = ButtonDefaults.buttonElevation(
                defaultElevation = 6.dp,
                pressedElevation = 10.dp
            ),
            enabled = text.isNotEmpty()
        ) {
            Text(
                text = if (isLoading) "Loading..." else stringResource(R.string.button_label),
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold
            )
        }

        if (textEchoValidation != null){
            TextValidationCustomView(Modifier,text, textEchoValidation!!)
        } else {

            Image(
                painter = painterResource(id = R.drawable.test_image),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier
                    .padding(horizontal = 50.dp)
                    .fillMaxWidth()
            )
        }
    }
}
