package org.example.cp01_arrays

import arrow.core.NonEmptyList

class Cp01_02_SmallestWindowToBeSorted {

    fun smallestWindowToBeSortedWithSorting(numbers: NonEmptyList<Int>): Pair<Int, Int> = run {
        if (numbers.size == 1) return@run Pair(0, 0)

        val sorted = numbers.sorted()

        var leftIndex = -1
        var rightIndex = -1

        for (index in numbers.indices) {
            if (numbers[index] != sorted[index] && leftIndex == -1) {
                leftIndex = index
            } else if (numbers[index] != sorted[index]) {
                rightIndex = index
            }
        }

        Pair(leftIndex, rightIndex)
    }

    fun smallestWindowToBeSortedWithMinMax(numbers: NonEmptyList<Int>): Pair<Int, Int> = run {
        if (numbers.size == 1) return@run Pair(0, 0)

        var leftBoundary = -1
        var rightBoundary = -1

        var maxSoFar = Int.MIN_VALUE
        var minSoFar = Int.MAX_VALUE

        for (index in numbers.indices) {
            maxSoFar = maxSoFar.coerceAtLeast(numbers[index])

            if (numbers[index] < maxSoFar) {
                rightBoundary = index
            }
        }

        for (index in numbers.indices.reversed()) {
            minSoFar = minSoFar.coerceAtMost(numbers[index])

            if (numbers[index] > minSoFar) {
                leftBoundary = index
            }
        }

        Pair(leftBoundary, rightBoundary)
    }
}
