package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun WatchAdsScreen() {
    var isLoadingAd by remember { mutableStateOf(false) }
    var loadedAd by remember { mutableStateOf(false) }
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth().aspectRatio(1f),
            colors = CardDefaults.cardColors(containerColor = CardBackground)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                if (isLoadingAd) {
                    CircularProgressIndicator(color = GoldAccent)
                } else if (loadedAd) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Icon(Icons.Filled.PlayArrow, contentDescription = null, tint = GreenPrimary, modifier = Modifier.size(64.dp))
                        Text("Ad is playing...", color = TextPrimary, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Ready to watch", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                        Text("Earn 20 - 30 Coins", color = GoldAccent, fontSize = 16.sp)
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Button(
            onClick = { isLoadingAd = true },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(12.dp)),
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary),
            enabled = !isLoadingAd && !loadedAd
        ) {
            Text("Watch Ad", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }

    LaunchedEffect(isLoadingAd) {
        if (isLoadingAd) {
            delay(2000)
            isLoadingAd = false
            loadedAd = true
            delay(5000)
            loadedAd = false
        }
    }
}
