fun List<String>.toCharArray2(): Array<CharArray> = map { it.toCharArray() }.toTypedArray()

fun Array<BooleanArray>.size2(): Pair<Int, Int> {
    require(isNotEmpty())

    return size to first().size
}

fun Array<CharArray>.size2(): Pair<Int, Int> {
    require(isNotEmpty())

    return size to first().size
}

fun Array<IntArray>.size2(): Pair<Int, Int> {
    require(isNotEmpty())

    return size to first().size
}

fun <T> Array<Array<T>>.size2(): Pair<Int, Int> {
    require(isNotEmpty())

    return size to first().size
}

fun Array<BooleanArray>.indices2(): Sequence<Pair<Int, Int>> {
    return indices
        .asSequence()
        .flatMap { i ->
            this[i]
                .indices
                .asSequence()
                .map { j -> i to j }
        }
}

fun Array<CharArray>.indices2(): Sequence<Pair<Int, Int>> {
    return indices
        .asSequence()
        .flatMap { i ->
            this[i]
                .indices
                .asSequence()
                .map { j -> i to j }
        }
}

fun Array<IntArray>.indices2(): Sequence<Pair<Int, Int>> {
    return indices
        .asSequence()
        .flatMap { i ->
            this[i]
                .indices
                .asSequence()
                .map { j -> i to j }
        }
}

fun <T> Array<Array<T>>.indices2(): Sequence<Pair<Int, Int>> {
    return indices
        .asSequence()
        .flatMap { i ->
            this[i]
                .indices
                .asSequence()
                .map { j -> i to j }
        }
}

fun Array<CharArray>.deepCopyOf(): Array<CharArray> = Array(size) { this[it].copyOf() }

fun Array<CharArray>.transposed(): Array<CharArray> {
    require(isNotEmpty())

    val [n, m] = size2()

    return Array(m) { j -> CharArray(n) { i -> this[i][j] } }
}

fun Array<CharArray>.rotateRight(): Array<CharArray> {
    val transposed = this.transposed()

    transposed.reverseRows()

    return transposed
}

private fun Array<CharArray>.reverseRows() {
    for (row in this) {
        val size = row.size

        for (j in 0..<size / 2) {
            val k = size - j - 1
            val tmp = row[j]
            row[j] = row[k]
            row[k] = tmp
        }
    }
}
