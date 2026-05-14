package com.example.channapatnanammapride.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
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
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.channapatnanammapride.data.model.ToyProduct
import com.example.channapatnanammapride.ui.viewmodel.MainViewModel
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(lang: AppLanguage = AppLanguage.ENGLISH, viewModel: MainViewModel, onNavigateToScanner: () -> Unit) {
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var selectedFilter by remember { mutableStateOf("All") }
    var showCheckout by remember { mutableStateOf<ToyProduct?>(null) }
    
    val toys = if (lang == AppLanguage.KANNADA) {
        listOf(
            ToyProduct("ರಾಕಿಂಗ್ ಕುದುರೆ", "₹450", "ಸ್ಟಾಕ್: 5", "https://i.imgur.com/7YfV8Xh.jpg", Color(0xFFE0F2F1)),
            ToyProduct("ಸ್ಟ್ಯಾಕಿಂಗ್ ರಿಂಗ್ಸ್", "₹250", "ಸ್ಟಾಕ್: 12", "https://i.imgur.com/1G2D3E4.jpg", Color(0xFFFFF3E0)),
            ToyProduct("ಮರದ ಇಂಜಿನ್", "₹350", "ಸ್ಟಾಕ್ ಇಲ್ಲ", "https://i.imgur.com/5H6J7K8.jpg", Color(0xFFF3E5F5), true),
            ToyProduct("ಬುಗುರಿಗಳು", "₹150", "ಸ್ಟಾಕ್: 25", "https://i.imgur.com/9L0M1N2.jpg", Color(0xFFE8EAF6))
        )
    } else {
        listOf(
            ToyProduct("Rocking Horse", "₹450", "Stock: 5", "https://i.imgur.com/7YfV8Xh.jpg", Color(0xFFE0F2F1)),
            ToyProduct("Stacking Rings", "₹250", "Stock: 12", "https://i.imgur.com/1G2D3E4.jpg", Color(0xFFFFF3E0)),
            ToyProduct("Wooden Engine", "₹350", "OUT OF STOCK", "https://i.imgur.com/5H6J7K8.jpg", Color(0xFFF3E5F5), true),
            ToyProduct("Spinning Tops", "₹150", "Stock: 25", "https://i.imgur.com/9L0M1N2.jpg", Color(0xFFE8EAF6))
        )
    }

    Column(modifier = Modifier.fillMaxSize().background(CatalogBg)) {
        CatalogHeader(
            lang = lang,
            searchQuery = searchQuery, 
            onSearchChange = { searchQuery = it },
            selectedFilter = selectedFilter,
            onFilterChange = { selectedFilter = it },
            wishlistCount = viewModel.wishlistItems.size
        )
        
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 0.dp, bottom = 100.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(toys) { toy ->
                ToyCard(
                    lang = lang,
                    toy = toy, 
                    isWishlisted = viewModel.isWishlisted(toy.name),
                    onWishlistToggle = { viewModel.toggleWishlist(toy.name) },
                    onBuyClick = { showCheckout = toy }
                )
            }
        }
    }

    if (showCheckout != null) {
        ModalBottomSheet(
            onDismissRequest = { showCheckout = null },
            containerColor = Color.White,
            shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
            dragHandle = { BottomSheetDefaults.DragHandle(color = NeoBlack) }
        ) {
            CheckoutSheetContent(
                lang = lang,
                toy = showCheckout!!,
                onOrderPlaced = { paymentMethod ->
                    val toy = showCheckout!!
                    showCheckout = null
                    viewModel.placeOrder(toy)
                    if (paymentMethod == "UPI") {
                        onNavigateToScanner()
                    } else {
                        Toast.makeText(context, Translations.get("order_success", lang), Toast.LENGTH_LONG).show()
                    }
                }
            )
        }
    }
}

