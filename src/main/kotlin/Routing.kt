package com.estocadao

import io.ktor.server.application.*
import io.ktor.server.routing.*
import route.productRoutes
import route.stockRoutes

fun Application.configureRouting() {
    routing {
        productRoutes()
        stockRoutes()
    }
}