package leetcode.math_bits.lc_1969_minimum_non_zero_product_of_the_array_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1969_MinimumNonZeroProductOfTheArrayElements}.
 * Problem: Minimum Non-Zero Product of the Array Elements - https://leetcode.com/problems/minimum-non-zero-product-of-the-array-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1969_MinimumNonZeroProductOfTheArrayElementsTest {

    private final Solution1969_MinimumNonZeroProductOfTheArrayElements solution = new Solution1969_MinimumNonZeroProductOfTheArrayElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  p = 1
        // Output: 1
        int p = 1;
        int expected = 1;

        int actual = solution.minNonZeroProduct(p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  p = 2
        // Output: 6
        int p = 2;
        int expected = 6;

        int actual = solution.minNonZeroProduct(p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  p = 3
        // Output: 1512
        int p = 3;
        int expected = 1512;

        int actual = solution.minNonZeroProduct(p);

        assertEquals(expected, actual);
    }
}
