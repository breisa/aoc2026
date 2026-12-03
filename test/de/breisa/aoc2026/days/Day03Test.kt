package de.breisa.aoc2026.days

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

class Day03Test {
    private val day = Day03()

    @Test
    fun `first example solved`() {
        val puzzle = """
            #.#.#
            .....
            #.#.#
            .....
            #.#.#
        """.trimIndent()
        assertEquals(5, day.parseAndSolveFirstPart(puzzle))
    }

    @Test
    fun `first part solved`() {
        val puzzle = getResourceText("/puzzle_03.txt")
        assertEquals(267, day.parseAndSolveFirstPart(puzzle))
    }

    @Test
    fun `example 1 second part solved`() {
        val puzzle = """
            .#...
            ....#
            .....
            #....
            ...#.
        """.trimIndent()
        assertEquals(1, day.parseAndSolveSecondPart(puzzle))
    }

    @Test
    fun `example 2 second part solved`() {
        val puzzle = """
            ..#..
            .....
            #...#
            .....
            ..#..
        """.trimIndent()
        assertEquals(1, day.parseAndSolveSecondPart(puzzle))
    }

    @Test
    fun `example 3 second part solved`() {
        val puzzle = """
            ....#..
            .......
            #......
            .......
            ......#
            .......
            ..#....
        """.trimIndent()
        assertEquals(1, day.parseAndSolveSecondPart(puzzle))
    }

    @Test
    fun `example 4 second part solved`() {
        val puzzle = """
            ..#....
            ....#..
            .#....#
            ...#...
            #....#.
            ..#....
            ....#..
        """.trimIndent()
        assertEquals(6, day.parseAndSolveSecondPart(puzzle))
    }

    @Test
    fun `example 5 second part solved`() {
        val puzzle = """
            #.###
            .##.#
            ##.##
            .#.#.
            .##.#
        """.trimIndent()
        assertEquals(5, day.parseAndSolveSecondPart(puzzle))
    }

    @Test
    fun `example 6 second part solved`() {
        val puzzle = """
            #######
            #######
            #######
            #######
            #######
            #######
            #######
        """.trimIndent()
        assertEquals(196, day.parseAndSolveSecondPart(puzzle))
    }

    @Test
    fun `second part solved`() {
        val puzzle = getResourceText("/puzzle_03.txt")
        assertEquals(893, day.parseAndSolveSecondPart(puzzle))
    }
}