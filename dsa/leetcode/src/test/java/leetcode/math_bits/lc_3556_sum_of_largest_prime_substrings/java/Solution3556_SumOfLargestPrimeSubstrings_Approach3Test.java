package leetcode.math_bits.lc_3556_sum_of_largest_prime_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3556_SumOfLargestPrimeSubstrings_Approach3}.
 * Problem: Sum of Largest Prime Substrings - https://leetcode.com/problems/sum-of-largest-prime-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3556_SumOfLargestPrimeSubstrings_Approach3Test {

    private final Solution3556_SumOfLargestPrimeSubstrings_Approach3 solution = new Solution3556_SumOfLargestPrimeSubstrings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "12234"
        // Output: 1469
        String s = "12234";
        long expected = 1469L;

        long actual = solution.sumOfLargestPrimes(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "111"
        // Output: 11
        String s = "111";
        long expected = 11L;

        long actual = solution.sumOfLargestPrimes(s);

        assertEquals(expected, actual);
    }
}
