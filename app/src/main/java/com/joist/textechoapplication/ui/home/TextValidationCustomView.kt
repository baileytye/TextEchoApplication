package com.joist.textechoapplication.ui.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.joist.textechoapplication.R


@Composable
fun TextValidationCustomView(
    modifier: Modifier,
    typedText: String?,
    validation: Boolean
){

    val validationText: String
    val validationTextColor: Color
    val validationImageResource: androidx.compose.ui.graphics.painter.Painter

    if (validation){
        validationText = "The text is valid: ${typedText!!.toUpperCase()}"
        validationTextColor = Color.Blue
        validationImageResource = painterResource(id = R.drawable.success_image)
    } else {
        validationText = "The text is invalid"
        validationTextColor = Color.Red
        validationImageResource = painterResource(id = R.drawable.error_image)
    }

    Column(modifier
        .fillMaxSize()
        .background(Color.White)) {

        Text(
            text = typedText ?: "Not text typed",
            color = Color.DarkGray,
            fontSize = 20.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth().padding(top = 20.dp)
                .align(Alignment.CenterHorizontally)
        )

        Text(
            text = validationText,
            color = validationTextColor,
            fontSize = 30.sp,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .fillMaxWidth().padding(top = 20.dp)
                .align(Alignment.CenterHorizontally)
        )
        Image(
            painter = validationImageResource,
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .padding(horizontal = 50.dp, vertical = 20.dp)
                .fillMaxWidth()
        )
    }
}

@Preview
@Composable
fun HomeScreenPreview(){
    TextValidationCustomView(Modifier, null, true)
}