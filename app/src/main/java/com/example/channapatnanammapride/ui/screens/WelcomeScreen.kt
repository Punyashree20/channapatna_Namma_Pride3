package com.example.channapatnanammapride.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Login
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations

@Composable
fun WelcomeScreen(
    lang: AppLanguage, 
    onNavigateToMain: (String) -> Unit,
    onNavigateToForgotPassword: () -> Unit
) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()
    val keyboardController = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftCream)
            .verticalScroll(scrollState)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Box {
            // Shadow
            Text(
                Translations.get("welcome_title", lang),
                fontSize = 44.sp,
                fontWeight = FontWeight.Black,
                color = NeoBlack,
                textAlign = TextAlign.Center,
                lineHeight = 52.sp,
                modifier = Modifier.offset(4.dp, 4.dp).alpha(0.2f)
            )
            Text(
                Translations.get("welcome_title", lang),
                fontSize = 44.sp,
                fontWeight = FontWeight.Black,
                color = NeoBlack,
                textAlign = TextAlign.Center,
                lineHeight = 52.sp
            )
        }
        
        Spacer(Modifier.height(24.dp))
        
        Text(
            Translations.get("welcome_desc", lang),
            fontSize = 20.sp,
            color = NeoGray,
            textAlign = TextAlign.Center,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 24.dp)
        )
        
        Spacer(Modifier.height(48.dp))

        // Username Field
        TextField(
            value = username,
            onValueChange = { username = it },
            label = { 
                Text(
                    Translations.get("username", lang), 
                    fontWeight = FontWeight.Bold,
                    color = NeoPurple
                ) 
            },
            placeholder = { 
                Text(
                    Translations.get("enter_username", lang), 
                    color = Color.Gray, 
                    fontWeight = FontWeight.Bold
                ) 
            },
            supportingText = {
                if (username.isNotEmpty() && lang == AppLanguage.KANNADA) {
                    Text(
                        "ಕನ್ನಡದಲ್ಲಿ: ${Translations.transliterate(username, lang)}",
                        color = NeoPurple,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            leadingIcon = { 
                Icon(Icons.Default.Person, null, tint = NeoPurple)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .border(3.dp, NeoBlack, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            singleLine = true
        )
        
        Spacer(Modifier.height(12.dp))

        // Password Field
        var passwordVisible by remember { mutableStateOf(false) }
        TextField(
            value = password,
            onValueChange = { password = it },
            label = { 
                Text(
                    Translations.get("password", lang), 
                    fontWeight = FontWeight.Bold,
                    color = NeoPurple
                ) 
            },
            placeholder = { 
                Text(
                    Translations.get("enter_password", lang), 
                    color = Color.Gray, 
                    fontWeight = FontWeight.Bold
                ) 
            },
            supportingText = {
                if (password.isNotEmpty() && lang == AppLanguage.KANNADA && passwordVisible) {
                    Text(
                        "ಕನ್ನಡದಲ್ಲಿ: ${Translations.transliterate(password, lang)}",
                        color = NeoPurple,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
            leadingIcon = {
                Icon(Icons.Default.Key, null, tint = NeoPurple)
            },
            trailingIcon = {
                IconButton(onClick = { passwordVisible = !passwordVisible }) {
                    Icon(
                        if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                        null,
                        tint = NeoPurple
                    )
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 4.dp)
                .border(3.dp, NeoBlack, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            ),
            singleLine = true
        )
        
        Spacer(Modifier.height(16.dp))
        Text(
            Translations.get("forgot_password", lang), 
            color = NeoPurple, 
            fontWeight = FontWeight.Black, 
            modifier = Modifier
                .align(Alignment.End)
                .clickable {
                    onNavigateToForgotPassword()
                }
        )

        Spacer(Modifier.height(40.dp))
        
        // Primary Sign In Button
        Button(
            onClick = { 
                if (username.isBlank() || password.isBlank()) {
                    keyboardController?.hide()
                    focusManager.clearFocus()
                    Toast.makeText(context, Translations.get("fill_credentials", lang), Toast.LENGTH_SHORT).show()
                } else {
                    keyboardController?.hide()
                    focusManager.clearFocus()
                    onNavigateToMain(username)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(72.dp)
                .border(3.dp, NeoBlack, RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NeoYellow)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.AutoMirrored.Filled.Login, null, tint = NeoBlack)
                Spacer(Modifier.width(12.dp))
                Text(Translations.get("sign_in", lang), color = NeoBlack, fontSize = 24.sp, fontWeight = FontWeight.Black)
            }
        }

        Spacer(Modifier.height(32.dp))
        
        Text(
            Translations.get("continue_guest", lang),
            modifier = Modifier.clickable { 
                keyboardController?.hide()
                focusManager.clearFocus()
                onNavigateToMain(if(lang == AppLanguage.KANNADA) "ಅತಿಥಿ" else "Guest") 
            },
            fontWeight = FontWeight.Black,
            fontSize = 14.sp,
            color = NeoGray
        )
    }
}
