package aoc2026

import aoc2026.Day02.Color
import assertk.*
import assertk.assertions.*
import org.junit.jupiter.api.Test
import varify.*
import varify.generator.collection.list
import varify.generator.enum
import varify.generator.primitive.int

class Day02Test {

    private val color = enum<Color>()

    @Test
    context(_: VarifyContext)
    fun `parses program string representations`() {
        val program = some(list(color))
        val programString = program.map(Color::code).toCharArray().let(::String)

        val result = Day02.parse(listOf(programString))

        assertThat(result).isEqualTo(program)
    }

    @Test
    context(_: VarifyContext)
    fun `computes the correct distance from color to color`() {
        val from = some(color)
        val to = some(color)

        val distance = Day02.distance(from, to)

        assertThat(distance).isBetween(1, 6)
        assertThat(to.ordinal).isEqualTo((from.ordinal + distance) % Color.entries.size)
    }

    @Test
    context(_: VarifyContext)
    fun `computes the furthest moves per color`() {
        val from = some(color)

        val moves = Day02.furthestMovesDescendingByColor(from)

        val distances = moves.map { to -> Day02.distance(from, to) }
        assertThat(distances.sortedDescending()).isEqualTo(distances)
        assertThat(moves).containsExactlyInAnyOrder(*moves.toTypedArray())
    }

    @Test
    context(_: VarifyContext)
    fun `counts how often a color appears in a program`() {
        val program = some(list(color))

        val countsByColor = Day02.countsByColor(program)

        assertAll {
            assertThat(countsByColor.values.sum()).isEqualTo(program.size)
            for ((color, count) in countsByColor) {
                assertThat(count).isEqualTo(program.count { it == color })
            }
        }
    }

    @Test
    context(_: VarifyContext)
    fun `maximized distance without remaining spans is zero`() {
        val from = some(color)

        val maximizedDistance = Day02.maximizedDistance(from, emptyMap())

        assertThat(maximizedDistance).isEqualTo(0)
    }

    @Test
    context(_: VarifyContext)
    fun `maximizes distance between two colors`() {
        val from = some(color)
        val to = some(color)
        val count = some(int(1..100))

        val maximizedDistance = Day02.maximizedDistance(from, mapOf(to to count))

        assertThat(maximizedDistance).isEqualTo(Day02.distance(from, to) + (count - 1) * Color.COUNT)
    }
}
