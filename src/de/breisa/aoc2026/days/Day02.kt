package de.breisa.aoc2026.days

class Day02: Day<String, Int>(2) {
    companion object {
        private const val START = 'r'
        private const val COLORS = "roygbv"
        private val indices = COLORS.toList().zip(COLORS.indices).toMap()
    }

    override fun solveFirstPart(puzzle: String): Int {
        return ("$START$puzzle").toList()
            .windowed(2)
            .sumOf { (a, b) -> getDistance(a, b) }
    }

    override fun solveSecondPart(puzzle: String): Int {
        val colorOccurrences = puzzle.groupingBy { it }.eachCount()
        val targetOrder = COLORS.toList()
            .sortedByDescending { getDistance(START, it) }
        val rearrangedPuzzle = buildString {
            for (c in targetOrder) {
                repeat(c.code, colorOccurrences.getOrDefault(c, 0))
            }
        }
        return solveFirstPart(rearrangedPuzzle)
    }

    override fun parsePuzzle(puzzle: String): String = puzzle

    private fun getDistance(source: Char, destination: Char): Int =
        if (source == destination) 6 else (indices[destination]!! - indices[source]!!).mod(6)
}