package extensions

import element.Element
import element.ElementReg

internal object StringExtensions {
    fun String.removeSpaces(): String{
        return this.replace(" ", "")
    }

    fun String.parsedToElementWithCount(): Pair<Element, Int> {
        val element = ElementReg.getElementByName(this.takeWhile { it.isLetter() })
        val elementCount = this.takeLastWhile { it.isDigit() }.toIntOrNull() ?: 1
        return element to elementCount
    }
}