package aoc2026

import aoc2026.Day04.Color
import aoc2026.Day04.UNDETERMINED_COLOR_CODE
import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import varify.*
import varify.generator.*
import varify.generator.collection.list

class Day04Test {

    val color = enum<Color>()
    val barcode = list(color.orNull())

    @Test
    context(_: VarifyContext)
    fun `parses program string representations`() {
        val barcodes = some(list(barcode))
        val lines = barcodes.map { barcode ->
            barcode
                .map { color -> color?.code() ?: UNDETERMINED_COLOR_CODE }
                .toCharArray()
                .let(::String)
        }

        val result = Day04.parse(lines)

        assertThat(result).isEqualTo(barcodes)
    }
}
