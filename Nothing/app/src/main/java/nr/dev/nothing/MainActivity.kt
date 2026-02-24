package nr.dev.nothing

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import nr.dev.nothing.ui.theme.NothingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            NothingTheme {
                var currScreen by remember {mutableStateOf("login")}
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val mod = Modifier.padding(innerPadding).fillMaxSize()
                    if(currScreen == "login") {
                        LoginScreen(mod, {currScreen = "register"})
                    } else {
                        RegisterScreen(mod, {currScreen = "login"})
                    }
                }
            }
        }
    }
}


@Composable
fun LoginScreen(modifier: Modifier, onRegist: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var showPass by remember { mutableStateOf(false) }
    val passwordState = remember { TextFieldState() }
    Column(modifier.padding(36.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text("Nothing", fontSize = 6.em, fontWeight = FontWeight.Bold)
        Text("Sign In to nothing")
        BasicTextField(
            value = email,
            onValueChange = {email = it},
            singleLine = true,
            modifier = Modifier.fillMaxWidth().border(1.dp, Color.Gray, RoundedCornerShape(8.dp)).padding(8.dp),
            decorationBox = {innerField ->
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    innerField()
                }
            }
        )
        BasicSecureTextField(
            state = passwordState,
            textObfuscationMode = if(showPass) {
                TextObfuscationMode.Visible
            } else {
                TextObfuscationMode.RevealLastTyped
            },
            modifier = Modifier.fillMaxWidth().border(1.dp, Color.Gray, RoundedCornerShape(8.dp)).padding(8.dp),
            decorator = {innerField ->
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Box(modifier = Modifier.weight(1f)) {
                        innerField()
                    }
                    Icon(
                        painter = painterResource(if(showPass) R.drawable.visibility else R.drawable.visibility_off),
                        contentDescription = "Toggle",
                        modifier = Modifier.padding(horizontal = 8.dp)
                            .clickable(true, onClick = {showPass = !showPass})
                    )
                }
            }
        )
        Spacer(Modifier.height(20.dp))
        Button(onClick = {}, modifier = Modifier.fillMaxWidth()) {
            Text("Sign In", fontSize = 4.em)
        }
        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Text("Don't have an account?")
            TextButton(onClick = onRegist) {
                Text("Sign Up", fontSize = 4.em)
            }
        }
    }
}

@Composable
fun RegisterScreen(modifier: Modifier, onLogin: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var showPass by remember { mutableStateOf(false) }
    val passwordState = remember { TextFieldState() }
    Column(modifier.padding(36.dp)) {
        Text("Nothing", fontSize = 6.em, fontWeight = FontWeight.Bold)
        Text("Sign Up to nothing")
        BasicTextField(
            value = email,
            onValueChange = {email = it},
            singleLine = true,
            modifier = Modifier.fillMaxWidth().border(1.dp, Color.Gray, RoundedCornerShape(8.dp)).padding(8.dp),
            decorationBox = {innerField ->
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    innerField()
                }
            }
        )
        BasicSecureTextField(
            state = passwordState,
            textObfuscationMode = if(showPass) {
                TextObfuscationMode.Visible
            } else {
                TextObfuscationMode.RevealLastTyped
            },
            modifier = Modifier.fillMaxWidth().border(1.dp, Color.Gray, RoundedCornerShape(8.dp)).padding(8.dp),
            decorator = {innerField ->
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    Box(Modifier.weight(1f)) {
                        innerField()
                    }
                    Icon(
                        painter = painterResource(if(showPass) R.drawable.visibility else R.drawable.visibility_off),
                        contentDescription = "Toggle",
                        modifier = Modifier.padding(horizontal = 8.dp)
                            .clickable(true, onClick = {showPass = !showPass})
                    )
                }
            }
        )
        Spacer(Modifier.height(20.dp))
        Button(onClick = onLogin, modifier = Modifier.fillMaxWidth()) {
            Text("Sign Up", fontSize = 4.em)
        }
        Spacer(Modifier.height(20.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center) {
            Text("Already have an account?")
            TextButton(onClick = onLogin) {
                Text("Sign In", fontSize = 4.em)
            }
        }
    }
}
