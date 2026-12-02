package de.breisa.aoc2026.days

import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals

class Day02Test {
    val day = Day02()

    @Test
    fun `first example solved`() {
        assertEquals(16, day.solveFirstPart("obbvb"))
    }

    @Test
    fun `first puzzle solved`() {
        val input = getResourceText("/puzzle_02.txt")
        assertEquals(3701, day.solveFirstPart(input))
    }

    @ParameterizedTest
    @CsvSource(
        "rybryb, 32",
        "vrvbvg, 33",
        "groovyyoyo, 55",
        "roygbvroygbvroygbv, 103",
    )
    fun `examples of second part solved`(input: String, solution: Int) {
        assertEquals(solution, day.solveSecondPart(input))
    }

    @Test
    fun `second puzzle solved`() {
        val input = getResourceText("/puzzle_02.txt")
        assertEquals(6091, day.solveSecondPart(input))
    }
}