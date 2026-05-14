package com.example.channapatnanammapride.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations
import kotlinx.coroutines.delay

@Composable
fun ScannerScreen(lang: AppLanguage) {
    var showSuccessDialog by remember { mutableStateOf(false) }
    var isScanning by remember { mutableStateOf(false) }

    LaunchedEffect(isScanning) {
        if (isScanning) {
            delay(1500) // Simulate scanning
            isScanning = false
            showSuccessDialog = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftCream)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            if (isScanning) Translations.get("processing", lang) else Translations.get("scan_qr", lang),
            fontSize = 32.sp,
            fontWeight = FontWeight.Black,
            color = NeoBlack,
            textAlign = TextAlign.Center
        )
        
        Spacer(Modifier.height(48.dp))
        
        // Mock Scanner Frame
        Box(
            modifier = Modifier
                .size(280.dp)
                .border(4.dp, if (isScanning) NeoGreen else NeoPurple, RoundedCornerShape(32.dp))
                .padding(24.dp),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                Icons.Default.QrCodeScanner,
                null,
                modifier = Modifier.fillMaxSize(),
                tint = (if (isScanning) NeoGreen else NeoPurple).copy(alpha = 0.5f)
            )
            
            if (isScanning) {
                CircularProgressIndicator(
                    color = NeoGreen,
                    strokeWidth = 4.dp,
                    modifier = Modifier.size(100.dp)
                )
            } else {
                // Scanner Animation Overlay (Static line)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .background(NeoPurple)
                        .align(Alignment.Center)
                )
            }
        }
        
        Spacer(Modifier.height(48.dp))
        
        Button(
            onClick = { isScanning = true },
            enabled = !isScanning,
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .border(3.dp, NeoBlack, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = NeoYellow,
                disabledContainerColor = NeoYellow.copy(alpha = 0.5f)
            )
        ) {
            Text(
                Translations.get("scan_now", lang),
                color = NeoBlack,
                fontWeight = FontWeight.Black,
                fontSize = 20.sp
            )
        }

        if (showSuccessDialog) {
            AlertDialog(
                onDismissRequest = { showSuccessDialog = false },
                confirmButton = {
                    Button(
                        onClick = { showSuccessDialog = false },
                        colors = ButtonDefaults.buttonColors(containerColor = NeoPurple),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text(Translations.get("ok", lang), fontWeight = FontWeight.Black)
                    }
                },
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CheckCircle, null, tint = NeoGreen, modifier = Modifier.size(32.dp))
                        Spacer(Modifier.width(12.dp))
                        Text(
                            Translations.get("payment_successful", lang), 
                            fontWeight = FontWeight.Black,
                            fontSize = 20.sp
                        )
                    }
                },
                text = {
                    Column {
                        Text(
                            Translations.get("payment_to", lang),
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            Translations.get("artisan_payment_target", lang),
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Black,
                            color = NeoPurple
                        )
                        Spacer(Modifier.height(8.dp))
                        Text(
                            Translations.get("transaction_id", lang) + "#UPI7890123",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )
                    }
                },
                containerColor = Color.White,
                shape = RoundedCornerShape(24.dp),
                modifier = Modifier.border(3.dp, NeoBlack, RoundedCornerShape(24.dp))
            )
        }
    }
}
