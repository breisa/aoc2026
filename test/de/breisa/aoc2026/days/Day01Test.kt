package de.breisa.aoc2026.days

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

val EXAMPLE = """
    57
    57
    55
    57
    76
    78
    57
    45
    43
    78
    43
    76
    43
    78
    57
    45
    57
    76
    43
    43
    76
""".trimIndent()

class Day01Test {
    private val day = Day01()

    @Test
    fun `first example solved`() {
        val input = day.parsePuzzle(EXAMPLE)
        assertEquals(186276, day.solveFirstPart(input))
    }

    @Test
    fun `first puzzle solved`() {
        val input = day.parsePuzzle(getResourceText("/puzzle_01.txt"))
        assertEquals(294403265, day.solveFirstPart(input))
    }

    @Test
    fun `second example solved`() {
        val input = day.parsePuzzle(EXAMPLE)
        assertEquals(193050, day.solveSecondPart(input))
    }

    @Test
    fun `second puzzle solved`() {
        val input = day.parsePuzzle(getResourceText("/puzzle_01.txt"))
        assertEquals(27766011, day.solveSecondPart(input))
    }
}