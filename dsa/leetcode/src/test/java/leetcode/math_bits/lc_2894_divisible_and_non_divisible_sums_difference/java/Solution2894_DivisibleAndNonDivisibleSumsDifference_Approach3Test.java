package leetcode.math_bits.lc_2894_divisible_and_non_divisible_sums_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3}.
 * Problem: Divisible and Non-divisible Sums Difference - https://leetcode.com/problems/divisible-and-non-divisible-sums-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3Test {

    private final Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3 solution = new Solution2894_DivisibleAndNonDivisibleSumsDifference_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10, m = 3
        // Output: 19
        int n = 10;
        int m = 3;
        int expected = 19;

        int actual = solution.differenceOfSums(n, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, m = 6
        // Output: 15
        int n = 5;
        int m = 6;
        int expected = 15;

        int actual = solution.differenceOfSums(n, m);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, m = 1
        // Output: -15
        int n = 5;
        int m = 1;
        int expected = -15;

        int actual = solution.differenceOfSums(n, m);

        assertEquals(expected, actual);
    }
}
