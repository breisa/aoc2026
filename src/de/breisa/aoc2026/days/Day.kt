package de.breisa.aoc2026.days

interface Day<P, R> {
    fun solveFirstPart(puzzle: P): R
    fun solveSecondPart(puzzle: P): R
}