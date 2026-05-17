package service

import config.SupabaseConfig
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import model.Product


class ProductService {

    private val client = SupabaseConfig.client

    suspend fun getAllProducts(): List<Product> {
        return client
            .from("products")
            .select {
                order("created_at", Order.DESCENDING)
            }
            .decodeAs<List<Product>>()
    }

    suspend fun createProduct(product: Product): Product {
        return client
            .from("products")
            .insert(product) {
                select()
            }
            .decodeAs<List<Product>>()
            .first()
    }

    suspend fun getProductById(id: String): Product? {
        return client
            .from("products")
            .select {
                filter {
                    eq("id", id)
                }
            }
            .decodeAs<List<Product>>()
            .firstOrNull()
    }

    suspend fun updateProduct(id: String, product: Product): Product? {

        val updatedList = client
            .from("products")
            .update(
                {
                    set("name", product.name)
                    set("description", product.description)
                    set("sku", product.sku)
                    set("category", product.category)
                }
            ) {
                filter {
                    eq("id", id)
                }

                select()
            }
            .decodeAs<List<Product>>()

        return updatedList.firstOrNull()
    }

    suspend fun deleteProduct(id: String): Boolean {

        val existing = getProductById(id) ?: return false

        client
            .from("products")
            .delete {
                filter {
                    eq("id", id)
                }
            }

        return true
    }
}
