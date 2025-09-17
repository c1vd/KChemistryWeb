package molecule

import element.Element
import exceptions.ExistingMoleculeException
import exceptions.UnknownMoleculeException

object MoleculeReg {
    val molecules = mutableListOf<Molecule>()

    fun register(molecule: Molecule): Result<Unit> {
        return when (molecules.any { it.name == molecule.name }) {
            true -> Result.failure(ExistingMoleculeException())
            false -> {
                molecules.add(molecule)
                return Result.success(Unit)
            }
        }
    }

    fun register(moleculeFormula: String, moleculeName: String): Result<Molecule> {
        return runCatching {
            val molecule = Molecule(moleculeName, MoleculeParser.elementsMapFromString(moleculeFormula))
            molecule.register()
            molecule
        }
    }

    fun getMoleculeByName(name: String): Molecule{
        return molecules.find { molecule -> molecule.name == name } ?: throw UnknownMoleculeException(name)
    }

    fun getMoleculesByElementMap(elementMap: Map<Element, Int>): List<Molecule> {
        val foundMolecules = molecules.filter { it.elementMap == elementMap }

        if (foundMolecules.isEmpty()) throw UnknownMoleculeException(elementMap.toString())

        return foundMolecules
    }
}