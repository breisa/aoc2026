package de.breisa.aoc2026.days

abstract class Day<P, R>(val number: Int) {
    abstract fun solveFirstPart(puzzle: P): R
    abstract fun solveSecondPart(puzzle: P): R

    abstract fun parsePuzzle(puzzle: String): P

    fun parseAndSolveFirstPart(puzzle: String) = solveFirstPart(parsePuzzle(puzzle))
    fun parseAndSolveSecondPart(puzzle: String) = solveSecondPart(parsePuzzle(puzzle))
}