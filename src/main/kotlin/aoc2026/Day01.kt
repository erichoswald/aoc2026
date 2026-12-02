package aoc2026

import aoc2026.lib.*

object Day01 : Day<List<Day01.Id>, Int> {
    typealias Id = Int

    class Heap<T : Comparable<T>>(elements: List<T>) {
        private val data: MutableList<T> = elements.toMutableList()
        private var end = data.size

        init {
            for (parent in (data.lastIndex - 1) / 2 downTo 0) {
                siftDown(parent)
            }
        }

        fun take(n: Int): List<T> {
            val result = mutableListOf<T>()
            repeat(minOf(n, end)) {
                result.add(data[0])
                swap(--end, 0)
                siftDown(0)
            }
            return result.toList()
        }

        fun siftDown(parent: Int) {
            val leftChild = 2 * parent + 1
            if (leftChild >= end) return
            val rightChild = (2 * parent + 2).takeIf { it < end }
            val child = listOfNotNull(leftChild, rightChild).maxBy { data[it] }
            if (data[parent] < data[child]) {
                swap(parent, child)
                siftDown(child)
            }
        }

        fun swap(i: Int, j: Int) {
            val t = data[i]
            data[i] = data[j]
            data[j] = t
        }
    }

    class IdCount(val id: Id, private val count: Int, private val compare: (Int, Int) -> Int) : Comparable<IdCount> {
        override fun compareTo(other: IdCount): Int =
            compare(count, other.count)
    }

    override val day: Int = 1

    override fun parse(lines: List<String>): List<Id> =
        lines.map(Integer::parseInt)

    override fun part1(input: List<Id>): Int =
        part(input) { a, b -> a.compareTo(b) }

    override fun part2(input: List<Id>): Int =
        part(input) { a, b -> b.compareTo(a) }

    private fun part(input: List<Id>, compare: (Int, Int) -> Int): Int {
        val counts = countsById(input)
        val elements = counts.entries.map { (id, count) -> IdCount(id, count, compare) }
        return Heap(elements).take(3).map(IdCount::id).product()
    }

    private fun <T> countsById(input: List<T>): MutableMap<T, Int> =
        input.fold(mutableMapOf()) { counts, id ->
            counts.apply {
                compute(id) { _, count -> (count ?: 0) + 1 }
            }
        }

    private fun List<Int>.product(): Int =
        reduce { a, b -> a * b }
}

fun main() {
    with(Day01) {
        val sample = readInput(Filename.SAMPLE_TXT)
        val input = readInput(Filename.INPUT_TXT)

        check(sample, Part.ONE, 186276)
        run(input, Part.ONE)

        check(sample, Part.TWO, 193050)
        run(input, Part.TWO)
    }
}
