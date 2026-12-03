package aoc2026

import aoc2026.Day03.Tree
import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import varify.*
import varify.generator.*
import varify.generator.collection.set
import varify.generator.primitive.int

private const val MIN_MAP_SIZE = 2
private const val MAX_MAP_SIZE = 100

class Day03Test {

    val coord = int.nonNegative(MAX_MAP_SIZE - 1)
    val dist = int.positive(MAX_MAP_SIZE)

    @Test
    context(_: VarifyContext)
    fun `parses lines to tree maps`() {
        val size = some(int(MIN_MAP_SIZE..MAX_MAP_SIZE))
        val trees = some(set(tree(size), int.positive(size)))
        val input = formatTreeMap(size, trees)

        val result = Day03.parse(input)

        assertThat(result).isEqualTo(trees)
    }

    @Test
    context(_: VarifyContext)
    fun `detects grid-aligned squares`() {
        val square = some(gridAlignedSquare())

        val result = Day03.countGridAlignedSquares(square)

        assertThat(result).isEqualTo(1)
    }

    @Test
    context(_: VarifyContext)
    fun `detects rotated squares`() {
        val square = some(rotatedSquare())

        val result = Day03.countRotatedSquares(square)

        assertThat(result).isEqualTo(1)
    }

    fun tree(size: Int): Generator<Tree> {
        val coord = int.nonNegative(size - 1)
        return compose(coord, coord, ::Tree)
    }

    fun gridAlignedSquare(): Generator<Set<Tree>> =
        compose(coord, coord, dist) { x, y, d ->
            setOf(Tree(x, y), Tree(x, y + d), Tree(x + d, y), Tree(x + d, y + d))
        }.insideMap()

    fun rotatedSquare(): Generator<Set<Tree>> =
        compose(coord, coord, dist, dist) { x, y, dx, dy ->
            setOf(Tree(x, y), Tree(x - dy, y + dx), Tree(x + dx, y + dy), Tree(x + dx - dy, y + dy + dx))
        }.insideMap()

    fun Generator<Set<Tree>>.insideMap(): Generator<Set<Tree>> =
        filter { it.all { (x, y) -> x >= 0 && y >= 0 } }

    fun formatTreeMap(size: Int, trees: Set<Tree>): List<String> =
        (0..<size).map { y ->
            (0..<size).map { x ->
                if (Tree(x, y) in trees) Day03.TREE else Day03.GROUND
            }.joinToString("")
        }
}
