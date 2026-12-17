package com.nur.debtapp

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Divider
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nur.debtapp.ui.theme.Pink80
import com.nur.debtapp.ui.theme.Purple80
import com.nur.debtapp.ui.theme.PurpleGrey80
import java.nio.file.WatchEvent

@Composable
fun MainPage(viewModel: DebtViewModel = viewModel(), onAddClick:() -> Unit) {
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
        Row(horizontalArrangement = Arrangement.Center, verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.AccountCircle, contentDescription = null)
            Column() {
                Text(debt.name, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text(debt.amount.toString(), fontSize = 25.sp, fontWeight = FontWeight.Thin)
            }
        }
        Divider()
    }
}

@Composable
fun AddDebt(viewModel: DebtViewModel = viewModel(), onBackClick:() -> Unit) {
    var amountInput by remember { mutableStateOf(0) }
    var nameInput by remember { mutableStateOf("") }
    var owesMe by remember { mutableStateOf(true) }
    var error by remember { mutableStateOf(false) }
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
            Column() {
                RadioButton(
                    selected = owesMe,
                    onClick = {
                        owesMe = true
                    }
                )
                RadioButton(
                    selected = !owesMe,
                    onClick = {
                        owesMe = false
                    }
                )
            }
            Icon(Icons.Default.ArrowBack, contentDescription = null)
            Icon(Icons.Default.AccountCircle, contentDescription = null)
        }
        Divider()
        OutlinedTextField(
            value = amountInput.toString(),
            onValueChange = {
                amountInput = it.toInt()
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            isError = error,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 50.dp),
            shape = RoundedCornerShape(30.dp)
        )
        OutlinedTextField(
            value = nameInput,
            onValueChange = {
                nameInput = it
            },
            isError = error,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 50.dp),
            shape = RoundedCornerShape(30.dp)
        )
        Divider()
        Row(modifier = Modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.fillMaxWidth().weight(1f))
            Button(
                onClick = {
                    viewModel.AddDebt(
                        name = nameInput,
                        amount = amountInput,
                        owesMe = owesMe
                    )
                },
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Add")
            }
            Spacer(modifier = Modifier.fillMaxWidth().weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth()) {
            Spacer(modifier = Modifier.fillMaxWidth().weight(1f))
            Button(
                onClick = {
                    onBackClick()
                },
                modifier = Modifier.fillMaxWidth().weight(1f),
                shape = RoundedCornerShape(10.dp)
            ) {
                Text("Go Back")
            }
            Spacer(modifier = Modifier.fillMaxWidth().weight(1f))
        }
    }
}