import element.Element
import molecule.Molecule
import molecule.MoleculeParser
import reaction.Reaction
import java.io.File

private fun createAndRegisterElements() {
    val file = File("elements.txt")
    for (line in file.readLines()) {
        val (atomicNumber, fullName, shortName, averageRelativeAtomicMass) = line.replace("\t", " ").trim().split(" ")

        Element(shortName, fullName, atomicNumber.toInt(), averageRelativeAtomicMass.toDouble())
            .register()
    }
}

private fun createAndRegisterMolecules() {
    val file = File("molecules.txt")
    for (line in file.readLines()) {
        val name = line.dropLastWhile { it != ' ' && it != '\t' }.trim()
        val form = line.takeLastWhile { it != ' ' && it != '\t' }

        Molecule(name, MoleculeParser.elementsMapFromString(form))
            .register()
    }
}

private fun createAndRegisterReactions(){

}

fun prepareChemistry(){
    createAndRegisterElements()
    createAndRegisterMolecules()
    createAndRegisterReactions()
}