package service

import config.SupabaseConfig
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import model.StockItem
import model.StockSummary

class StockService {

    private val client = SupabaseConfig.client

    suspend fun getAllStock(): List<StockItem> {
        return client
            .from("stock_items")
            .select {
                order("updated_at", Order.DESCENDING)
            }
            .decodeAs<List<StockItem>>()
    }

    suspend fun getStockById(id: String): StockItem? {
        return client
            .from("stock_items")
            .select {
                filter {
                    eq("id", id)
                }
            }
            .decodeAs<List<StockItem>>()
            .firstOrNull()
    }

    suspend fun createStock(stock: StockItem): StockItem {
        return client
            .from("stock_items")
            .insert(stock) {
                select()
            }
            .decodeAs<List<StockItem>>()
            .first()
    }

    suspend fun updateStock(id: String, stock: StockItem): StockItem? {

        val updatedList = client
            .from("stock_items")
            .update(
                {
                    set("product_id", stock.product_id)
                    set("quantity", stock.quantity)
                    set("unit_price", stock.unit_price)
                    set("location", stock.location)
                }
            ) {
                filter {
                    eq("id", id)
                }

                select()
            }
            .decodeAs<List<StockItem>>()

        return updatedList.firstOrNull()
    }

    suspend fun deleteStock(id: String): Boolean {

        val existing = getStockById(id) ?: return false

        client
            .from("stock_items")
            .delete {
                filter {
                    eq("id", id)
                }
            }

        return true
    }

    suspend fun getStockSummary(): List<StockSummary> {
        return client
            .from("stock_summary")
            .select()
            .decodeAs<List<StockSummary>>()
    }
}