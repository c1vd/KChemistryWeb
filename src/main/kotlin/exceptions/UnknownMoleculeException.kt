package exceptions

class UnknownMoleculeException(st: String): RuntimeException("Unknown molecule  \"$st\"")