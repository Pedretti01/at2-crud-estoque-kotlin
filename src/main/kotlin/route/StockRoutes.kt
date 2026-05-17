package route

import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import model.StockItem
import service.StockService

fun Route.stockRoutes() {

    val service = StockService()

    route("/stock") {

        get {

            val stock = service.getAllStock()

            call.respond(HttpStatusCode.OK, stock)
        }

        get("/summary") {

            val summary = service.getStockSummary()

            call.respond(HttpStatusCode.OK, summary)
        }

        get("/{id}") {

            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "ID inválido")
                return@get
            }

            val stock = service.getStockById(id)

            if (stock == null) {
                call.respond(HttpStatusCode.NotFound, "Item não encontrado")
            } else {
                call.respond(HttpStatusCode.OK, stock)
            }
        }

        post {

            val stock = call.receive<StockItem>()

            val created = service.createStock(stock)

            call.respond(HttpStatusCode.Created, created)
        }

        put("/{id}") {

            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "ID inválido")
                return@put
            }

            val stock = call.receive<StockItem>()

            val updated = service.updateStock(id, stock)

            if (updated == null) {
                call.respond(HttpStatusCode.NotFound, "Item não encontrado")
            } else {
                call.respond(HttpStatusCode.OK, updated)
            }
        }

        delete("/{id}") {

            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "ID inválido")
                return@delete
            }

            val deleted = service.deleteStock(id)

            if (!deleted) {
                call.respond(HttpStatusCode.NotFound, "Item não encontrado")
            } else {
                call.respond(HttpStatusCode.NoContent)
            }
        }
    }
}