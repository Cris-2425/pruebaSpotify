package com.example.pruebaspotify.MyComponents

import android.util.Log
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.Text
import com.example.pruebaspotify.R

@Composable
fun CustomBlockInform(
    imgReference: Int,
    textInfo: String,
    fontText: Int,
    textColor: Color = Color.White,
    action: () -> Int
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable { action() }
    ) {
        Box(modifier = Modifier.size(40.dp)) {
            Image(
                painter = painterResource(id = imgReference),
                contentDescription = "Imagen: $textInfo",
                modifier = Modifier.matchParentSize()
            )
        }
        Text(
            text = textInfo,
            color = textColor,
            fontSize = fontText.sp,
            modifier = Modifier.padding(top = 0.dp)
        )
    }
}

@Preview
@Composable
fun CustomBlockInfoPreview1() {
    CustomBlockInform(
        imgReference = R.drawable.n1,
        textInfo = "A",
        fontText = 8
    ) {
        Log.e("preview", "Click a buttom"); 0
    }
}
