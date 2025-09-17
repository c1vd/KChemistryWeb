package exceptions

class UnknownElementException(name: String) : RuntimeException("Unknown element.Element \"$name\"")