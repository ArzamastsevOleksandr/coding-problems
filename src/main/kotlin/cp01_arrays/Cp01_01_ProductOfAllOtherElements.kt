package org.example.cp01_arrays

class Cp01_01_ProductOfAllOtherElements {
    companion object {
        fun productWithDivision(input: List<Int>): List<Int> = run {
            val totalProduct = input.reduce { currentProduct, nextNumber -> currentProduct * nextNumber }

            input.map { totalProduct / it }
        }

        fun productWithoutDivision(input: List<Int>): List<Int> = run {
            val productPrefixes = MutableList(input.size) { 0 }
            for (index in input.indices) {
                productPrefixes[index] = if (index == 0) {
                    input[index]
                } else {
                    input[index] * productPrefixes[index - 1]
                }
            }

            val productSuffixes = MutableList(input.size) { 0 }
            for (index in input.indices.reversed()) {
                productSuffixes[index] = if (index == input.size - 1) {
                    input[index]
                } else {
                    input[index] * productSuffixes[index + 1]
                }
            }

            input.indices.map { index ->
                when (index) {
                    0 -> {
                        productSuffixes[1]
                    }

                    input.size - 1 -> {
                        productPrefixes[input.size - 2]
                    }

                    else -> {
                        productPrefixes[index - 1] * productSuffixes[index + 1]
                    }
                }
            }
        }
    }
}
