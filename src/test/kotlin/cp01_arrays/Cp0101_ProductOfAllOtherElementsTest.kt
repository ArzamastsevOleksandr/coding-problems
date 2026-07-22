package cp01_arrays

import org.example.cp01_arrays.Cp01_01_ProductOfAllOtherElements
import kotlin.test.*

class Cp0101_ProductOfAllOtherElementsTest {
    @Test
    fun `product with division should return correct product of all other elements`() {
        val input = listOf(1, 2, 3, 4)
        val expectedOutput = listOf(24, 12, 8, 6)

        val actualOutput = Cp01_01_ProductOfAllOtherElements.productWithDivision(input)

        assertEquals(expectedOutput, actualOutput)
    }

    @Test
    fun `product without division should return correct product of all other elements`() {
        val input = listOf(1, 2, 3, 4)
        val expectedOutput = listOf(24, 12, 8, 6)

        val actualOutput = Cp01_01_ProductOfAllOtherElements.productWithoutDivision(input)

        assertEquals(expectedOutput, actualOutput)
    }
}
