package com.example.jogodos2dados

import android.os.Bundle
import android.view.RoundedCorner
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.jogodos2dados.ui.theme.JogoDos2DadosTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            JogoDos2DadosTheme {
             jogo2Dados(modifier = Modifier
                 .fillMaxSize()
                 .safeDrawingPadding()
             )
            }
        }
    }
}

@Composable
fun jogo2Dados(modifier: Modifier = Modifier) {
    var resultado1 by remember {
        mutableStateOf(1)
    }
    var resultado2 by remember {
        mutableStateOf(1)
    }

    var total by remember {
        mutableStateOf(0)
    }

    var resultadoImagem1 = when (resultado1){

        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> {
            R.drawable.dice_6
        }
    }
    var resultadoImagem2 = when (resultado2){

        1 -> R.drawable.dice_1
        2 -> R.drawable.dice_2
        3 -> R.drawable.dice_3
        4 -> R.drawable.dice_4
        5 -> R.drawable.dice_5
        else -> {
            R.drawable.dice_6
        }
    }

    var soma = resultado1 + resultado2



    Column (
        modifier = modifier
            .background(Color(0xFFAEB4F7)),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {
        Text(
            text = "Jogo dos dados",
            style = MaterialTheme.typography.headlineLarge,
            color = Color.White
        )
        Row (
            modifier = Modifier,
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically

        ) {
            Image (
                painter = painterResource(resultadoImagem1), contentDescription = "Dado 1"
            )
            Image (
                painter = painterResource(resultadoImagem2), contentDescription = "Dado 2"
            )
            Spacer (
                modifier = Modifier.height(20.dp)
            )
        }
        Row (
            modifier = Modifier,
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ){
            Button (
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF8C94F2)
                ),
                onClick = {
                    resultado1 = (1..6).random()
                    resultado2 = (1..6).random()

                    total += resultado1 + resultado2
                }
            ) {
                Text(text = "Rolar")
            }

            Spacer(modifier = Modifier.width(10.dp))

            Button (
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF8C94F2)
                ),
                onClick = {
                    resultado1 = 1
                    resultado2 = 1

                    total = 0
                }
            ) {
                Text(text = "Reset")
            }
        }
        Spacer(modifier = Modifier.height(20.dp))

        Row {

            Text(
                text = "Soma: $soma",
                Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF8C94F2))
                    .padding(10.dp)

            )
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "Total: $total",
                Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFF8C94F2))
                    .padding(10.dp)
            )
        }
    }
}

