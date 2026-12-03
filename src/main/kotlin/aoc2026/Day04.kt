package aoc2026

import aoc2026.lib.Day
import aoc2026.lib.Filename
import aoc2026.lib.Part

object Day04 : Day<List<Day04.Barcode>, Int> {
    typealias Barcode = List<Color?>
    typealias Instructions = List<Color>

    const val UNDETERMINED_COLOR_CODE = '?'

    enum class Color {
        RED,
        ORANGE,
        YELLOW,
        GREEN,
        BLUE,
        VIOLET,
        ;

        open fun code(): Char =
            name.lowercase().first()

        companion object {
            fun of(char: Char): Color? =
                when (char) {
                    UNDETERMINED_COLOR_CODE -> null
                    else -> Color.entries["roygbv".indexOf(char)]
                }
        }
    }

    override val day = 4

    override fun parse(lines: List<String>): List<Barcode> =
        lines.map { line -> line.map(Color::of) }

    override fun part1(input: List<Barcode>): Int =
        input.sumOf(::findShortestInstructionLength)

    fun findShortestInstructionLength(barcode: Barcode): Int {
        for (size in 1..barcode.size) {
            val candidates = mutableListOf<Instructions>()
            generateInstructions(emptyList(), size, candidates)
            if (candidates.any { instructions -> canProduce(instructions, barcode) }) {
                return size
            }
        }
        error("No shortest instructions for $barcode.")
    }

    fun generateInstructions(prefix: Instructions, length: Int, into: MutableList<Instructions>) {
        if (length == 0) {
            into += prefix
        } else {
            for (color in Color.entries) {
                generateInstructions(prefix + color, length - 1, into)
            }
        }
    }

    fun canProduce(instructions: Instructions, barcode: Barcode): Boolean =
        barcode
            .withIndex()
            .all { (index, color) ->
                color == null || color == instructions[index % instructions.size]
            }
}

fun main() {
    with(Day04) {
        val sample = readInput(Filename.sample())
        check(sample, Part.ONE, 16)

        val input = readInput(Filename.input())
        run(input, Part.ONE)
    }
}