@Composable
fun CatalogHeader(lang: AppLanguage, searchQuery: String, onSearchChange: (String) -> Unit, selectedFilter: String, onFilterChange: (String) -> Unit, wishlistCount: Int) {
    Column(modifier = Modifier.padding(24.dp)) {
        Row(verticalAlignment = Alignment.Top) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    Translations.get("latest_designs", lang), 
                    fontSize = 32.sp, 
                    fontWeight = FontWeight.Black, 
                    color = Color(0xFF800000), // Dark Maroon/Red for header
                    lineHeight = 36.sp
                )
                Spacer(Modifier.height(8.dp))
                Box(modifier = Modifier.width(80.dp).height(4.dp).background(NeoPink))
            }
            
            Surface(
                color = Color.White,
                shape = RoundedCornerShape(16.dp),
                border = androidx.compose.foundation.BorderStroke(3.dp, NeoBlack),
                modifier = Modifier.padding(top = 12.dp)
            ) {
                Row(modifier = Modifier.padding(4.dp), verticalAlignment = Alignment.CenterVertically) {
                    Button(
                        onClick = { onFilterChange("All") }, 
                        colors = ButtonDefaults.buttonColors(containerColor = if (selectedFilter == "All") NeoPink else Color.Transparent),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.height(40.dp),
                        contentPadding = PaddingValues(horizontal = 16.dp),
                        elevation = null
                    ) { 
                        Text(
                            if(lang == AppLanguage.KANNADA) "ಎಲ್ಲಾ" else "All", 
                            color = if (selectedFilter == "All") Color.White else NeoBlack, 
                            fontWeight = FontWeight.Black
                        ) 
                    }
                    
                    Row(
                        modifier = Modifier
                            .clickable { onFilterChange("Wishlist") }
                            .padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.FavoriteBorder, null, tint = NeoBlack, modifier = Modifier.size(20.dp))
                        Spacer(Modifier.width(6.dp))
                        Text(
                            if(lang == AppLanguage.KANNADA) "ಹಾರೈಕೆ ಪಟ್ಟಿ" else "Wishlist", 
                            fontWeight = FontWeight.Black, 
                            fontSize = 14.sp
                        )
                        if (wishlistCount > 0) {
                            Spacer(Modifier.width(4.dp))
                            Box(modifier = Modifier.background(NeoPink, CircleShape).padding(horizontal = 6.dp)) {
                                Text("$wishlistCount", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Black)
                            }
                        }
                    }
                }
            }
        }
        
        Spacer(Modifier.height(24.dp))
        
        TextField(
            value = searchQuery,
            onValueChange = onSearchChange,
            placeholder = { 
                Text(
                    Translations.get("search_toys", lang), 
                    color = NeoPink.copy(alpha = 0.5f), 
                    fontWeight = FontWeight.Bold
                ) 
            },
            leadingIcon = { Icon(Icons.Default.Search, null, tint = NeoPink) },
            modifier = Modifier
                .fillMaxWidth()
                .height(64.dp)
                .border(3.dp, NeoPink, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ToyCard(lang: AppLanguage, toy: ToyProduct, isWishlisted: Boolean, onWishlistToggle: () -> Unit, onBuyClick: () -> Unit) {
    val context = LocalContext.current
    Box {
        // Shadow effect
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
            Column(modifier = Modifier.padding(12.dp)) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .aspectRatio(1f)
                        .border(3.dp, NeoBlack, RoundedCornerShape(24.dp))
                        .background(Color(0xFFE0F2F1), RoundedCornerShape(24.dp))
                ) {
                    GlideImage(
                        model = toy.imageUrl,
                        contentDescription = null,
                        modifier = Modifier.fillMaxSize().padding(12.dp).clip(RoundedCornerShape(16.dp)),
                        contentScale = ContentScale.Fit
                    )
                    IconButton(
                        onClick = onWishlistToggle,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                            .background(Color.White, CircleShape)
                            .border(1.dp, NeoBlack, CircleShape)
                            .size(32.dp)
                    ) {
                        Icon(
                            imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder, 
                            null, 
                            tint = if (isWishlisted) NeoPink else Color.Gray,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                
                Spacer(Modifier.height(12.dp))
                Text(toy.name, fontWeight = FontWeight.Black, fontSize = 18.sp, color = NeoBlack)
                
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        toy.price, 
                        color = NeoPink, 
                        fontWeight = FontWeight.Black, 
                        fontSize = 16.sp,
                        modifier = Modifier.background(NeoPink.copy(alpha = 0.1f), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 2.dp)
                    )
                    Spacer(Modifier.weight(1f))
                    Text(toy.stock, fontSize = 10.sp, fontWeight = FontWeight.Bold, color = NeoGray)
                }

                Spacer(Modifier.height(12.dp))
                
                Button(
                    onClick = {
                        if (toy.isOutOfStock) {
                            Toast.makeText(context, Translations.get("notify_success", lang), Toast.LENGTH_SHORT).show()
                        } else {
                            onBuyClick()
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .border(2.dp, NeoBlack, RoundedCornerShape(12.dp)),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = if (toy.isOutOfStock) NeoBlue else NeoPink
                    )
                ) {
                    Icon(
                        if (toy.isOutOfStock) Icons.Default.NotificationsActive else Icons.Default.ShoppingCart,
                        null,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        Translations.get(if (toy.isOutOfStock) "notify_me" else "buy_now", lang),
                        fontWeight = FontWeight.Black,
                        fontSize = 12.sp
                    )
                }
            }
        }
    }
}

@Composable
fun CheckoutSheetContent(lang: AppLanguage, toy: ToyProduct, onOrderPlaced: (String) -> Unit) {
    var name by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var pincode by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var paymentMethod by remember { mutableStateOf("UPI") }
    val scrollState = rememberScrollState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(24.dp)
            .navigationBarsPadding()
    ) {
        Text(Translations.get("checkout_title", lang), fontSize = 28.sp, fontWeight = FontWeight.Black, color = NeoBlack)
        Spacer(Modifier.height(16.dp))
        
        // Toy Summary Card
        Card(
            modifier = Modifier.fillMaxWidth().border(2.dp, NeoBlack, RoundedCornerShape(20.dp)),
            colors = CardDefaults.cardColors(containerColor = OffWhite)
        ) {
            Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Text(toy.name, fontWeight = FontWeight.Black, modifier = Modifier.weight(1f))
                Text(toy.price, color = NeoPink, fontWeight = FontWeight.Black)
            }
        }
        
        Spacer(Modifier.height(24.dp))
        Text(Translations.get("shipping_details_title", lang), fontWeight = FontWeight.Black, fontSize = 18.sp)
        
        CheckoutField(Translations.get("full_name", lang), Translations.get("your_name", lang), name) { name = it }
        CheckoutField(Translations.get("address", lang), if(lang == AppLanguage.KANNADA) "ಮನೆ ಸಂಖ್ಯೆ, ರಸ್ತೆ, ಪ್ರದೇಶ" else "House No, Street, Area", address) { address = it }
        Row(modifier = Modifier.fillMaxWidth()) {
            Box(modifier = Modifier.weight(1f)) {
                CheckoutField(Translations.get("pincode", lang), "560001", pincode) { pincode = it }
            }
            Spacer(Modifier.width(16.dp))
            Box(modifier = Modifier.weight(1f)) {
                CheckoutField(Translations.get("phone_number", lang), "9876543210", phone) { phone = it }
            }
        }
        
        Spacer(Modifier.height(24.dp))
        Text(Translations.get("payment_method_title", lang), fontWeight = FontWeight.Black, fontSize = 18.sp)
        Spacer(Modifier.height(12.dp))
        
        PaymentOption(Translations.get("upi", lang), paymentMethod == "UPI") { paymentMethod = "UPI" }
        PaymentOption(Translations.get("card", lang), paymentMethod == "Card") { paymentMethod = "Card" }
        PaymentOption(Translations.get("cod", lang), paymentMethod == "COD") { paymentMethod = "COD" }
        
        Spacer(Modifier.height(32.dp))
        
        Button(
            onClick = { onOrderPlaced(paymentMethod) },
            modifier = Modifier.fillMaxWidth().height(64.dp).border(3.dp, NeoBlack, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NeoGreen),
            enabled = name.isNotBlank() && address.isNotBlank() && phone.isNotBlank()
        ) {
            Text("${Translations.get("place_order_btn", lang)} ${toy.price}", fontWeight = FontWeight.Black, fontSize = 18.sp)
        }
        Spacer(Modifier.height(20.dp))
    }
}

@Composable
fun CheckoutField(label: String, placeholder: String, value: String, onValueChange: (String) -> Unit) {
    Column(modifier = Modifier.padding(vertical = 8.dp)) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = 14.sp)
        TextField(
            value = value,
            onValueChange = onValueChange,
            placeholder = { Text(placeholder, color = Color.LightGray) },
            modifier = Modifier.fillMaxWidth().padding(top = 4.dp).border(2.dp, NeoBlack, RoundedCornerShape(12.dp)).clip(RoundedCornerShape(12.dp)),
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
    }
}

@Composable
fun PaymentOption(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .border(2.dp, NeoBlack, RoundedCornerShape(16.dp))
            .clickable { onClick() },
        color = if (isSelected) DarkNavy else Color.White,
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(
                if (isSelected) Icons.Default.RadioButtonChecked else Icons.Default.RadioButtonUnchecked,
                null,
                tint = if (isSelected) Color.White else NeoBlack
            )
            Spacer(Modifier.width(12.dp))
            Text(label, fontWeight = FontWeight.Bold, color = if (isSelected) Color.White else NeoBlack)
        }
    }
}
