package reaction

import molecule.Molecule

class Reaction(
    val products: List<Pair<Molecule, Int>>,
    val results: List<Pair<Molecule, Int>>,
    val conditions: List<ReactionCondition>
) {
    fun register() {
        ReactionReg.register(this)
    }

    override fun toString(): String {
        return products.joinToString(" + ") { "${if (it.second != 1) it.second else ""}${it.first}" } + " =>${if (conditions.isNotEmpty()) "(${conditions.joinToString()})" else ""} " + results.joinToString(
            " + "
        ) { "${if (it.second != 1) it.second else ""}${it.first}" }
    }

    fun toListString(): String {
        return listOf(
            "\"" + toString() + "\"",
            products.map { (molecule, i) -> "\"" + molecule.name + "\"" to i }.toString(),
            results.map { (molecule, i) -> "\"" + molecule.name + "\"" to i }.toString(),
            conditions.toString()
        ).toString()
    }
}