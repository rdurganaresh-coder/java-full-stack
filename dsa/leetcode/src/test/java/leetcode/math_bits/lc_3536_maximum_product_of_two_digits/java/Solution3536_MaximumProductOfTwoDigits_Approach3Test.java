package leetcode.math_bits.lc_3536_maximum_product_of_two_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3536_MaximumProductOfTwoDigits_Approach3}.
 * Problem: Maximum Product of Two Digits - https://leetcode.com/problems/maximum-product-of-two-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3536_MaximumProductOfTwoDigits_Approach3Test {

    private final Solution3536_MaximumProductOfTwoDigits_Approach3 solution = new Solution3536_MaximumProductOfTwoDigits_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 31
        // Output: 3
        int n = 31;
        int expected = 3;

        int actual = solution.maxProduct(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 22
        // Output: 4
        int n = 22;
        int expected = 4;

        int actual = solution.maxProduct(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 124
        // Output: 8
        int n = 124;
        int expected = 8;

        int actual = solution.maxProduct(n);

        assertEquals(expected, actual);
    }
}
