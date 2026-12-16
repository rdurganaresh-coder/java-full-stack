package leetcode.math_bits.lc_0172_factorial_trailing_zeroes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0172_FactorialTrailingZeroes_Approach1}.
 * Problem: Factorial Trailing Zeroes - https://leetcode.com/problems/factorial-trailing-zeroes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0172_FactorialTrailingZeroes_Approach1Test {

    private final Solution0172_FactorialTrailingZeroes_Approach1 solution = new Solution0172_FactorialTrailingZeroes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 0
        int n = 3;
        int expected = 0;

        int actual = solution.trailingZeroes(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5
        // Output: 1
        int n = 5;
        int expected = 1;

        int actual = solution.trailingZeroes(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 0
        // Output: 0
        int n = 0;
        int expected = 0;

        int actual = solution.trailingZeroes(n);

        assertEquals(expected, actual);
    }
}
