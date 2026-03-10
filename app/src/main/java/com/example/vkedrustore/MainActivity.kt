package com.example.vkedrustore

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.example.vkedrustore.ui.theme.VKEdRuStoreTheme
import androidx.core.net.toUri

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContent {
            VKEdRuStoreTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun Greeting(modifier: Modifier = Modifier) {
    var textInput by remember { mutableStateOf("") }
    val context = LocalContext.current
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = modifier.fillMaxWidth()) {
        TextField(
            value = textInput,
            onValueChange = { textInput = it },
            label = { Text("Введите номер телефона") },
            modifier = modifier
        )
        Button(onClick = {
            val intent = Intent(context, Activity2::class.java)
                .putExtra("text", textInput)
            context.startActivity(intent)
        }) { Text("Открыть вторую Activity") }
        Button(onClick = {
            val number = textInput.replace(" ", "")
            if (!isPhoneValid(number)) {
                Toast.makeText(context, "Неверный формат номера", Toast.LENGTH_SHORT).show()
            } else {
                val encodedNumber = Uri.encode(number)
                val intentCall = Intent(Intent.ACTION_DIAL)
                    .apply { data = "tel:$encodedNumber".toUri() }
                context.startActivity(intentCall)
            }
        }) { Text("Позвонить другу") }
        Button(onClick = {
            val intentShare = Intent(Intent.ACTION_SEND)
                .apply {
                    type = "text/plain"
                    putExtra(Intent.EXTRA_TEXT, textInput) }

            context.startActivity(intentShare)
        }) { Text("Поделиться текстом") }
    }


}

private fun isPhoneValid(phone: String): Boolean {
    val regex = Regex("^\\+?[0-9]{2,15}$")
    return regex.matches(phone) && phone.isNotBlank()
}


@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    VKEdRuStoreTheme {
        Greeting()
    }
}