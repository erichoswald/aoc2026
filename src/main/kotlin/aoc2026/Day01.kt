package aoc2026

import aoc2026.lib.*
import aoc2026.lib.Part.*

object Day01 : Day<List<Int>, Int> {
    override val day: Int = 1

    override fun parse(lines: List<String>): List<Int> =
        lines.map(Integer::parseInt)

    override fun part1(input: List<Int>): Int =
        highestOccurrences(input, 3, +1).product()

    override fun part2(input: List<Int>): Int =
        highestOccurrences(input, 3, -1).product()

    @Suppress("SameParameterValue")
    private fun <T> highestOccurrences(input: List<T>, n: Int, signum: Int): List<T> {
        val counts = mutableMapOf<T, Int>()
        for (id in input) {
            counts.compute(id) { _, v -> (v ?: 0) + 1 }
        }
        return counts.entries
            .sortedByDescending { (_, v) -> v * signum }
            .take(n)
            .map { (id, _) -> id }
    }

    private fun List<Int>.product(): Int =
        reduce { a, b -> a * b }
}

fun main() {
    with(Day01) {
        val sample = readInput(Filename.SAMPLE_TXT)
        val input = readInput(Filename.INPUT_TXT)

        check(sample, PART1, 186276)
        run(input, PART1)

        check(sample, PART2, 193050)
        run(input, PART2)
    }
}
