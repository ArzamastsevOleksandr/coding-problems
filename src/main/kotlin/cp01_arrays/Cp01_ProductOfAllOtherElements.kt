package org.example.cp01_arrays

class Cp01_ProductOfAllOtherElements {
    companion object {
        fun productWithDivision(input: List<Int>): List<Int> = run {
            val totalProduct = input.reduce { currentProduct, nextNumber -> currentProduct * nextNumber }

            input.map { totalProduct / it }
        }

        fun productWithoutDivision(input: List<Int>): List<Int> = run {
            val productSuffixes = mutableListOf<Int>()
            input.forEachIndexed { index, element ->
                if (productSuffixes.isEmpty()) {
                    productSuffixes.add(element)
                } else {
                    productSuffixes.add(element * productSuffixes[index - 1])
                }
            }

            val reversedInput = input.reversed()
            var productPrefixes = mutableListOf<Int>()
            reversedInput.forEachIndexed { index, element ->
                if (productPrefixes.isEmpty()) {
                    productPrefixes.add(element)
                } else {
                    productPrefixes.add(element * productPrefixes[index - 1])
                }
            }
            productPrefixes = productPrefixes.reversed().toMutableList()

            input.indices.map { index ->
                when (index) {
                    0 -> {
                        productPrefixes[1]
                    }

                    input.size - 1 -> {
                        productSuffixes[input.size - 2]
                    }

                    else -> {
                        productSuffixes[index - 1] * productPrefixes[index + 1]
                    }
                }
            }
        }
    }
}
