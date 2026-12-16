package leetcode.math_bits.lc_1015_smallest_integer_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1015_SmallestIntegerDivisibleByK_Approach1}.
 * Problem: Smallest Integer Divisible by K - https://leetcode.com/problems/smallest-integer-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1015_SmallestIntegerDivisibleByK_Approach1Test {

    private final Solution1015_SmallestIntegerDivisibleByK_Approach1 solution = new Solution1015_SmallestIntegerDivisibleByK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 1
        // Output: 1
        int K = 1;
        int expected = 1;

        int actual = solution.smallestRepunitDivByK(K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 2
        // Output: -1
        int K = 2;
        int expected = -1;

        int actual = solution.smallestRepunitDivByK(K);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  k = 3
        // Output: 3
        int K = 3;
        int expected = 3;

        int actual = solution.smallestRepunitDivByK(K);

        assertEquals(expected, actual);
    }
}
