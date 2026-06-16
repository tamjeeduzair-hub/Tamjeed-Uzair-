package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.*

@Composable
fun MainLayoutScreen() {
    // This will hold Bottom Navigation and the current view.
}

@Composable
fun SpinWheelScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Spin & Earn", color = TextPrimary, fontSize = 32.sp, fontWeight = FontWeight.Bold)
        Text("2 Free Spins Remaining", color = GoldAccent, fontSize = 16.sp)
        
        Spacer(modifier = Modifier.height(48.dp))
        
        // Mock Wheel
        Box(
            modifier = Modifier
                .size(240.dp)
                .clip(RoundedCornerShape(120.dp))
                .background(CardBackground),
            contentAlignment = Alignment.Center
        ) {
            Text("SPIN", color = GoldAccent, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }
        
        Spacer(modifier = Modifier.height(48.dp))
        
        Button(
            onClick = { /* Spin Action */ },
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp)
                .clip(RoundedCornerShape(12.dp)),
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
        ) {
            Text("Spin Now", color = TextPrimary, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun WithdrawScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Withdraw Funds", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(32.dp))
        
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CardBackground)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("JazzCash / Easypaisa", color = GoldLight, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                Text("Minimum Withdrawal: 500 Coins", color = TextSecondary)
            }
        }
    }
}

@Composable
fun ProfileScreen() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(modifier = Modifier.size(100.dp).clip(RoundedCornerShape(50.dp)).background(GreenSecondary))
        Spacer(modifier = Modifier.height(16.dp))
        Text("User WTE", color = TextPrimary, fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Text("user@example.com", color = TextSecondary)
        
        Spacer(modifier = Modifier.height(32.dp))
        
        Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = CardBackground)) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Referral Code: WTE786", color = GoldAccent, fontWeight = FontWeight.Bold)
            }
        }
    }
}
