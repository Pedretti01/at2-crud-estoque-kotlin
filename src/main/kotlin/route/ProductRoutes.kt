package route

import io.ktor.http.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import model.Product
import service.ProductService

fun Route.productRoutes() {

    val service = ProductService()

    route("/products") {

        get {
            val products = service.getAllProducts()
            call.respond(HttpStatusCode.OK, products)
        }

        get("/{id}") {
            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "ID inválido")
                return@get
            }

            val product = service.getProductById(id)

            if (product == null) {
                call.respond(HttpStatusCode.NotFound, "Produto não encontrado")
            } else {
                call.respond(HttpStatusCode.OK, product)
            }
        }

        post {
            val product = call.receive<Product>()
            val created = service.createProduct(product)
            call.respond(HttpStatusCode.Created, created)
        }

        put("/{id}") {

            val id = call.parameters["id"]

            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, "ID inválido")
                return@put
            }

            val product = call.receive<Product>()

            val updated = service.updateProduct(id, product)

            if (updated == null) {
                call.respond(HttpStatusCode.NotFound, "Produto não encontrado")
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

            val deleted = service.deleteProduct(id)

            if (!deleted) {
                call.respond(HttpStatusCode.NotFound, "Produto não encontrado")
            } else {
                call.respond(HttpStatusCode.NoContent)
            }
        }
    }
}

