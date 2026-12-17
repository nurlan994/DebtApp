package com.nur.debtapp

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nur.debtapp.ui.theme.MainGreen

@Composable
fun MainPage(viewModel: DebtViewModel, onAddClick:() -> Unit) {
    val debtList by viewModel.debtList.collectAsStateWithLifecycle()
    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    onAddClick()
                }
            ) {
                Icon(Icons.Default.Add, contentDescription = null)
            }
        }
    ) { ip ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(ip)) {
            items(debtList) { debt ->
                DebtCard(debt)
            }
        }
    }
}

@Composable
fun DebtCard(debt: DebtModel) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Row(modifier = Modifier.fillMaxSize(), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(75.dp))
            Spacer(modifier = Modifier.width(25.dp))
            Column(verticalArrangement = Arrangement.SpaceBetween) {
                Text(debt.name, fontSize = 30.sp, fontWeight = FontWeight.Thin)
                Text(debt.amount.toString(), fontSize = 30.sp, fontWeight = FontWeight.Bold)
            }
        }
        Spacer(modifier = Modifier.height(10.dp))
        Divider()
    }
}

@Composable
fun AddDebt(viewModel: DebtViewModel, onBackClick:() -> Unit) {
    var amountInput by remember { mutableStateOf(0) }
    var nameInput by remember { mutableStateOf("") }
    var owesMe by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            Row(modifier = Modifier.height(100.dp).background(MainGreen), verticalAlignment = Alignment.CenterVertically) {
                Row(modifier = Modifier.fillMaxSize().weight(1f).padding(start = 10.dp), horizontalArrangement = Arrangement.Start, verticalAlignment = Alignment.Bottom) {
                    Icon(Icons.Default.KeyboardArrowLeft, contentDescription = null, modifier = Modifier.size(40.dp).clickable(onClick = {
                        onBackClick()
                    }), tint = Color.Black)
                }
                Row(modifier = Modifier.fillMaxSize().weight(1f).padding(start = 5.dp), verticalAlignment = Alignment.Bottom) {
                    Text("Add Debt", fontSize = 25.sp, color = Color.Black)
                }
                Row(modifier = Modifier.fillMaxSize().weight(1f)) {}
            }
        }
    ) { ip ->
        Column(modifier = Modifier.fillMaxSize().padding(ip)) {
            Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                Column() {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = owesMe,
                            onClick = {
                                owesMe = true
                            },
                            modifier = Modifier.size(40.dp)
                        )
                        Text("Owes Me")
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        RadioButton(
                            selected = !owesMe,
                            onClick = {
                                owesMe = false
                            },
                            modifier = Modifier.size(40.dp)
                        )
                        Text("I Owe")
                    }
                }
                Icon(Icons.Default.ArrowBack, contentDescription = null, modifier = Modifier.size(50.dp), tint = MainGreen)
                Icon(Icons.Default.AccountCircle, contentDescription = null, modifier = Modifier.size(100.dp))
            }
            Spacer(modifier = Modifier.height(30.dp))
            Divider()
            Spacer(modifier = Modifier.height(30.dp))
            OutlinedTextField(
                value = amountInput.toString(),
                onValueChange = {
                    amountInput = it.toInt()
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                isError = error,
                placeholder = {
                    Text("Write amount")
                },
                modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp),
                shape = RoundedCornerShape(10.dp)
            )
            Spacer(modifier = Modifier.height(10.dp))
            OutlinedTextField(
                value = nameInput,
                onValueChange = {
                    nameInput = it
                },
                placeholder = {
                    Text("Write Name")
                },
                isError = error,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 25.dp),
                shape = RoundedCornerShape(10.dp)
            )
            Spacer(modifier = Modifier.height(30.dp))
            Divider()
            Spacer(modifier = Modifier.height(30.dp))
            Row(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.fillMaxWidth().weight(1f))
                Button(
                    onClick = {
                        if (nameInput.isBlank() || amountInput <= 0) {
                            error = true
                        } else {
                            viewModel.AddDebt(
                                name = nameInput,
                                amount = amountInput,
                                owesMe = owesMe
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth().weight(2f),
                    shape = RoundedCornerShape(5.dp)
                ) {
                    Text("+ ADD DEBT")
                }
                Spacer(modifier = Modifier.fillMaxWidth().weight(1f))
            }
        }
    }
}