package aoc2026

import aoc2026.Day02.Color
import assertk.assertThat
import assertk.assertions.isBetween
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import varify.VarifyContext
import varify.generator.collection.list
import varify.generator.enum
import varify.some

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
}
