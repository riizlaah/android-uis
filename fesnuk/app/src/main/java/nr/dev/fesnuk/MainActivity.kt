package nr.dev.fesnuk

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import nr.dev.fesnuk.ui.theme.FesnukTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FesnukTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// Time:
//  - 15 minute (without label)
//  - 37 minute (with label)
// *perlu waktu 22 menit untuk mempelajari focus state (disesatkan AI)
// *googling dulu boy jangan langsung tanya AI

@Composable
fun LoginScreen(modifier: Modifier) {
    var email by remember { mutableStateOf("") }
    var isEmailFocused by remember { mutableStateOf(false) }
    val passState = remember { TextFieldState() }
    var isPassFocused by remember { mutableStateOf(false) }
    val focusReq1 = remember { FocusRequester() }
    val focusReq2 = remember { FocusRequester() }
    var showPass by remember { mutableStateOf(false) }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        TextButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Bahasa Indonesia", color = Color.Gray)
        }
        Image(
            painterResource(R.drawable.facebook), modifier = Modifier
                .fillMaxWidth()
                .padding(36.dp), contentDescription = "Facebook Logo"
        )
        BasicTextField(
            value = email,
            onValueChange = { email = it },
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp))
                .focusRequester(focusReq1)
                .onFocusChanged({ focusState ->
                    isEmailFocused = focusState.isFocused
                }),
            singleLine = true,
            decorationBox = { innerField ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(16.dp), verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Nomor ponsel atau email",
                            color = Color.Gray,
                            fontSize = if (isEmailFocused || email.isNotEmpty()) 2.8.em else 3.em
                        )
                        if (email.isNotEmpty() || isEmailFocused) {
                            innerField()
                        }
                    }
                }
            }
        )
        BasicSecureTextField(
            state = passState,
            textObfuscationMode = if (showPass) {
                TextObfuscationMode.Visible
            } else {
                TextObfuscationMode.RevealLastTyped
            },
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color.LightGray, RoundedCornerShape(12.dp))
                .focusRequester(focusReq2)
                .onFocusChanged({ focusState -> isPassFocused = focusState.isFocused }),
            decorator = { innerField ->
                Row(
                    Modifier
                        .fillMaxWidth()
                        .padding(12.dp), verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(Modifier.weight(1f)) {
                        Text(
                            "Kata Sandi",
                            color = Color.Gray,
                            fontSize = if (isPassFocused || passState.text.isNotEmpty()) 2.8.em else 3.em
                        )
                        if (passState.text.isNotEmpty() || isPassFocused) {
                            innerField()
                        }

                    }
                    Icon(
                        painterResource(
                            if (showPass) {
                                R.drawable.baseline_visibility_24
                            } else {
                                R.drawable.baseline_visibility_off_24
                            }
                        ), contentDescription = "Toggle",
                        tint = Color.Gray,
                        modifier = Modifier.clickable(true, onClick = { showPass = !showPass })
                    )
                }
            }
        )
        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Login")
        }
        TextButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Lupa kata sandi?")
        }
        Spacer(Modifier.height(36.dp))
        OutlinedButton(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Buat akun baru")
        }
        Spacer(Modifier.height(12.dp))
        Image(painterResource(R.drawable.meta), contentDescription = "Meta")
    }
}

@Composable
fun RoundedTextField(placeholder: String, value: String, onValueChange: (String) -> Unit) {


}