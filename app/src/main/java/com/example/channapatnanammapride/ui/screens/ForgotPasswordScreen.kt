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
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations

@Composable
fun ForgotPasswordScreen(lang: AppLanguage, onBackToLogin: () -> Unit) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val keyboardController = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
    var username by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftCream)
            .verticalScroll(scrollState)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(4.dp, NeoPurple, RoundedCornerShape(32.dp)),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Column(
                modifier = Modifier.padding(32.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    Translations.get("reset_password", lang),
                    fontSize = 36.sp,
                    fontWeight = FontWeight.Black,
                    color = NeoPurple,
                    textAlign = TextAlign.Center,
                    lineHeight = 44.sp
                )
                
                Text(
                    Translations.get("create_new_password", lang),
                    fontSize = 18.sp,
                    color = NeoGray,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(top = 8.dp)
                )

                Spacer(Modifier.height(40.dp))

                // Username Field
                TextField(
                    value = username,
                    onValueChange = { username = it },
                    placeholder = { 
                        Text(
                            Translations.get("username_hint", lang), 
                            color = NeoPurple.copy(alpha = 0.3f), 
                            fontWeight = FontWeight.Bold
                        ) 
                    },
                    leadingIcon = { 
                        Icon(Icons.Default.Person, null, tint = NeoPurple, modifier = Modifier.padding(start = 12.dp))
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .border(2.dp, NeoPurple.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp)),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = NeoPurple.copy(alpha = 0.05f),
                        unfocusedContainerColor = NeoPurple.copy(alpha = 0.05f),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    singleLine = true
                )
                
                Spacer(Modifier.height(16.dp))

                // New Password Field
                TextField(
                    value = newPassword,
                    onValueChange = { newPassword = it },
                    placeholder = { 
                        Text(
                            Translations.get("new_password_hint", lang), 
                            color = NeoPurple.copy(alpha = 0.3f), 
                            fontWeight = FontWeight.Bold
                        ) 
                    },
                    leadingIcon = {
                        Icon(Icons.Default.Key, null, tint = NeoPurple, modifier = Modifier.padding(start = 12.dp))
                    },
                    visualTransformation = PasswordVisualTransformation(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(64.dp)
                        .border(2.dp, NeoPurple.copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                        .clip(RoundedCornerShape(20.dp)),
                    colors = TextFieldDefaults.colors(
                        focusedContainerColor = NeoPurple.copy(alpha = 0.05f),
                        unfocusedContainerColor = NeoPurple.copy(alpha = 0.05f),
                        focusedIndicatorColor = Color.Transparent,
                        unfocusedIndicatorColor = Color.Transparent
                    ),
                    singleLine = true
                )

                Spacer(Modifier.height(40.dp))
                
                // Update Password Button
                Button(
                    onClick = { 
                        keyboardController?.hide()
                        focusManager.clearFocus()
                        if (username.isNotEmpty() && newPassword.isNotEmpty()) {
                            Toast.makeText(context, Translations.get("password_updated", lang), Toast.LENGTH_SHORT).show()
                            onBackToLogin()
                        } else {
                            Toast.makeText(context, Translations.get("enter_credentials_reset", lang), Toast.LENGTH_SHORT).show()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(72.dp),
                    shape = RoundedCornerShape(24.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = NeoPurple)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Sync, null, tint = Color.White)
                        Spacer(Modifier.width(12.dp))
                        Text(Translations.get("update_password", lang), color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Black)
                    }
                }

                Spacer(Modifier.height(24.dp))
                
                Row(
                    modifier = Modifier.clickable { 
                        keyboardController?.hide()
                        focusManager.clearFocus()
                        onBackToLogin() 
                    },
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.ArrowBack, null, tint = NeoGray, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(8.dp))
                    Text(
                        Translations.get("back_to_login", lang),
                        fontWeight = FontWeight.Black,
                        fontSize = 16.sp,
                        color = NeoGray
                    )
                }
            }
        }
    }
}
