package leetcode.math_bits.lc_3345_smallest_divisible_digit_product_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3345_SmallestDivisibleDigitProductI_Approach3}.
 * Problem: Smallest Divisible Digit Product I - https://leetcode.com/problems/smallest-divisible-digit-product-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3345_SmallestDivisibleDigitProductI_Approach3Test {

    private final Solution3345_SmallestDivisibleDigitProductI_Approach3 solution = new Solution3345_SmallestDivisibleDigitProductI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10, t = 2
        // Output: 10
        int n = 10;
        int t = 2;
        int expected = 10;

        int actual = solution.smallestNumber(n, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 15, t = 3
        // Output: 16
        int n = 15;
        int t = 3;
        int expected = 16;

        int actual = solution.smallestNumber(n, t);

        assertEquals(expected, actual);
    }
}
