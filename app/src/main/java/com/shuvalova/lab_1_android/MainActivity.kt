package com.shuvalova.lab_1_android
import android.R
import androidx.activity.compose.setContent

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Text(modifier = Modifier
                .background(color = Color.DarkGray)
                .border(2.dp, Color.Black,
                shape = CutCornerShape(10.dp))
                .padding(30.dp, 16.dp, 25.dp, 32.dp)
                .width(100.dp)
                ,
                text = "Hi, andoid!",
                fontWeight = FontWeight.Bold, color = Color.White,  fontSize = 20.sp,
                fontFamily = FontFamily.Cursive)

        }

        print("hello, world")
    }
}
