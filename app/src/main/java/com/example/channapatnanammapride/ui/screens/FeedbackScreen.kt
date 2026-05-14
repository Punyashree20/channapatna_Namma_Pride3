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
import androidx.compose.material.icons.filled.ChatBubbleOutline
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarOutline
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations

@Composable
fun FeedbackScreen(lang: AppLanguage = AppLanguage.ENGLISH) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val keyboardController = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
    var name by remember { mutableStateOf("") }
    var feedback by remember { mutableStateOf("") }
    var rating by remember { mutableIntStateOf(0) }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(FeedbackBg)
            .verticalScroll(scrollState)
            .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.ChatBubbleOutline, null, tint = NeoOrange, modifier = Modifier.size(36.dp))
            Spacer(Modifier.width(16.dp))
            Text(Translations.get("feedback_title", lang), fontSize = 32.sp, fontWeight = FontWeight.Black, color = NeoOrange)
        }
        
        Spacer(Modifier.height(32.dp))
        
        Box {
            // Shadow
            Box(modifier = Modifier
                .matchParentSize()
                .offset(x = 6.dp, y = 6.dp)
                .background(NeoBlack, RoundedCornerShape(32.dp))
            )
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        Translations.get("feedback_value", lang),
                        textAlign = TextAlign.Center,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Black,
                        color = NeoBlack
                    )
                    
                    Spacer(Modifier.height(24.dp))
                    
                    Row {
                        repeat(5) { index ->
                            val starIndex = index + 1
                            Icon(
                                imageVector = if (starIndex <= rating) Icons.Default.Star else Icons.Default.StarOutline,
                                contentDescription = null,
                                tint = if (starIndex <= rating) NeoYellow else Color.LightGray,
                                modifier = Modifier
                                    .size(52.dp)
                                    .clickable { rating = starIndex }
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(32.dp))
                    
                    FeedbackField(Translations.get("name", lang), Translations.get("enter_name", lang), name) { name = it }
                    Spacer(Modifier.height(24.dp))
                    FeedbackField(Translations.get("your_feedback", lang), Translations.get("write_feedback", lang), feedback, isLarge = true) { feedback = it }
                    
                    Spacer(Modifier.height(32.dp))
                    
                    Button(
                        onClick = {
                            keyboardController?.hide()
                            focusManager.clearFocus()
                            if (name.isNotEmpty() && feedback.isNotEmpty() && rating > 0) {
                                Toast.makeText(context, "${Translations.get("feedback_success", lang)}$name", Toast.LENGTH_SHORT).show()
                                name = ""
                                feedback = ""
                                rating = 0
                            } else {
                                Toast.makeText(context, Translations.get("fill_all", lang), Toast.LENGTH_SHORT).show()
                            }
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .border(3.dp, NeoBlack, RoundedCornerShape(20.dp)),
                        shape = RoundedCornerShape(20.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeoPink)
                    ) {
                        Icon(Icons.Default.Send, null, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(12.dp))
                        Text(Translations.get("submit_feedback", lang), fontWeight = FontWeight.Black, fontSize = 20.sp)
                    }
                }
            }
        }

        Spacer(Modifier.height(32.dp))
        
        // Contact Us Card
        Box {
            Box(modifier = Modifier
                .matchParentSize()
                .offset(x = 6.dp, y = 6.dp)
                .background(NeoBlack, RoundedCornerShape(32.dp))
            )
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
                shape = RoundedCornerShape(32.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE0F2F1))
            ) {
                Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(Translations.get("contact_us", lang), fontSize = 24.sp, fontWeight = FontWeight.Black, color = NeoBlue)
                    Spacer(Modifier.height(16.dp))
                    Text("Email: info@channapatnatoys.com", fontWeight = FontWeight.Bold)
                    Text("${Translations.get("phone", lang)}: +91 80000 00000", fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                }
            }
        }
    }
}

@Composable
fun FeedbackField(label: String, placeholder: String, value: String, isLarge: Boolean = false, onValueChange: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Text(label, fontWeight = FontWeight.Black, color = NeoBlack, fontSize = 16.sp)
        Spacer(Modifier.height(8.dp))
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.LightGray, fontWeight = FontWeight.Bold) },
            modifier = Modifier
                .fillMaxWidth()
                .height(if (isLarge) 150.dp else 64.dp)
                .border(3.dp, NeoBlack, RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
    }
}
