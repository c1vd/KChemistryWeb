package element

/**
 * Данный класс предназначен для создания элементов с новым количеством протонов
 */
class Element(
    val shortName: String,
    val fullName: String,
    val protonCount: Int,
    val averageRelativeAtomicMass: Double,
    val isMetal: Boolean = false
) {
    fun register() {
        ElementReg.register(this)
    }

    override fun toString(): String {
        return shortName
    }
}