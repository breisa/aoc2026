package de.breisa.aoc2026.days

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day01Test {
    companion object {
        private const val EXAMPLE = "57\n57\n55\n57\n76\n78\n57\n45\n43\n78\n43\n76\n43\n78\n57\n45\n57\n76\n43\n43\n76"
    }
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