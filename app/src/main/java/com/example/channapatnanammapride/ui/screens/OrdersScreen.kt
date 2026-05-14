package com.example.channapatnanammapride.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.channapatnanammapride.data.model.OrderStatus
import com.example.channapatnanammapride.ui.viewmodel.MainViewModel
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations

@OptIn(ExperimentalGlideComposeApi::class, ExperimentalMaterial3Api::class)
@Composable
fun OrdersScreen(username: String = "GUEST", lang: AppLanguage = AppLanguage.ENGLISH, viewModel: MainViewModel) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    var showReturnSheet by remember { mutableStateOf(false) }
    val orders = viewModel.orders

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(OrderBg)
            .verticalScroll(scrollState)
            .padding(start = 24.dp, end = 24.dp, top = 24.dp, bottom = 100.dp)
    ) {
        Text(Translations.get("my_orders", lang), fontSize = 36.sp, fontWeight = FontWeight.Black, color = NeoGreen)
        
        Spacer(Modifier.height(32.dp))
        
        // Customer Details Card
        NeoCard(color = Color.White) {
            Column(modifier = Modifier.padding(24.dp)) {
                Text(Translations.get("cust_details", lang), fontSize = 22.sp, fontWeight = FontWeight.Black, color = NeoGreen)
                Spacer(Modifier.height(24.dp))
                DetailItem(Icons.Default.Person, Translations.get("name", lang), if(lang == AppLanguage.KANNADA) Translations.transliterate(username, lang) else username)
                Spacer(Modifier.height(20.dp))
                DetailItem(Icons.Default.LocationOn, Translations.get("address", lang), Translations.get("customer_address", lang))
                Spacer(Modifier.height(20.dp))
                DetailItem(Icons.Default.Phone, Translations.get("phone", lang), viewModel.userPhone)
                Spacer(Modifier.height(20.dp))
                DetailItem(Icons.Default.Payment, Translations.get("upi_id", lang), viewModel.userUpiId)
            }
        }

        Spacer(Modifier.height(32.dp))

        if (orders.isEmpty()) {
            Box(modifier = Modifier.fillMaxWidth().padding(48.dp), contentAlignment = Alignment.Center) {
                Text(
                    if(lang == AppLanguage.KANNADA) "ಯಾವುದೇ ಆದೇಶಗಳಿಲ್ಲ" else "No orders yet",
                    fontWeight = FontWeight.Bold,
                    color = NeoGray
                )
            }
        }

        // Order Summary Cards
        orders.forEach { order ->
            OrderCard(order, lang, onCancel = {
                viewModel.cancelOrder(order.id)
                Toast.makeText(context, Translations.get("cancel_success", lang), Toast.LENGTH_SHORT).show()
            }, onReturn = {
                showReturnSheet = true
            })
            Spacer(Modifier.height(24.dp))
        }
    }

    if (showReturnSheet) {
        ModalBottomSheet(
            onDismissRequest = { showReturnSheet = false },
            containerColor = Color.White,
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
            dragHandle = { BottomSheetDefaults.DragHandle(color = NeoBlack) }
        ) {
            ReturnRequestContent(
                lang = lang,
                onSubmitted = { reason ->
                    showReturnSheet = false
                    Toast.makeText(context, "${Translations.get("submit_request", lang)}: $reason", Toast.LENGTH_LONG).show()
                }
            )
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun OrderCard(
    order: com.example.channapatnanammapride.data.model.OrderItem,
    lang: AppLanguage,
    onCancel: () -> Unit,
    onReturn: () -> Unit
) {
    NeoCard(color = Color.White) {
        Column(modifier = Modifier.padding(24.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(modifier = Modifier.size(80.dp).border(2.dp, NeoBlack, RoundedCornerShape(12.dp)).clip(RoundedCornerShape(12.dp))) {
                    GlideImage(model = order.imageUrl, contentDescription = null, contentScale = ContentScale.Crop)
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Text("${Translations.get("order_id", lang)}${order.id}", color = NeoGreen, fontWeight = FontWeight.Black, fontSize = 14.sp)
                    Text(order.toyName, fontSize = 24.sp, fontWeight = FontWeight.Black)
                    Text(order.date, color = NeoGray, fontWeight = FontWeight.Bold)
                }
            }
            
            Spacer(Modifier.height(24.dp))
            
            // Progress Bar
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                OrderStep(Icons.Default.ShoppingBag, Translations.get("placed", lang), order.status != OrderStatus.CANCELLED)
                Box(modifier = Modifier.weight(1f).height(4.dp).background(if (order.status != OrderStatus.CANCELLED) NeoGreen else NeoGray.copy(alpha = 0.2f)))
                
                OrderStep(
                    Icons.Default.Schedule, 
                    Translations.get("processing", lang), 
                    order.status == OrderStatus.PROCESSING || order.status == OrderStatus.SHIPPED || order.status == OrderStatus.DELIVERED
                )
                Box(modifier = Modifier.weight(1f).height(4.dp).background(if (order.status == OrderStatus.SHIPPED || order.status == OrderStatus.DELIVERED) NeoGreen else NeoGray.copy(alpha = 0.2f)))
                
                OrderStep(
                    Icons.Default.LocalShipping, 
                    Translations.get("shipped", lang), 
                    order.status == OrderStatus.SHIPPED || order.status == OrderStatus.DELIVERED
                )
                Box(modifier = Modifier.weight(1f).height(4.dp).background(if (order.status == OrderStatus.DELIVERED) NeoGreen else NeoGray.copy(alpha = 0.2f)))
                
                OrderStep(Icons.Default.CheckCircle, Translations.get("delivered", lang), order.status == OrderStatus.DELIVERED)
            }

            if (order.status == OrderStatus.CANCELLED) {
                Spacer(Modifier.height(24.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth().border(2.dp, NeoPink, RoundedCornerShape(16.dp)),
                    color = NeoPink.copy(alpha = 0.05f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        Translations.get("order_cancelled", lang),
                        modifier = Modifier.padding(16.dp),
                        color = NeoPink,
                        fontWeight = FontWeight.Black,
                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                    )
                }
            } else {
                Spacer(Modifier.height(32.dp))
                
                // Shipping Info (Only if not cancelled)
                Surface(
                    modifier = Modifier.fillMaxWidth().border(2.dp, NeoBlack, RoundedCornerShape(16.dp)),
                    color = NeoGreen.copy(alpha = 0.05f),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text(Translations.get("carrier", lang), modifier = Modifier.weight(1f), fontWeight = FontWeight.Black)
                            Text(Translations.get("india_post", lang), fontWeight = FontWeight.Black)
                        }
                        Row(modifier = Modifier.fillMaxWidth()) {
                            Text(Translations.get("tracking_no", lang), modifier = Modifier.weight(1f), fontWeight = FontWeight.Black)
                            Text("IN${order.id}87", fontWeight = FontWeight.Black)
                        }
                    }
                }
                
                Spacer(Modifier.height(24.dp))
                
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    if (order.status == OrderStatus.PLACED || order.status == OrderStatus.PROCESSING) {
                        Button(
                            onClick = onCancel,
                            modifier = Modifier.weight(1f).height(56.dp).border(2.dp, NeoBlack, RoundedCornerShape(16.dp)),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Icon(Icons.Default.Cancel, null, tint = NeoPink)
                            Spacer(Modifier.width(8.dp))
                            Text(Translations.get("cancel_order", lang), color = NeoPink, fontWeight = FontWeight.Black, fontSize = 12.sp)
                        }
                    }
                    
                    if (order.status == OrderStatus.DELIVERED) {
                        Button(
                            onClick = onReturn,
                            modifier = Modifier.weight(1f).height(56.dp).border(2.dp, NeoBlack, RoundedCornerShape(16.dp)),
                            shape = RoundedCornerShape(16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                        ) {
                            Icon(Icons.Default.Sync, null, tint = NeoPink)
                            Spacer(Modifier.width(8.dp))
                            Text(Translations.get("wrong_product", lang), color = NeoPink, fontWeight = FontWeight.Black, fontSize = 12.sp)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun ReturnRequestContent(lang: AppLanguage, onSubmitted: (String) -> Unit) {
    var selectedReason by remember { mutableStateOf("") }
    val reasons = listOf(
        Translations.get("return_damaged", lang),
        Translations.get("return_wrong", lang),
        Translations.get("return_quality", lang),
        Translations.get("return_mind", lang),
        Translations.get("return_other", lang)
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .navigationBarsPadding()
    ) {
        Text(Translations.get("request_return", lang), fontSize = 28.sp, fontWeight = FontWeight.Black, color = NeoBlack)
        Spacer(Modifier.height(8.dp))
        Text(Translations.get("return_reason_desc", lang), color = NeoGray, fontWeight = FontWeight.Bold)
        
        Spacer(Modifier.height(24.dp))
        
        reasons.forEach { reason ->
            ReturnReasonOption(
                label = reason,
                isSelected = selectedReason == reason,
                onClick = { selectedReason = reason }
            )
        }
        
        Spacer(Modifier.height(32.dp))
        
        Button(
            onClick = { onSubmitted(selectedReason) },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .border(3.dp, NeoBlack, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NeoPink),
            enabled = selectedReason.isNotEmpty()
        ) {
            Text(Translations.get("submit_request", lang), fontWeight = FontWeight.Black, fontSize = 18.sp)
        }
        Spacer(Modifier.height(16.dp))
    }
}

@Composable
fun ReturnReasonOption(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .border(2.dp, NeoBlack, RoundedCornerShape(16.dp))
            .clickable { onClick() },
        color = if (isSelected) NeoPurple else Color.White,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (isSelected) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                null,
                tint = if (isSelected) Color.White else NeoBlack
            )
            Spacer(Modifier.width(12.dp))
            Text(label, fontWeight = FontWeight.Black, color = if (isSelected) Color.White else NeoBlack)
        }
    }
}

@Composable
fun OrderStep(icon: ImageVector, label: String, isComplete: Boolean) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier.size(40.dp).background(if (isComplete) NeoGreen else Color.White, CircleShape).border(2.dp, NeoBlack, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = if (isComplete) Color.White else NeoBlack, modifier = Modifier.size(20.dp))
        }
        Text(label, fontSize = 10.sp, fontWeight = FontWeight.Black, color = if (isComplete) NeoGreen else NeoGray)
    }
}

@Composable
fun NeoCard(color: Color, content: @Composable () -> Unit) {
    Box {
        Box(modifier = Modifier.matchParentSize().offset(x = 6.dp, y = 6.dp).background(NeoBlack, RoundedCornerShape(32.dp)))
        Card(
            modifier = Modifier.fillMaxWidth().border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = color)
        ) {
            content()
        }
    }
}

@Composable
fun DetailItem(icon: ImageVector, label: String, value: String) {
    Row(verticalAlignment = Alignment.Top) {
        Box(
            modifier = Modifier
                .size(44.dp)
                .background(NeoGreen.copy(alpha = 0.1f), CircleShape)
                .border(2.dp, NeoGreen, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(icon, null, tint = NeoGreen, modifier = Modifier.size(20.dp))
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text(label, fontSize = 12.sp, color = NeoGray, fontWeight = FontWeight.Bold)
            Text(value, fontSize = 16.sp, fontWeight = FontWeight.Black, color = DarkNavy)
        }
    }
}
