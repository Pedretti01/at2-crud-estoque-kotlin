package model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: String? = null,
    val name: String,
    val description: String? = null,
    val sku: String,
    val category: String? = null,
    val created_at: String? = null,
    val updated_at: String? = null
)
