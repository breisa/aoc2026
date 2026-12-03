package de.breisa.aoc2026

import com.github.ajalt.clikt.core.CoreCliktCommand
import com.github.ajalt.clikt.core.main
import com.github.ajalt.clikt.parameters.options.flag
import com.github.ajalt.clikt.parameters.options.option
import com.github.ajalt.clikt.parameters.options.required
import com.github.ajalt.clikt.parameters.options.validate
import com.github.ajalt.clikt.parameters.types.file
import com.github.ajalt.clikt.parameters.types.int
import de.breisa.aoc2026.days.Day01
import de.breisa.aoc2026.days.Day02
import de.breisa.aoc2026.days.Day03
import kotlin.math.sqrt
import kotlin.time.measureTime

private val days = listOf(
    Day01(),
    Day02(),
    Day03(),
)

private class Aoc2026: CoreCliktCommand() {
    val day by option("-d", "--day", help="Day to run").int().required().validate { d ->
        require(d in 1..12) { "day has to be in 1-12" }
        require(days.any { it.number == d }) { "day $d is not implemented" }
    }
    val puzzleFile by option("-p", "--puzzle", help="Puzzle input file")
        .file(mustExist = true, canBeDir = false, mustBeReadable = true)
        .required()

    val shouldBenchmark by option("-b", "--benchmark", help="Enable benchmarking").flag()

    override fun run() {
        val d = days.first { it.number == day }
        val puzzle = puzzleFile.readText()

        echo("Running day ${d.number}")
        val firstResult = d.parseAndSolveFirstPart(puzzle)
        echo("Solution of first part: '$firstResult'")
        val secondResult = d.parseAndSolveSecondPart(puzzle)
        echo("Solution of second part: '$secondResult'")

        if (shouldBenchmark) {
            echo("Benchmarking first part...", trailingNewline = false)
            benchmark {
                d.parseAndSolveFirstPart(puzzle)
            }
            echo("Benchmarking second part...", trailingNewline = false)
            benchmark {
                d.parseAndSolveSecondPart(puzzle)
            }
        }
    }

    private fun benchmark(warmup: Int = 1_000, iterations: Int = 10_000, block: () -> Unit) {
        repeat(warmup) { block() }
        val samples = List(iterations) {
            measureTime(block).inWholeNanoseconds / 1e6
        }
        val mean = samples.average()
        val stdDev = sqrt(samples.map { (it - mean) * (it - mean) }.average())
        echo("%.3f ± %.3f ms".format(mean, stdDev))
    }
}

fun main(args: Array<String>) = Aoc2026().main(args)