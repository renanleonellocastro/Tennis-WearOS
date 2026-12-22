package io.github.renanleonellocastro.tennis.quality

/** At most one top level class, interface or object per file, and the file is named after it. */
class ClassPerFileRule : Rule {
    override fun check(file: SourceFile): List<Violation> {
        val declared = file.lines.indices.mapNotNull { index -> TOP_LEVEL.find(file.lines[index])?.let { index to it.groupValues[1] } }
        val extra = declared.drop(1).map { (index, name) -> Violation(file.path, index + 1, "$name is a second class in this file") }
        val first = declared.firstOrNull() ?: return extra
        val misnamed = Violation(file.path, first.first + 1, "the file of ${first.second} must be ${first.second}.kt")
        return extra + listOfNotNull(misnamed.takeIf { first.second != file.name })
    }

    private companion object {
        @JvmField
        val TOP_LEVEL = Regex("""^(?:(?:private|internal|public|data|sealed|enum|abstract|open|fun|value|annotation)\s+)*(?:class|interface|object)\s+(\w+)""")
    }
}
