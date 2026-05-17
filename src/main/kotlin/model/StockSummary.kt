package model

import kotlinx.serialization.Serializable

@Serializable
data class StockSummary(
    val product_id: String,
    val product_name: String,
    val total_quantity: Int
)