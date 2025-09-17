package reaction

import molecule.Molecule
import molecule.MoleculeParser
import java.lang.Exception

object ReactionReg {
    val reactions = mutableListOf<Reaction>()

    fun register(reaction: Reaction){
        reactions.add(reaction)
    }

    fun find(molecule: Molecule): Result<List<Reaction>>{
        val foundReactions = reactions.filter { reaction -> reaction.products.any { product -> product.first == molecule } || reaction.results.any { result -> result.first == molecule } }
        if(foundReactions.isEmpty()) return Result.failure(Exception())
        return Result.success(foundReactions)

    }

    fun find(moleculeString: String): Result<List<Reaction>>{
        MoleculeParser.moleculesFromString(moleculeString).onSuccess { molecules ->
            val result = mutableListOf<Reaction>()
            for(molecule in molecules){
                find(molecule).onSuccess { foundReactions ->
                    result.addAll(foundReactions)
                }
            }
            return Result.success(result)
        }
        return Result.failure(Exception("Unknown Reaction"))
    }
}