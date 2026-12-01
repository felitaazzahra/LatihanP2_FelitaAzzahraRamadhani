package com.latihan.mobilelanjut

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.latihan.mobilelanjut.checkout.presentation.CheckoutScreen
import com.latihan.mobilelanjut.ui.theme.LatihanP2_FelitaAzzahraRamadhaniTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LatihanP2_FelitaAzzahraRamadhaniTheme {
                CheckoutScreen()
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CheckoutScreenPreview() {
    LatihanP2_FelitaAzzahraRamadhaniTheme {
        CheckoutScreen()
    }
}