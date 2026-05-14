package com.example.channapatnanammapride.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.NearMe
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.channapatnanammapride.data.model.Artisan
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.DataRepository
import com.example.channapatnanammapride.utils.Translations

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun VerifyToyScreen(username: String = "GUEST", lang: AppLanguage = AppLanguage.ENGLISH) {
    val context = LocalContext.current
    val focusManager = LocalFocusManager.current
    val keyboardController = androidx.compose.ui.platform.LocalSoftwareKeyboardController.current
    val scope = rememberCoroutineScope()
    
    var toyId by remember { mutableStateOf("") }
    var resultArtisan by remember { mutableStateOf<Artisan?>(null) }
    var hasAttempted by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftCream)
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = NeoBlue)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    "${Translations.get("welcome_back", lang)}, ${Translations.transliterate(username.uppercase(), lang)}!",
                    color = NeoYellow, 
                    fontSize = 14.sp, 
                    fontWeight = FontWeight.Black
                )
                Text(
                    Translations.get("verify_title", lang), 
                    color = Color.White, 
                    fontSize = 32.sp, 
                    fontWeight = FontWeight.Black
                )
                Text(
                    Translations.get("verify_desc", lang), 
                    color = Color.White, 
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(Modifier.height(32.dp))
                
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    TextField(
                        value = toyId,
                        onValueChange = { toyId = it },
                        placeholder = { 
                            Text(
                                if(lang == AppLanguage.KANNADA) "ಉದಾ: 123456" else "e.g., 123456", 
                                color = Color.Gray
                            ) 
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(64.dp)
                            .border(3.dp, NeoBlack, RoundedCornerShape(16.dp))
                            .clip(RoundedCornerShape(16.dp)),
                        colors = TextFieldDefaults.colors(
                            focusedContainerColor = Color.White,
                            unfocusedContainerColor = Color.White,
                            focusedIndicatorColor = Color.Transparent,
                            unfocusedIndicatorColor = Color.Transparent
                        ),
                        singleLine = true
                    )
                    Spacer(Modifier.width(12.dp))
                    Button(
                        onClick = { 
                            keyboardController?.hide()
                            focusManager.clearFocus()
                            isLoading = true
                            
                            // Try to get from Firebase first
                            val db = com.google.firebase.firestore.FirebaseFirestore.getInstance()
                            db.collection("toys").document(toyId).get()
                                .addOnSuccessListener { doc ->
                                    isLoading = false
                                    if (doc.exists()) {
                                        resultArtisan = Artisan(
                                            id = toyId,
                                            name = doc.getString("name") ?: "",
                                            knName = doc.getString("name") ?: "",
                                            rating = 4.9f,
                                            experience = "25 Years",
                                            knExperience = "೨೫ ವರ್ಷ",
                                            about = doc.getString("story") ?: "",
                                            knAbout = doc.getString("story") ?: "",
                                            specialty = doc.getString("artisan") ?: "Mr. Srinivas",
                                            knSpecialty = doc.getString("artisan") ?: "ಮಿ. ಶ್ರೀನಿವಾಸ್",
                                            imageUrl = doc.getString("image") ?: "https://images.unsplash.com/photo-1507003211169-0a1dd7228f2d?q=80&w=400&auto=format&fit=crop",
                                            upiId = ""
                                        )
                                        hasAttempted = true
                                    } else {
                                        // Fallback to local if not in cloud
                                        val found = DataRepository.getArtisanByToyId(toyId)
                                        resultArtisan = found
                                        hasAttempted = true
                                        if (found == null) {
                                            Toast.makeText(context, Translations.get("toy_id_not_found", lang), Toast.LENGTH_SHORT).show()
                                        }
                                    }
                                }
                                .addOnFailureListener {
                                    isLoading = false
                                    // Fallback to local on error
                                    val found = DataRepository.getArtisanByToyId(toyId)
                                    resultArtisan = found
                                    hasAttempted = true
                                }
                        },
                        modifier = Modifier
                            .height(64.dp)
                            .border(3.dp, NeoBlack, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = NeoYellow)
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp), color = NeoBlack)
                        } else {
                            Text(
                                Translations.get("verify_now", lang), 
                                color = NeoBlack, 
                                fontWeight = FontWeight.Black, 
                                fontSize = 16.sp
                            )
                        }
                    }
                }
                
                Spacer(Modifier.height(16.dp))
                Text(
                    Translations.get("try_ids", lang),
                    modifier = Modifier.fillMaxWidth(),
                    textAlign = TextAlign.Center,
                    color = Color.White.copy(alpha = 0.7f),
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        if (resultArtisan != null) {
            Spacer(Modifier.height(24.dp))
            VerifyResultCard(lang, resultArtisan!!)
        } else if (hasAttempted && toyId.isNotEmpty()) {
             Spacer(Modifier.height(48.dp))
             Text(
                 Translations.get("invalid_id", lang),
                 textAlign = TextAlign.Center,
                 color = NeoPink,
                 fontSize = 18.sp,
                 fontWeight = FontWeight.Black
             )
        } else {
             Spacer(Modifier.height(48.dp))
             Text(
                 Translations.get("toy_story_desc", lang),
                 textAlign = TextAlign.Center,
                 color = NeoGray,
                 fontSize = 18.sp,
                 fontWeight = FontWeight.Bold,
                 lineHeight = 24.sp
             )
        }
        
        Spacer(Modifier.height(100.dp))
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun VerifyResultCard(lang: AppLanguage, artisan: Artisan) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFFFF9C4)) // Pale Yellow
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            // Toy Name Heading
            Text(
                if(lang == AppLanguage.KANNADA) artisan.knName else artisan.name, 
                fontSize = 28.sp, 
                fontWeight = FontWeight.Black, 
                color = NeoBlack,
                modifier = Modifier.padding(bottom = 16.dp)
            )
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                // Profile Image
                Box(
                    modifier = Modifier
                        .size(80.dp)
                        .border(2.dp, NeoBlack, CircleShape)
                        .clip(CircleShape)
                        .background(Color.White)
                ) {
                     GlideImage(
                        model = artisan.imageUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                     )
                }
                Spacer(Modifier.width(16.dp))
                Column {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(Translations.get("made_with", lang), color = NeoOrange, fontSize = 14.sp, fontWeight = FontWeight.Black)
                        Text("❤️", fontSize = 14.sp)
                        Text(Translations.get("by", lang), color = NeoOrange, fontSize = 14.sp, fontWeight = FontWeight.Black)
                    }
                    Text(
                        if(lang == AppLanguage.KANNADA) artisan.knSpecialty else artisan.specialty, 
                        fontSize = 22.sp, 
                        fontWeight = FontWeight.Black, 
                        color = NeoBlack
                    )
                    Row {
                        repeat(5) { index ->
                            val tint = if (index < artisan.rating.toInt()) NeoYellow else Color.Gray.copy(alpha = 0.3f)
                            Icon(Icons.Default.Star, null, tint = tint, modifier = Modifier.size(24.dp))
                        }
                    }
                }
            }
            
            Spacer(Modifier.height(24.dp))
            Text(
                "${Translations.get("experience", lang)}: ${if(lang == AppLanguage.KANNADA) artisan.knExperience else artisan.experience}",
                color = NeoBlack,
                fontSize = 14.sp,
                fontWeight = FontWeight.Black,
                modifier = Modifier.background(NeoGreen.copy(alpha = 0.1f), RoundedCornerShape(8.dp)).padding(horizontal = 8.dp, vertical = 4.dp)
            )
            Spacer(Modifier.height(12.dp))
            Text(
                if(lang == AppLanguage.KANNADA) artisan.knAbout else artisan.about,
                color = NeoBlack,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium,
                lineHeight = 24.sp
            )
            
            Spacer(Modifier.height(24.dp))
            
            val context = LocalContext.current
            Button(
                onClick = {
                    val gmmIntentUri = android.net.Uri.parse("google.navigation:q=${artisan.latitude},${artisan.longitude}")
                    val mapIntent = android.content.Intent(android.content.Intent.ACTION_VIEW, gmmIntentUri)
                    mapIntent.setPackage("com.google.android.apps.maps")
                    context.startActivity(mapIntent)
                },
                modifier = Modifier.fillMaxWidth().height(56.dp).border(2.dp, NeoBlack, RoundedCornerShape(16.dp)),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NeoYellow)
            ) {
                Icon(Icons.Default.NearMe, null, tint = NeoBlack)
                Spacer(Modifier.width(8.dp))
                Text(Translations.get("get_directions", lang), color = NeoBlack, fontWeight = FontWeight.Black)
            }
        }
    }
}
