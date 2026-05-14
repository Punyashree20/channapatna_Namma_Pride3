@file:OptIn(ExperimentalGlideComposeApi::class)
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.channapatnanammapride.data.model.Artisan
import com.example.channapatnanammapride.ui.viewmodel.MainViewModel
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.DataRepository
import com.example.channapatnanammapride.utils.Translations

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MeetMakerScreen(lang: AppLanguage = AppLanguage.ENGLISH, viewModel: MainViewModel, onNavigateToScanner: () -> Unit) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var selectedArtisan by remember { mutableStateOf<Artisan?>(null) }

    val artisans = DataRepository.artisans
    
    Column(modifier = Modifier.fillMaxSize().background(SoftCream)) {
        MakerHeader(lang, selectedTab, viewModel.artisanFavoriteCount) { selectedTab = it }
        
        if (selectedTab == 0) {
            ArtisansList(lang, viewModel, artisans) { artisan ->
                selectedArtisan = artisan
            }
        } else {
            MapViewPlaceholder(lang, artisans) {
                val gmmIntentUri = android.net.Uri.parse("geo:12.6518,77.2006?z=14&q=Channapatna+Workshops")
                val mapIntent = android.content.Intent(android.content.Intent.ACTION_VIEW, gmmIntentUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                context.startActivity(mapIntent)
            }
        }
    }

    if (selectedArtisan != null) {
        ModalBottomSheet(
            onDismissRequest = { selectedArtisan = null },
            containerColor = Color.White,
            dragHandle = { BottomSheetDefaults.DragHandle(color = NeoBlack) }
        ) {
            ArtisanDetailContent(
                lang = lang,
                artisan = selectedArtisan!!,
                onClose = { selectedArtisan = null },
                onNavigateToScanner = onNavigateToScanner
            )
        }
    }
}

@Composable
fun ArtisanDetailContent(lang: AppLanguage, artisan: Artisan, onClose: () -> Unit, onNavigateToScanner: () -> Unit) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(scrollState)
            .padding(24.dp)
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier.size(120.dp).border(4.dp, NeoBlack, CircleShape).clip(CircleShape)
        ) {
            GlideImage(model = artisan.imageUrl, contentDescription = null, contentScale = ContentScale.Crop)
        }
        Spacer(Modifier.height(16.dp))
        Text(if(lang == AppLanguage.KANNADA) artisan.knName else artisan.name, fontSize = 32.sp, fontWeight = FontWeight.Black)
        Text(if(lang == AppLanguage.KANNADA) "ಶ್ರೀ ಕಾವೇರಿ ಹ್ಯಾಂಡಿಕ್ರಾಫ್ಟ್ಸ್" else "Sri Kaveri Handicrafts", color = NeoGray, fontWeight = FontWeight.Bold)
        
        Spacer(Modifier.height(12.dp))
        
        // Rating Stars
        Row(verticalAlignment = Alignment.CenterVertically) {
            repeat(5) { index ->
                val tint = if (index < artisan.rating.toInt()) NeoYellow else Color.LightGray
                Icon(Icons.Default.Star, null, tint = tint, modifier = Modifier.size(24.dp))
            }
            Spacer(Modifier.width(8.dp))
            Text("(${artisan.rating})", fontWeight = FontWeight.Black, fontSize = 16.sp)
        }
        
        Spacer(Modifier.height(24.dp))
        
        Row(horizontalArrangement = Arrangement.Center) {
            DetailChip(Icons.Default.Build, if(lang == AppLanguage.KANNADA) "${Translations.get("specialty", lang)}: ${artisan.knSpecialty}" else artisan.specialty, NeoBlue)
            Spacer(Modifier.width(12.dp))
            DetailChip(Icons.Default.Schedule, if(lang == AppLanguage.KANNADA) "${Translations.get("experience", lang)}: ${artisan.knExperience}" else artisan.experience, NeoGreen)
        }
        
        Spacer(Modifier.height(24.dp))
        Text(Translations.get("artisan_story", lang), fontWeight = FontWeight.Black, fontSize = 20.sp, modifier = Modifier.align(Alignment.Start))
        Box(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp).height(2.dp).background(NeoBlack))
        
        Text(
            if(lang == AppLanguage.KANNADA) artisan.knAbout else artisan.about,
            fontSize = 16.sp, color = NeoBlack, fontWeight = FontWeight.Medium, lineHeight = 24.sp
        )
        
        Spacer(Modifier.height(24.dp))
        
        // UPI ID Section
        Surface(
            modifier = Modifier.fillMaxWidth().border(2.dp, NeoPurple, RoundedCornerShape(16.dp)),
            color = NeoPurple.copy(alpha = 0.05f),
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Payment, null, tint = NeoPurple)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text(Translations.get("upi_id", lang), fontSize = 12.sp, fontWeight = FontWeight.Bold, color = NeoGray)
                    Text(artisan.upiId, fontWeight = FontWeight.Black, color = NeoPurple)
                }
                Spacer(Modifier.weight(1f))
                IconButton(onClick = onNavigateToScanner) {
                    Icon(Icons.Default.QrCode, null, tint = NeoPurple)
                }
            }
        }
        
        Spacer(Modifier.height(32.dp))
        
        Button(
            onClick = {
                val gmmIntentUri = android.net.Uri.parse("google.navigation:q=${artisan.latitude},${artisan.longitude}")
                val mapIntent = android.content.Intent(android.content.Intent.ACTION_VIEW, gmmIntentUri)
                mapIntent.setPackage("com.google.android.apps.maps")
                onClose()
                context.startActivity(mapIntent)
            },
            modifier = Modifier.fillMaxWidth().height(64.dp).border(3.dp, NeoBlack, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NeoYellow)
        ) {
            Icon(Icons.Default.NearMe, null, tint = NeoBlack)
            Spacer(Modifier.width(12.dp))
            Text(Translations.get("get_directions", lang), color = NeoBlack, fontWeight = FontWeight.Black)
        }
        
        Spacer(Modifier.height(16.dp))
        
        Button(
            onClick = onClose,
            modifier = Modifier.fillMaxWidth().height(64.dp).border(3.dp, NeoBlack, RoundedCornerShape(20.dp)),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NeoPink)
        ) {
            Icon(Icons.Default.Storefront, null)
            Spacer(Modifier.width(12.dp))
            Text(Translations.get("browse_catalog", lang), fontWeight = FontWeight.Black)
        }
        
        Spacer(Modifier.height(32.dp))
    }
}

