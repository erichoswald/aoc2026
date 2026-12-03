package aoc2026

import aoc2026.lib.Day
import aoc2026.lib.Filename
import aoc2026.lib.Part

object Day03 : Day<Set<Day03.Tree>, Int> {
    const val TREE = '#'
    const val GROUND = '.'

    data class Tree(val x: Int, val y: Int)

    override val day: Int = 3

    override fun parse(lines: List<String>): Set<Tree> =
        lines.flatMapIndexed { y, line ->
            assert(line.length == lines.size) { "Input lines do not form a square." }
            line.mapIndexedNotNull { x, terrain ->
                when (terrain) {
                    TREE -> Tree(x, y)
                    GROUND -> null
                    else -> error("Input line $y contains invalid character '$terrain'.")
                }
            }
        }.toSet()

    override fun part1(input: Set<Tree>): Int =
        countGridAlignedSquares(input)

    override fun part2(input: Set<Tree>): Int =
        countRotatedSquares(input)

    fun countGridAlignedSquares(trees: Set<Tree>): Int =
        countSquares(trees, ::isGridAlignedSquare)

    fun countRotatedSquares(trees: Set<Tree>): Int =
        countSquares(trees, ::isRotatedSquare)

    fun countSquares(trees: Set<Tree>, isSquare: (Tree, Tree, Set<Tree>) -> Boolean): Int =
        trees.sumOf { start ->
            trees.count { end ->
                start != end && isSquare(start, end, trees)
            }
        } / 4 // We counted each of the four corners.

    fun isGridAlignedSquare(start: Tree, end: Tree, trees: Set<Tree>): Boolean =
        (start.x == end.x || start.y == end.y) && isRotatedSquare(start, end, trees)

    fun isRotatedSquare(start: Tree, end: Tree, trees: Set<Tree>): Boolean {
        val dx = end.x - start.x
        val dy = end.y - start.y
        return Tree(end.x - dy, end.y + dx) in trees && Tree(start.x - dy, start.y + dx) in trees
    }
}

fun main() {
    with(Day03) {
        check(readInput(Filename.sample(1)), Part.ONE, 1)
        check(readInput(Filename.sample(4)), Part.ONE, 1)
        check(readInput(Filename.sample(6)), Part.ONE, 2)
        check(readInput(Filename.sample(8)), Part.ONE, 5)
        check(readInput(Filename.sample(9)), Part.ONE, 30)

        val input = readInput(Filename.input())
        run(input, Part.ONE)

        check(readInput(Filename.sample(1)), Part.TWO, 1)
        check(readInput(Filename.sample(10)), Part.TWO, 1)
        check(readInput(Filename.sample(14)), Part.TWO, 6)

        run(input, Part.TWO)
    }
}
