import element.Element
import molecule.Molecule
import molecule.MoleculeParser
import reaction.Reaction
import reaction.ReactionReg
import java.io.File

fun main() {
    prepareChemistry()

    Molecule("Water", MoleculeParser.elementsMapFromString("H2O"))
        .register()

    Molecule("Sodium", MoleculeParser.elementsMapFromString("Na"))
        .register()

    Molecule("Hydrogen", MoleculeParser.elementsMapFromString("H2"))
        .register()

    Molecule("Sodium Hydroxide", MoleculeParser.elementsMapFromString("NaOH"))
        .register()

    val Na = MoleculeParser.moleculesFromString("Na").getOrNull()!!.first()
    val H2O = MoleculeParser.moleculesFromString("H2O").getOrNull()!!.first()
    val H2 = MoleculeParser.moleculesFromString("H2").getOrNull()!!.first()
    val NaOH = MoleculeParser.moleculesFromString("NaOH").getOrNull()!!.first()

    Reaction(listOf(Na to 2, H2O to 2), listOf(H2 to 1, NaOH to 2), listOf())
        .register()

    MoleculeParser.moleculesFromString("C23H27N3O7").onSuccess { molecules ->
        molecules.forEach { molecule ->
            println(molecule.weight)
            println(molecule)
            println(molecule.getCompositionInString())
            println(molecule.elementMap)
            println(molecule.name)
        }
    }.onFailure { exception ->
        println(exception.message)
    }

    ReactionReg.find("Na").onSuccess {
        println(it)
    }


}