@Composable
fun DetailChip(icon: ImageVector, text: String, color: Color) {
    Surface(
        modifier = Modifier.border(2.dp, color, RoundedCornerShape(12.dp)),
        color = color.copy(alpha = 0.1f),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = color, modifier = Modifier.size(16.dp))
            Spacer(Modifier.width(6.dp))
            Text(text, color = NeoBlack, fontWeight = FontWeight.Black, fontSize = 12.sp)
        }
    }
}

@Composable
fun MakerHeader(lang: AppLanguage, selectedTab: Int, favoriteCount: Int, onTabSelected: (Int) -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
        shape = RoundedCornerShape(32.dp),
        colors = CardDefaults.cardColors(containerColor = NeoGreen)
    ) {
        Column(modifier = Modifier.padding(24.dp)) {
            Text(
                Translations.get("workshop_map", lang), 
                color = Color.White, 
                fontSize = 32.sp, 
                fontWeight = FontWeight.Black,
                lineHeight = 36.sp
            )
            Text(
                Translations.get("visit_masters", lang), 
                color = Color.White, 
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            
            Spacer(Modifier.height(24.dp))
            
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(NeoGreen.copy(alpha = 0.5f), RoundedCornerShape(20.dp))
                    .border(2.dp, Color.White.copy(alpha = 0.3f), RoundedCornerShape(20.dp))
                    .padding(4.dp)
            ) {
                TabButton(
                    text = Translations.get("artisans", lang), 
                    icon = Icons.Default.People, 
                    isSelected = selectedTab == 0,
                    modifier = Modifier.weight(1f)
                ) { onTabSelected(0) }
                
                TabButton(
                    text = Translations.get("map", lang), 
                    icon = Icons.Default.Map, 
                    isSelected = selectedTab == 1,
                    modifier = Modifier.weight(1f)
                ) { onTabSelected(1) }
            }
            
            Spacer(Modifier.height(16.dp))
            
            Row(verticalAlignment = Alignment.CenterVertically) {
                 Surface(
                     color = Color.White,
                     shape = RoundedCornerShape(12.dp),
                     border = androidx.compose.foundation.BorderStroke(2.dp, NeoBlack),
                     modifier = Modifier.height(36.dp)
                 ) {
                     Row(modifier = Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                         Text(Translations.get("all", lang), fontWeight = FontWeight.Black, fontSize = 12.sp)
                     }
                 }
                 Spacer(Modifier.width(8.dp))
                 Surface(
                     color = Color.Transparent,
                     shape = RoundedCornerShape(12.dp),
                     border = androidx.compose.foundation.BorderStroke(1.dp, Color.White.copy(alpha = 0.5f)),
                     modifier = Modifier.height(36.dp)
                 ) {
                     Row(modifier = Modifier.padding(horizontal = 12.dp), verticalAlignment = Alignment.CenterVertically) {
                         Icon(Icons.Default.FavoriteBorder, null, tint = Color.White, modifier = Modifier.size(16.dp))
                         Spacer(Modifier.width(4.dp))
                         Text(Translations.get("favorites", lang), color = Color.White, fontWeight = FontWeight.Bold, fontSize = 12.sp)
                         if (favoriteCount > 0) {
                             Spacer(Modifier.width(4.dp))
                             Box(modifier = Modifier.background(NeoPink, CircleShape).padding(horizontal = 6.dp)) {
                                 Text("$favoriteCount", color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Black)
                             }
                         }
                     }
                 }
                 Spacer(Modifier.weight(1f))
                 Icon(Icons.Default.StarBorder, null, tint = Color.White.copy(alpha = 0.7f))
            }
        }
    }
}

