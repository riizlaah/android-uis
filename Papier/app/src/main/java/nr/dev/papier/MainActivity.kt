@file:OptIn(ExperimentalMaterial3Api::class)

package nr.dev.papier

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.TextObfuscationMode
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.MailOutline
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.em
import nr.dev.papier.ui.theme.PapierTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PapierTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun LoginScreen(modifier: Modifier) {
    Column(modifier = modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        var email by remember { mutableStateOf("") }
        val passwordState = remember { TextFieldState() }
        var showPassword by remember { mutableStateOf(false) }
        Image(painterResource(R.drawable.logo_papier), contentDescription = "Papier Logo", modifier = Modifier.fillMaxWidth().padding(horizontal = 40.dp))
        Spacer(Modifier.height(18.dp))
        BasicTextField(
            modifier = Modifier.fillMaxWidth().border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(4.dp)),
            value = email,
            onValueChange = {email = it},
            decorationBox = {innerText ->
                Row(Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 16.dp, start = 9.dp)) {
                    Icon(Icons.Default.MailOutline, contentDescription = "Email")
                    Spacer(Modifier.width(8.dp))
                    Box(Modifier.fillMaxWidth().padding(end = 8.dp)) {
                        innerText()
                    }
                }
            },
            singleLine = true
        )
        Column(horizontalAlignment = Alignment.End) {
            BasicSecureTextField(
                state = passwordState,
                textObfuscationMode = if(showPassword) {
                    TextObfuscationMode.Visible
                } else {
                    TextObfuscationMode.RevealLastTyped
                },
                modifier = Modifier.fillMaxWidth().border(1.dp, color = Color.LightGray, shape = RoundedCornerShape(4.dp)),
                decorator = {innerText ->
                    Row(Modifier.fillMaxWidth().padding(top = 18.dp, bottom = 16.dp, start = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Lock, contentDescription = "Lock")
                        Spacer(Modifier.width(8.dp))
                        Box(Modifier.weight(1f)) {
                            innerText()
                        }
                        Icon(
                            if (showPassword) {
                                painterResource(R.drawable.baseline_visibility_24)
                            } else {
                                painterResource(R.drawable.baseline_visibility_off_24)
                            },
                            contentDescription = "Toggle Password Visibility",
                            modifier = Modifier
                                .padding(end = 8.dp)
                                .clickable(enabled = true, onClick = { showPassword = !showPassword })
                        )
                    }
                }
            )
            TextButton(onClick = {}, contentPadding = PaddingValues(0.dp)) {
                Text("Forgot Password?")
            }
        }
        TextButton(onClick = {}, modifier = Modifier.fillMaxWidth().clip(RoundedCornerShape(50)).background(Brush.horizontalGradient(listOf(
            MaterialTheme.colorScheme.secondary,
            MaterialTheme.colorScheme.primary
        ))), contentPadding = PaddingValues(vertical = 24.dp)) {
            Text("Sign In", fontSize = 4.em, color = Color.White)
            Spacer(Modifier.width(8.dp))
            Icon(painterResource(R.drawable.outline_arrow_forward_24), contentDescription = "Arrow", tint = Color.White)
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            HorizontalDivider(Modifier.weight(1f))
            Text("Or continue with", color = Color.Gray, modifier = Modifier.weight(1.5f), textAlign = TextAlign.Center)
            HorizontalDivider(Modifier.weight(1f))
        }
        Spacer(Modifier.height(12.dp))
        Row(Modifier.fillMaxWidth()) {
            val mod = Modifier.weight(1f).clip(RoundedCornerShape(50)).background(Color.White).border(1.dp, Color.LightGray, RoundedCornerShape(50)).padding(bottom = 8.dp)
            IconButton(onClick = {}, modifier = mod) {
                Icon(painterResource(id =R.drawable.google__g__logo), contentDescription = "Google", modifier = modifier.requiredSize(20.dp), tint = Color.Unspecified)
            }
            Spacer(Modifier.width(8.dp))
            IconButton(onClick = {}, modifier = mod) {
                Icon(modifier = modifier.requiredSize(20.dp), painter = painterResource(R.drawable.apple_logo), contentDescription = "Apple")
            }
        }
        Spacer(Modifier.height(12.dp))
        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
            Text("Don't have an account?")
            TextButton(onClick =  {}) {
                Text("Create Account", fontSize = 4.em)
            }
        }
    }
}