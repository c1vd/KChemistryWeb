package molecule

import element.Element
import extensions.StringExtensions.parsedToElementWithCount
import extensions.StringExtensions.removeSpaces

object MoleculeParser {
    fun moleculesFromString(moleculeString: String): Result<List<Molecule>> {
        return runCatching{
            MoleculeReg.getMoleculesByElementMap(elementsMapFromString(moleculeString))
        }
    }

    fun elementsMapFromString(moleculeString: String): Map<Element, Int> {
        return moleculeString
            .removeSpaces()
            .split(Regex("(?<=[A-Za-z\\d])(?=[A-Z])"))
            .map { st -> st.parsedToElementWithCount() }
            .groupingBy { it.first }
            .fold(0) { acc, (_, count) -> acc + count }
    }
}