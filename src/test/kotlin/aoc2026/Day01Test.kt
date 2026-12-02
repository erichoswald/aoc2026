package aoc2026

import assertk.assertThat
import assertk.assertions.isEqualTo
import org.junit.jupiter.api.Test
import varify.VarifyContext
import varify.generator.collection.list
import varify.generator.primitive.int
import varify.some

class Day01Test {

    @Test
    context(_: VarifyContext)
    fun `taking elements from a heap returns the largest elements first`() {
        val elements = some(list(int(), int.positive(100)))
        val count = some(int(1..elements.size))

        val taken = Day01.Heap(elements).take(count)

        assertThat(taken).isEqualTo(elements.sortedDescending().take(count))
    }
}
