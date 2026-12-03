package de.breisa.aoc2026.days

class Day03: Day<List<List<Char>>, Int>(3) {
    companion object {
        private const val TREE = '#'
    }

    override fun solveFirstPart(puzzle: List<List<Char>>): Int {
        return puzzle.mapIndexed { rowIndex, row ->
            val treeIndices = row.indices.filter { row[it] == TREE }
            treeIndices.cartesianProduct(treeIndices)
                .filter { (l, r) -> l < r } // directly producing only pairs with this property would be more efficient
                .count { (l, r) ->
                    val squareSize = r - l
                    val bottomRow = rowIndex + squareSize
                    bottomRow < puzzle.size  &&  puzzle[bottomRow][l] == TREE  &&  puzzle[bottomRow][r] == TREE
                }
        }.sum()
    }

    override fun solveSecondPart(puzzle: List<List<Char>>): Int {
        val trees = puzzle.flatMapIndexed { r, row ->
            row.mapIndexedNotNull { c, cell ->
                if (cell == TREE) Vec(r, c) else null
            }
        }
        val treeSet = trees.toHashSet()
        val squares = trees.indices.sumOf { t ->
            val first = trees[t]
            trees.asSequence().drop(t).filter { it.y > first.y }.count { second ->
                val distance = second - first
                val offset = Vec(distance.y, -distance.x) // rotate clockwise by 90°
                val third = second + offset
                val fourth = first + offset
                third in treeSet && fourth in treeSet
            }
        }
        return squares
    }

    override fun parsePuzzle(puzzle: String): List<List<Char>> =
        puzzle.lines().map(CharSequence::toList)
}

private data class Vec(val x: Int, val y: Int) {
    operator fun plus(other: Vec): Vec  = Vec(x + other.x, y + other.y)
    operator fun minus(other: Vec): Vec = Vec(x - other.x, y - other.y)
}

private fun <A, B> List<A>.cartesianProduct(other: List<B>): List<Pair<A, B>> =
    this.flatMap { a -> other.map { b -> a to b } }