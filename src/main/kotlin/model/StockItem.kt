package model

import kotlinx.serialization.Serializable

@Serializable
data class StockItem(
    val id: String? = null,
    val product_id: String,
    val quantity: Int,
    val unit_price: Double,
    val location: String? = null,
    val updated_at: String? = null
)