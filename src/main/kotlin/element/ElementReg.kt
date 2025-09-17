package element

import exceptions.ExistingElementException
import exceptions.UnknownElementException

object ElementReg {
    val shortNameToElementMap = mutableMapOf<String, Element>()
    val fullNameToElementMap = mutableMapOf<String, Element>()

    val elements = mutableListOf<Element>()

    /**
     * Регистрирует новый химический элемент, который сможет использоваться для парсинга молекул
     *
     * @throws ExistingElementException
     */
    fun register(element: Element) {
        if (shortNameToElementMap.values.any { it.protonCount == element.protonCount })
            throw ExistingElementException()

        shortNameToElementMap.put(element.shortName, element)
        fullNameToElementMap.put(element.fullName, element)

        elements.add(element)
    }

    fun getElementByName(name: String): Element {
        return shortNameToElementMap[name]
            ?: fullNameToElementMap[name]
            ?: throw UnknownElementException(name)
    }
}