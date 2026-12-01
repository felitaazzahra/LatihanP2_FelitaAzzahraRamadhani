package com.latihan.mobilelanjut.checkout.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.latihan.mobilelanjut.checkout.data.OrderRepositoryImpl
import com.latihan.mobilelanjut.checkout.domain.OrderItem
import com.latihan.mobilelanjut.checkout.domain.ProcessCheckoutUseCase

@Composable
fun CheckoutScreen() {
    // Palet warna pink pilihan
    val pinkPrimary = Color(0xFFD81B60)
    val pinkSoftBg = Color(0xFFFCE4EC)
    val screenBg = Color(0xFFFFF8FA)

    val useCase = remember { ProcessCheckoutUseCase(OrderRepositoryImpl()) }

    // Minimal 3 item produk tema usaha sendiri
    val items = remember {
        listOf(
            OrderItem("1", "Polaroid Frame Pink Set", 45_000L, 1),
            OrderItem("2", "Custom Twibbon & Sticker Pack", 25_000L, 2),
            OrderItem("3", "Pastel Notebook A5", 35_000L, 1)
        )
    }

    var promoInput by remember { mutableStateOf("") }
    var summary by remember { mutableStateOf(useCase(items, null)) }
    var promoStatusText by remember {
        mutableStateOf("Belum ada kode promo diterapkan. Coba kode: PINK20")
    }
    var isPromoValid by remember { mutableStateOf(false) }

    val scrollState = rememberScrollState()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = screenBg
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(scrollState)
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Kartu Identitas Mahasiswa
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = pinkPrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.fillMaxWidth().padding(16.dp)) {
                    Text(
                        text = "Felita Azzahra Ramadhani · Kelas RPL-5A",
                        color = Color.White,
                        fontWeight = FontWeight.Bold,
                        fontSize = 15.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Simulasi Checkout Terstruktur (Domain · Data · Presentation)",
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 12.sp
                    )
                }
            }

            // Daftar Item Pesanan
            items.forEach { item ->
                ElevatedCard(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.elevatedCardColors(containerColor = Color.White),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "${item.name} (x${item.qty})",
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF1E293B),
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "Rp ${item.price * item.qty}",
                            color = pinkPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            // Input Kode Promo
            OutlinedTextField(
                value = promoInput,
                onValueChange = { promoInput = it },
                label = { Text("Kode Promo (coba: PINK20)") },
                singleLine = true,
                shape = RoundedCornerShape(12.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = pinkPrimary,
                    focusedLabelColor = pinkPrimary,
                    cursorColor = pinkPrimary
                ),
                modifier = Modifier.fillMaxWidth()
            )

            // Tombol Hitung Total Pembayaran
            Button(
                onClick = {
                    val cleanCode = promoInput.trim().uppercase()
                    summary = useCase(items, promoInput)
                    if (cleanCode.isEmpty()) {
                        isPromoValid = false
                        promoStatusText = "Status Promo: Tidak memakai kode promo (diskon Rp 0)"
                    } else if (cleanCode == "PINK20") {
                        isPromoValid = true
                        promoStatusText = "Status Promo: Kode PINK20 valid! Diskon 20% diterapkan"
                    } else {
                        isPromoValid = false
                        promoStatusText = "Status Promo: Kode '$cleanCode' tidak berlaku"
                    }
                },
                colors = ButtonDefaults.buttonColors(containerColor = pinkPrimary),
                shape = RoundedCornerShape(12.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(48.dp)
            ) {
                Text(
                    text = "Hitung Total Pembayaran",
                    fontWeight = FontWeight.SemiBold,
                    color = Color.White
                )
            }

            // Kartu Ringkasan Pembayaran & Status Promo
            Card(
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = pinkSoftBg),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = "Subtotal: Rp ${summary.subtotal}",
                        fontSize = 14.sp,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "Diskon  : Rp ${summary.discount}",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Medium,
                        color = pinkPrimary
                    )
                    Text(
                        text = "Total   : Rp ${summary.totalPayable}",
                        fontWeight = FontWeight.Bold,
                        fontSize = 17.sp,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = promoStatusText,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (isPromoValid) Color(0xFF0F766E) else Color(0xFFB91C1C),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }
    }
}