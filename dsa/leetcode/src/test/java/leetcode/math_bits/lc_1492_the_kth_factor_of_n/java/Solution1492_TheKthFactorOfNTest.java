package leetcode.math_bits.lc_1492_the_kth_factor_of_n.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1492_TheKthFactorOfN}.
 * Problem: The kth Factor of n - https://leetcode.com/problems/the-kth-factor-of-n/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1492_TheKthFactorOfNTest {

    private final Solution1492_TheKthFactorOfN solution = new Solution1492_TheKthFactorOfN();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 12, k = 3
        // Output: 3
        int n = 12;
        int k = 3;
        int expected = 3;

        int actual = solution.kthFactor(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, k = 2
        // Output: 7
        int n = 7;
        int k = 2;
        int expected = 7;

        int actual = solution.kthFactor(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, k = 4
        // Output: -1
        int n = 4;
        int k = 4;
        int expected = -1;

        int actual = solution.kthFactor(n, k);

        assertEquals(expected, actual);
    }
}
