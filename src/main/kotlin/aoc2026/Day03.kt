package aoc2026

import aoc2026.lib.Day
import aoc2026.lib.Filename
import aoc2026.lib.Part

object Day03 : Day<Day03.TreeMap, Int> {
    const val TREE = '#'
    const val GROUND = '.'

    data class TreeMap(val size: Int, val trees: Set<Tree>)
    data class Tree(val x: Int, val y: Int)
    data class Span(val start: Int, val end: Int, val y: Int) {
        init {
            require(start < end) { "Illegal span width: $start, $end" }
        }
    }

    override val day: Int = 3

    override fun parse(lines: List<String>): TreeMap =
        TreeMap(
            size = lines.size,
            trees = lines.flatMapIndexed { y, line ->
                assert(line.length == lines.size) { "Input lines do not form a square" }
                line.mapIndexedNotNull { x, terrain ->
                    if (terrain == TREE) Tree(x, y) else null
                }
            }.toSet(),
        )

    override fun part1(input: TreeMap): Int {
        val knownSpans = mutableSetOf<Span>()
        return (0..<input.size).sumOf { y ->
            val spans = spans(input.trees, y)
            val count = spans.count { isSquare(it, knownSpans) }
            knownSpans += spans
            count
        }
    }

    fun spans(trees: Iterable<Tree>, y: Int): Set<Span> {
        val trees = trees.filter { it.y == y }
        val spans = mutableSetOf<Span>()
        for (start in trees) {
            for (end in trees) {
                if (start.x < end.x) {
                    spans += Span(start.x, end.x, y)
                }
            }
        }
        return spans
    }

    fun isSquare(span: Span, knownSpans: Set<Span>): Boolean =
        Span(span.start, span.end, span.y - (span.end - span.start)) in knownSpans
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
    }
}
