import io.ktor.server.application.Application
import io.ktor.server.application.log

import io.ktor.server.engine.embeddedServer
import io.ktor.server.netty.Netty
import io.ktor.server.response.respondText
import io.ktor.server.routing.Route
import io.ktor.server.routing.get
import io.ktor.server.routing.routing
import io.ktor.util.logging.Logger

import molecule.MoleculeParser
import reaction.ReactionReg

class Server {
    lateinit var logger: Logger
    val server = embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        logger = log
        configureRouting()
    }

    fun start(){
        server.start(wait = true)
    }

    fun Application.configureRouting(){
        routing {
            getRouteOfFindReactions()
            getRouteOfFindMolecules()
        }
    }

    fun Route.getRouteOfFindReactions(){
        get("/find/reactions") {
            call.queryParameters["molecule"]?.let { moleculeName ->
                ReactionReg.find(moleculeName).onSuccess { reactions ->
                    call.respondText(
                        reactions.map { reaction -> reaction.toListString() }.toString().also {
                            logger.debug(it)
                        }
                    )
                    return@get
                }.onFailure { error ->
                    logger.debug(error.toString())
                }
            }
            call.respondText("[]")
        }
    }

    fun Route.getRouteOfFindMolecules(){
        get("/find/molecules") {
            call.queryParameters["molecule"]?.let { moleculeName ->
                MoleculeParser.moleculesFromString(moleculeName).onSuccess { moleculesList ->
                    call.respondText(
                        moleculesList.map { molecule -> molecule.toListString() }.toString().also {
                            logger.debug(it)
                        }
                    )
                    return@get
                }.onFailure { error ->
                    logger.debug(error.toString())
                }
            }
            call.respondText("[]")
        }
    }
}