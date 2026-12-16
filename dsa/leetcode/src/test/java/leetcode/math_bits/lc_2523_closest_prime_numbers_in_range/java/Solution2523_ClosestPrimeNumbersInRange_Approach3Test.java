package leetcode.math_bits.lc_2523_closest_prime_numbers_in_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2523_ClosestPrimeNumbersInRange_Approach3}.
 * Problem: Closest Prime Numbers in Range - https://leetcode.com/problems/closest-prime-numbers-in-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2523_ClosestPrimeNumbersInRange_Approach3Test {

    private final Solution2523_ClosestPrimeNumbersInRange_Approach3 solution = new Solution2523_ClosestPrimeNumbersInRange_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  left = 10, right = 19
        // Output: [11,13]
        int left = 10;
        int right = 19;
        int[] expected = new int[]{11, 13};

        int[] actual = solution.closestPrimes(left, right);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  left = 4, right = 6
        // Output: [-1,-1]
        int left = 4;
        int right = 6;
        int[] expected = new int[]{-1, -1};

        int[] actual = solution.closestPrimes(left, right);

        assertArrayEquals(expected, actual);
    }
}
