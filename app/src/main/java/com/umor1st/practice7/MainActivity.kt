package com.umor1st.practice7

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@Composable
fun MainScreen() {
    var name by rememberSaveable { mutableStateOf("") }
    var greeting by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterVertically)
    ) {
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            placeholder = { Text("Введите имя") },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("name_input")
        )

        Button(
            onClick = { greeting = "Здравствуйте, ${name.trim()}!" },
            enabled = name.isNotBlank(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("greet_button")
        ) {
            Text("Поздороваться")
        }

        if (greeting.isNotEmpty()) {
            Text(
                text = greeting,
                style = MaterialTheme.typography.headlineSmall,
                modifier = Modifier.testTag("greeting_text")
            )
        }

        Button(
            onClick = {
                name = ""
                greeting = ""
            },
            enabled = greeting.isNotEmpty(),
            modifier = Modifier
                .fillMaxWidth()
                .testTag("reset_button")
        ) {
            Text("Сбросить")
        }
    }
}