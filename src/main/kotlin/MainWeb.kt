import io.ktor.util.logging.Logger
import molecule.MoleculeParser
import molecule.MoleculeReg
import reaction.Reaction


fun main() {
    prepareChemistry()

    val H2O = MoleculeReg.register("H2O", "Water").getOrNull()!!

    val Na = MoleculeReg.register("Na", "Sodium").getOrNull()!!

    val H2 = MoleculeReg.register("H2", "Hydrogen").getOrNull()!!

    val NaOH = MoleculeReg.register("NaOH", "Sodium Hydroxide").getOrNull()!!

    Reaction(listOf(Na to 2, H2O to 2), listOf(H2 to 1, NaOH to 2), listOf())
        .register()

    Server().start()
}