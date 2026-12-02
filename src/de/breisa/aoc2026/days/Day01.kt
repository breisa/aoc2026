package de.breisa.aoc2026.days

class Day01: Day<List<Int>, Int>(1) {
    override fun solveFirstPart(puzzle: List<Int>): Int =
        solve(puzzle, compareByDescending { it.value })

    override fun solveSecondPart(puzzle: List<Int>): Int =
        solve(puzzle, compareBy { it.value })

    private fun solve(puzzle: List<Int>, comparator: Comparator<Map.Entry<Int, Int>>): Int {
        return puzzle.groupingBy { it }
            .eachCount()
            .entries
            .sortedWith(comparator)
            .take(3)
            .map { it.key }
            .reduce(Int::times)
    }

    override fun parsePuzzle(puzzle: String): List<Int> =
        puzzle.lines().map(String::toInt)
}