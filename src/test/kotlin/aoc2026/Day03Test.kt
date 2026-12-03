package aoc2026

import aoc2026.Day03.Span
import aoc2026.Day03.Tree
import assertk.assertThat
import assertk.assertions.*
import org.junit.jupiter.api.Test
import varify.*
import varify.generator.*
import varify.generator.collection.set
import varify.generator.primitive.int

private const val MIN_MAP_SIZE = 2
private const val MAX_MAP_SIZE = 100

class Day03Test {

    @Test
    context(_: VarifyContext)
    fun `parses lines to tree maps`() {
        val size = some(int(MIN_MAP_SIZE..MAX_MAP_SIZE))
        val trees = some(set(tree(size), int.positive(size)))
        val input = formatTreeMap(size, trees)

        val result = Day03.parse(input)

        assertThat(result).isEqualTo(Day03.TreeMap(size, trees))
    }

    @Test
    context(_: VarifyContext)
    fun `lines with less than 2 trees have no span`() {
        val coord = int.nonNegative(MAX_MAP_SIZE)
        val y = some(coord)
        val xs = some(set(coord, int(0..1)))
        val trees = xs.map { Tree(it, y) }

        val result = Day03.spans(trees, y)

        assertThat(result).isEmpty()
    }

    @Test
    context(_: VarifyContext)
    fun `it derives spans from lines with at least 2 trees`() {
        val coord = int.nonNegative(MAX_MAP_SIZE)
        val y = some(coord)
        val xs = some(set(coord, int(2..MAX_MAP_SIZE)))
        val trees = xs.map { Tree(it, y) }

        val result = Day03.spans(trees, y)

        // Each x coord must be paired with each other x coord.
        val n = xs.size
        assertThat(result.size).isEqualTo(n * (n - 1) / 2)
        assertThat(result).each { span ->
            span.prop(Span::start).isIn(*xs.toTypedArray())
            span.prop(Span::end).isIn(*xs.toTypedArray())
            span.prop(Span::y).isEqualTo(y)
        }
    }

    fun tree(size: Int): Generator<Tree> {
        val coord = int.nonNegative(size - 1)
        return compose(coord, coord, ::Tree)
    }

    fun formatTreeMap(size: Int, trees: Set<Tree>): List<String> =
        (0..<size).map { y ->
            (0..<size).map { x ->
                if (Tree(x, y) in trees) Day03.TREE else Day03.GROUND
            }.joinToString("")
        }
}
