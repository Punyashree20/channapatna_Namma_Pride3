@file:OptIn(ExperimentalMaterial3Api::class)
package com.example.channapatnanammapride.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.channapatnanammapride.data.model.ProcessStep
import com.example.channapatnanammapride.ui.theme.*
import com.example.channapatnanammapride.utils.AppLanguage
import com.example.channapatnanammapride.utils.Translations

@Composable
fun HowItsMadeScreen(lang: AppLanguage = AppLanguage.ENGLISH, onNavigateToMeetMaker: () -> Unit) {
    val context = LocalContext.current
    var selectedStep by remember { mutableStateOf<ProcessStep?>(null) }
    
    val steps = if (lang == AppLanguage.KANNADA) {
        listOf(
            ProcessStep(1, "ಆಲೆ ಮರ ಸಂಗ್ರಹಣೆ", "ಕುಶಲಕರ್ಮಿಗಳು ಮೃದುವಾದ ಮತ್ತು ತಿರುಗಿಸಲು ಸೂಕ್ತವಾದ 'ಆಲೆ ಮರ' (ಐವರಿ ವುಡ್) ಅನ್ನು ಬಳಸುತ್ತಾರೆ.", Icons.Default.Eco, Color(0xFF4CAF50), "ಮರವನ್ನು ಸ್ಥಳೀಯ ಕಾಡುಗಳಿಂದ ಪಡೆಯಲಾಗುತ್ತದೆ. ಇದು ಸುಸ್ಥಿರವಾಗಿದೆ ಮತ್ತು ಸೀಳುವುದಿಲ್ಲ."),
            ProcessStep(2, "ಲೇತ್ ಯಂತ್ರದಲ್ಲಿ ರೂಪಿಸುವುದು", "ಮರವನ್ನು ಲೇತ್ ಯಂತ್ರದ ಮೇಲೆ ತಿರುಗಿಸಲಾಗುತ್ತದೆ ಮತ್ತು ಕುಶಲಕರ್ಮಿಗಳು ಕೆತ್ತನೆ ಮಾಡುತ್ತಾರೆ.", Icons.Default.PrecisionManufacturing, Color(0xFF2196F3), "ಸಾಂಪ್ರದಾಯಿಕ ಲೇತ್‌ಗಳನ್ನು ಬಳಸಲಾಗುತ್ತದೆ."),
            ProcessStep(3, "ನೈಸರ್ಗಿಕ ಬಣ್ಣ ಹಚ್ಚುವುದು", "ಸಾವಯವ ಲಾಕ್ ರೆಸಿನ್ ಮತ್ತು ನೈಸರ್ಗಿಕ ಬಣ್ಣಗಳಿಂದ ರೋಮಾಂಚಕ ಬಣ್ಣಗಳು ಬರುತ್ತವೆ.", Icons.Default.WaterDrop, Color(0xFFF44336), "ಅರಿಸಿನ ಮತ್ತು ಇಂಡಿಗೊ ಬಳಸಲಾಗುತ್ತದೆ."),
            ProcessStep(4, "ತಾಳೆಗರಿಯಿಂದ ಹೊಳಪು", "ಅಂತಿಮವಾಗಿ, ಆಟಿಕೆಗೆ ಹೊಳಪು ನೀಡಲು ಒಣಗಿದ ಕಳ್ಳಿ ಎಲೆಗಳನ್ನು ಬಳಸಲಾಗುತ್ತದೆ.", Icons.Default.AutoAwesome, Color(0xFFFFD100), "ನೈಸರ್ಗಿಕವಾಗಿ ಹೊಳಪು ನೀಡುತ್ತದೆ."),
            ProcessStep(5, "ನಿಖರವಾದ ವಿವರಣೆ", "ಕುಶಲಕರ್ಮಿಗಳು ಆಟಿಕೆಗಳಿಗೆ ಸುಂದರವಾದ ಎಕ್ಸ್‌ಪ್ರೆಶನ್ ನೀಡಲು ಸಣ್ಣ ಬ್ರಷ್‌ಗಳನ್ನು ಬಳಸುತ್ತಾರೆ.", Icons.Default.Brush, Color(0xFFA78BFA), "ಕಣ್ಣುಗಳು ಮತ್ತು ಹೂವಿನ ಮಾದರಿಗಳು."),
            ProcessStep(6, "ಗುಣಮಟ್ಟ ತಪಾಸಣೆ ಮತ್ತು ಪ್ಯಾಕಿಂಗ್", "ಪ್ರತಿ ತುಣುಕನ್ನು ಸುರಕ್ಷತೆಗಾಗಿ ಪರಿಶೀಲಿಸಲಾಗುತ್ತದೆ ಮತ್ತು ಮಕ್ಕಳಿಗಾಗಿ ಪ್ಯಾಕ್ ಮಾಡಲಾಗುತ್ತದೆ.", Icons.Default.Inventory, Color(0xFFF43F5E), "sharp ಎಡ್ಜ್ ಇಲ್ಲದಿರುವುದನ್ನು ಖಚಿತಪಡಿಸಿಕೊಳ್ಳಲಾಗುತ್ತದೆ.")
        )
    } else {
        listOf(
            ProcessStep(1, "Hale Wood Sourcing", "Artisans use 'Aale Mara' (Ivory Wood) which is soft and ideal for turning.", Icons.Default.Eco, Color(0xFF4CAF50), "The wood is sourced from local forests. It's preferred because it's sustainable."),
            ProcessStep(2, "Shaping on Lathe", "The wood is spun on a lathe machine while artisans use chisels to carve shapes.", Icons.Default.PrecisionManufacturing, Color(0xFF2196F3), "Artisans use traditional or electric lathes."),
            ProcessStep(3, "Natural Lac Application", "Vibrant colors come from organic lac resin mixed with natural dyes.", Icons.Default.WaterDrop, Color(0xFFF44336), "Lac is a secretion from insects mixed with turmeric, indigo, etc."),
            ProcessStep(4, "Polishing with Talegari", "Finally, the toy is polished with dried cactus leaves (Talegari) for a glossy finish.", Icons.Default.AutoAwesome, Color(0xFFFFD100), "Provides a chemical-free high-gloss finish."),
            ProcessStep(5, "Intricate Detailing", "Artisans use fine brushes to add beautiful expressions and patterns to the toys.", Icons.Default.Brush, Color(0xFFA78BFA), "Hand-painted details like eyes or floral patterns."),
            ProcessStep(6, "Quality Check & Packing", "Each piece is hand-inspected for safety and packed for its journey.", Icons.Default.Inventory, Color(0xFFF43F5E), "Ensures safety and perfect finish.")
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize().background(SoftCream),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 100.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        item {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    Translations.get("art_of", lang), 
                    fontSize = 28.sp, 
                    fontWeight = FontWeight.Black, 
                    color = NeoBlack
                )
                if (lang == AppLanguage.ENGLISH) {
                    Text("Channapatna", fontSize = 36.sp, fontWeight = FontWeight.Black, color = NeoBlack)
                }
                Spacer(Modifier.height(8.dp))
                Box(modifier = Modifier.width(100.dp).height(4.dp).background(NeoOrange))
                Spacer(Modifier.height(32.dp))
            }
        }

        item {
            VideoPlaceholder(lang) {
                Toast.makeText(context, "Playing tutorial video...", Toast.LENGTH_SHORT).show()
            }
            Spacer(Modifier.height(32.dp))
        }

        items(steps) { step ->
            StepCard(step) {
                selectedStep = step
            }
            Spacer(Modifier.height(16.dp))
        }
        
        item {
            Button(
                onClick = onNavigateToMeetMaker,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .border(3.dp, NeoBlack, RoundedCornerShape(20.dp)),
                shape = RoundedCornerShape(20.dp),
                colors = ButtonDefaults.buttonColors(containerColor = NeoGreen)
            ) {
                Text(
                    if(lang == AppLanguage.KANNADA) "ಕುಶಲಕರ್ಮಿಗಳನ್ನು ಭೇಟಿ ಮಾಡಿ" else "Meet the Artisans", 
                    fontWeight = FontWeight.Black, 
                    fontSize = 18.sp
                )
                Spacer(Modifier.width(8.dp))
                Icon(Icons.Default.ArrowForward, null)
            }
        }
    }

    if (selectedStep != null) {
        ModalBottomSheet(
            onDismissRequest = { selectedStep = null },
            containerColor = Color.White,
            dragHandle = { BottomSheetDefaults.DragHandle(color = NeoBlack) }
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp)
                    .navigationBarsPadding(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Box(
                    modifier = Modifier.size(80.dp).background(selectedStep!!.color.copy(alpha = 0.15f), CircleShape).border(2.dp, selectedStep!!.color, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(selectedStep!!.icon, null, tint = selectedStep!!.color, modifier = Modifier.size(40.dp))
                }
                Spacer(Modifier.height(24.dp))
                Text("${selectedStep!!.id}. ${selectedStep!!.title}", fontSize = 28.sp, fontWeight = FontWeight.Black)
                Spacer(Modifier.height(16.dp))
                
                Box(modifier = Modifier.fillMaxWidth().height(4.dp).background(NeoBlack))
                Spacer(Modifier.height(16.dp))
                
                Text(
                    Translations.get("quick_summary", lang), 
                    fontWeight = FontWeight.Black, fontSize = 20.sp, modifier = Modifier.align(Alignment.Start)
                )
                Text(selectedStep!!.desc, fontSize = 18.sp, fontWeight = FontWeight.Medium, modifier = Modifier.padding(vertical = 12.dp))
                
                Text(
                    Translations.get("detailed_process", lang),
                    fontWeight = FontWeight.Black, fontSize = 20.sp, modifier = Modifier.align(Alignment.Start)
                )
                Text(
                    selectedStep!!.detailedInfo,
                    fontSize = 16.sp, color = NeoGray, fontWeight = FontWeight.Bold, modifier = Modifier.padding(top = 8.dp)
                )
                
                Spacer(Modifier.height(32.dp))
                Button(
                    onClick = { selectedStep = null },
                    modifier = Modifier.size(64.dp).border(3.dp, NeoBlack, CircleShape),
                    shape = CircleShape,
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White)
                ) {
                    Icon(Icons.Default.Close, null, tint = NeoBlack)
                }
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun VideoPlaceholder(lang: AppLanguage, onPlayClick: () -> Unit) {
    Box {
        Box(modifier = Modifier.matchParentSize().offset(x = 6.dp, y = 6.dp).background(NeoBlack, RoundedCornerShape(32.dp)))
        Card(
            modifier = Modifier.fillMaxWidth().height(260.dp).border(3.dp, NeoBlack, RoundedCornerShape(32.dp)),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(containerColor = NeoPink),
            onClick = onPlayClick
        ) {
            Box {
                GlideImage(
                    model = "https://img.youtube.com/vi/q1R2r_Vp0fA/maxresdefault.jpg",
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize().alpha(0.7f)
                )
                Column(modifier = Modifier.fillMaxSize(), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Surface(color = Color.Red, shape = RoundedCornerShape(20.dp), border = androidx.compose.foundation.BorderStroke(2.dp, NeoBlack)) {
                        Row(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp), verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.PlayCircle, null, tint = Color.White)
                            Spacer(Modifier.width(8.dp))
                            Text(
                                Translations.get("watch_process", lang), 
                                color = Color.White, 
                                fontWeight = FontWeight.Black
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun StepCard(step: ProcessStep, onClick: () -> Unit) {
    Box {
        Box(modifier = Modifier.matchParentSize().offset(x = 4.dp, y = 4.dp).background(NeoBlack, RoundedCornerShape(24.dp)))
        Card(
            modifier = Modifier.fillMaxWidth().border(3.dp, NeoBlack, RoundedCornerShape(24.dp)),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            onClick = onClick
        ) {
            Row(modifier = Modifier.padding(20.dp), verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.size(64.dp).background(step.color.copy(alpha = 0.15f), RoundedCornerShape(16.dp)).border(2.dp, step.color, RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(step.icon, null, tint = step.color, modifier = Modifier.size(32.dp))
                }
                Spacer(Modifier.width(16.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text("${step.id}. ${step.title}", fontSize = 20.sp, fontWeight = FontWeight.Black, color = NeoBlack)
                    Text(step.desc.take(40) + "...", fontSize = 14.sp, color = NeoGray, fontWeight = FontWeight.Bold)
                }
                IconButton(
                    onClick = onClick,
                    modifier = Modifier.size(44.dp).background(Color.White, CircleShape).border(2.dp, NeoBlack, CircleShape)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowForward, null, tint = NeoBlack)
                }
            }
        }
    }
}
