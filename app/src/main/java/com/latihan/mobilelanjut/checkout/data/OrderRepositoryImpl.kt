package com.latihan.mobilelanjut.checkout.data

import com.latihan.mobilelanjut.checkout.domain.CheckoutSummary
import com.latihan.mobilelanjut.checkout.domain.OrderItem
import com.latihan.mobilelanjut.checkout.domain.OrderRepository

data class CheckoutRawData(
    val subTotalIdr: Long,
    val promoCutIdr: Long,
    val grandTotalIdr: Long
)

fun CheckoutRawData.toSummary(): CheckoutSummary {
    return CheckoutSummary(
        subtotal = subTotalIdr,
        discount = promoCutIdr,
        totalPayable = grandTotalIdr
    )
}

class OrderRepositoryImpl : OrderRepository {
    override fun submitOrder(items: List<OrderItem>, promoCode: String?): CheckoutSummary {
        val subtotal = items.sumOf { it.price * it.qty }
        // Kustomisasi kode promo & persentase diskon sendiri (contoh: PINK20 = 20%)
        val cut = if (promoCode == "PINK20") (subtotal * 20) / 100 else 0L
        return CheckoutRawData(
            subTotalIdr = subtotal,
            promoCutIdr = cut,
            grandTotalIdr = subtotal - cut
        ).toSummary()
    }
}