@Composable
fun TabButton(text: String, icon: ImageVector, isSelected: Boolean, modifier: Modifier, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = modifier.height(56.dp),
        shape = RoundedCornerShape(16.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected) Color.White else Color.Transparent,
            contentColor = if (isSelected) NeoBlack else Color.White
        ),
        border = if (isSelected) androidx.compose.foundation.BorderStroke(2.dp, NeoBlack) else null,
        elevation = null
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Text(text, fontWeight = FontWeight.Black)
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ArtisansList(lang: AppLanguage, viewModel: MainViewModel, artisans: List<Artisan>, onArtisanClick: (Artisan) -> Unit) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 0.dp, bottom = 100.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalArrangement = Arrangement.spacedBy(24.dp),
        modifier = Modifier.fillMaxSize()
    ) {
        items(artisans) { artisan ->
            val isFav = viewModel.isArtisanFavorite(artisan.name)
            Card(
                modifier = Modifier
                    .aspectRatio(0.85f)
                    .border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
                shape = RoundedCornerShape(32.dp),
                onClick = { onArtisanClick(artisan) }
            ) {
                Box {
                    GlideImage(
                        model = artisan.imageUrl,
                        contentDescription = null,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .fillMaxSize()
                            .border(6.dp, if (artisan.name.length % 2 == 0) NeoBlue else NeoPink, RoundedCornerShape(32.dp))
                    )
                    
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .fillMaxWidth()
                            .background(NeoBlack.copy(alpha = 0.7f))
                            .padding(8.dp)
                    ) {
                        Column {
                            Text(if(lang == AppLanguage.KANNADA) artisan.knName else artisan.name, color = Color.White, fontWeight = FontWeight.Black, fontSize = 14.sp)
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Star, null, tint = NeoYellow, modifier = Modifier.size(12.dp))
                                Spacer(Modifier.width(4.dp))
                                Text(artisan.rating.toString(), color = Color.White, fontSize = 10.sp, fontWeight = FontWeight.Bold)
                                Spacer(Modifier.width(8.dp))
                                Text(if(lang == AppLanguage.KANNADA) "${artisan.knExperience}${Translations.get("exp_suffix", lang)}" else artisan.experience, color = Color.White, fontSize = 10.sp)
                            }
                        }
                    }

                    IconButton(
                        onClick = { viewModel.toggleArtisanFavorite(artisan.name) },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                            .background(Color.White, CircleShape)
                            .border(2.dp, NeoBlack, CircleShape)
                            .size(36.dp)
                    ) {
                        Icon(
                            imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder, 
                            null, 
                            tint = if (isFav) NeoPink else Color.Gray, 
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun MapViewPlaceholder(lang: AppLanguage, artisans: List<Artisan>, onMapClick: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(start = 16.dp, end = 16.dp, top = 0.dp, bottom = 100.dp)
            .border(3.dp, NeoBlack, RoundedCornerShape(32.dp))
            .clip(RoundedCornerShape(32.dp))
            .background(Color.LightGray)
            .clickable { onMapClick() }
    ) {
        // Construct markers for all artisans
        val markerStrings = artisans.joinToString("") { artisan ->
            "&markers=color:red%7Clabel:${artisan.name.take(1)}%7C${artisan.latitude},${artisan.longitude}"
        }
        
        val staticMapUrl = "https://maps.googleapis.com/maps/api/staticmap?center=12.6518,77.2006&zoom=14&size=800x800$markerStrings&key=YOUR_API_KEY"

        // Simple Static Map Image for Channapatna with multiple markers
        GlideImage(
            model = staticMapUrl,
            contentDescription = "Map of Channapatna",
            modifier = Modifier.fillMaxSize().graphicsLayer { alpha = 0.8f },
            contentScale = ContentScale.Crop
        )
        
        Column(
            modifier = Modifier.align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(Icons.Default.LocationOn, null, tint = NeoPink, modifier = Modifier.size(48.dp))
            Spacer(Modifier.height(8.dp))
            Text(
                if(lang == AppLanguage.KANNADA) "ಚನ್ನಪಟ್ಟಣ ಕಾರ್ಯಾಗಾರಗಳು" else "Channapatna Workshops", 
                textAlign = TextAlign.Center, 
                fontWeight = FontWeight.Black,
                color = NeoBlack,
                fontSize = 18.sp
            )
            Text(
                Translations.get("map_view_click", lang), 
                textAlign = TextAlign.Center, 
                fontWeight = FontWeight.Bold,
                color = NeoGray,
                fontSize = 12.sp
            )
        }
    }
}
