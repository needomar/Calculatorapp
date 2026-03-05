package com.example.calculatorapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CalculatorApp()
        }
    }
}

@Composable
fun CalculatorApp() {

    var display by remember { mutableStateOf("0") }
    var firstNumber by remember { mutableStateOf(0.0) }
    var operator by remember { mutableStateOf("") }
    var newNumber by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.End
    ) {

        Text(
            text = display,
            fontSize = 40.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(20.dp))

        val buttons = listOf(
            listOf("7","8","9","/"),
            listOf("4","5","6","*"),
            listOf("1","2","3","-"),
            listOf("0","C","=","+")
        )

        buttons.forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {

                row.forEach { label ->

                    Button(
                        onClick = {

                            when(label){

                                "C" -> {
                                    display = "0"
                                    firstNumber = 0.0
                                    operator = ""
                                    newNumber = true
                                }

                                "+","-","*","/" -> {
                                    firstNumber = display.toDouble()
                                    operator = label
                                    newNumber = true
                                }

                                "=" -> {
                                    val secondNumber = display.toDouble()

                                    val result = when(operator){
                                        "+" -> firstNumber + secondNumber
                                        "-" -> firstNumber - secondNumber
                                        "*" -> firstNumber * secondNumber
                                        "/" -> firstNumber / secondNumber
                                        else -> secondNumber
                                    }

                                    display = result.toString()
                                    newNumber = true
                                }

                                else -> {
                                    if(newNumber){
                                        display = label
                                        newNumber = false
                                    } else{
                                        display += label
                                    }
                                }
                            }

                        },
                        modifier = Modifier
                            .padding(8.dp)
                            .weight(1f)
                    ) {
                        Text(label, fontSize = 20.sp)
                    }
                }
            }
        }
    }
}