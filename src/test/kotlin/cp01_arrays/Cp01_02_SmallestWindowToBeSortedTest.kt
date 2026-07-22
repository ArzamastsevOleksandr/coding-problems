package cp01_arrays

import arrow.core.nonEmptyListOf
import org.example.cp01_arrays.Cp01_02_SmallestWindowToBeSorted
import org.junit.jupiter.api.Nested
import kotlin.test.*

class Cp01_02_SmallestWindowToBeSortedTest {

    @Nested
    inner class WithSorting {
        @Test
        fun `test smallest window is the entire array`() {
            val input = nonEmptyListOf(10, 9, 8, 7, 6, 5)
            val expectedOutput = Pair(0, 5)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithSorting(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test smallest window in the middle of array`() {
            val input = nonEmptyListOf(1, 3, 5, 2, 6, 7)
            val expectedOutput = Pair(1, 3)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithSorting(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test no sorting needed`() {
            val input = nonEmptyListOf(1, 2, 3, 4, 5)
            val expectedOutput = Pair(-1, -1)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithSorting(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test smallest window at the start of array`() {
            val input = nonEmptyListOf(5, 4, 3, 2, 6, 7, 8)
            val expectedOutput = Pair(0, 3)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithSorting(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test smallest window at the end of array`() {
            val input = nonEmptyListOf(1, 2, 6, 5, 4)
            val expectedOutput = Pair(2, 4)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithSorting(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test single element`() {
            val input = nonEmptyListOf(1)
            val expectedOutput = Pair(0, 0)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithSorting(input)

            assertEquals(expectedOutput, actualOutput)
        }
    }

    @Nested
    inner class WithMinMax {
        @Test
        fun `test smallest window is the entire array`() {
            val input = nonEmptyListOf(10, 9, 8, 7, 6, 5)
            val expectedOutput = Pair(0, 5)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithMinMax(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test smallest window in the middle of array`() {
            val input = nonEmptyListOf(1, 3, 5, 2, 6, 7)
            val expectedOutput = Pair(1, 3)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithMinMax(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test no sorting needed`() {
            val input = nonEmptyListOf(1, 2, 3, 4, 5)
            val expectedOutput = Pair(-1, -1)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithMinMax(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test smallest window at the start of array`() {
            val input = nonEmptyListOf(5, 4, 3, 2, 6, 7, 8)
            val expectedOutput = Pair(0, 3)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithMinMax(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test smallest window at the end of array`() {
            val input = nonEmptyListOf(1, 2, 6, 5, 4)
            val expectedOutput = Pair(2, 4)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithMinMax(input)

            assertEquals(expectedOutput, actualOutput)
        }

        @Test
        fun `test single element`() {
            val input = nonEmptyListOf(1)
            val expectedOutput = Pair(0, 0)

            val actualOutput = Cp01_02_SmallestWindowToBeSorted().smallestWindowToBeSortedWithMinMax(input)

            assertEquals(expectedOutput, actualOutput)
        }
    }
}
