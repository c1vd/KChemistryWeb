package molecule

import element.Element

class Molecule(val name: String, val elementMap: Map<Element, Int>) {
    val weight: Double
        get() = elementMap.toList().sumOf { (element, count) -> element.averageRelativeAtomicMass * count }

    override fun toString(): String {
        return elementMap.map { (element, count) -> element.shortName + if (count != 1) count.toString() else "" }
            .reduce { a, b -> a + b }
    }

    override fun equals(other: Any?): Boolean {
        if (other == null) return false
        if (other !is Molecule) return false

        return other.elementMap == this.elementMap
    }

    fun getCompositionInString(): String {
        return elementMap.map { (element, count) -> "${element.fullName} : $count" }.joinToString(" ")
    }

    fun register() {
        MoleculeReg.register(this)
    }

    override fun hashCode(): Int {
        var result = name.hashCode()
        result = 31 * result + elementMap.hashCode()
        result = 31 * result + weight.hashCode()
        return result
    }

    fun toListString(): String {
        return listOf(
            "\""+name+"\"",
            weight,
            elementMap.map { (element, count) -> "\"" + element.shortName + "\"" to count }
        ).toString()
    }
}