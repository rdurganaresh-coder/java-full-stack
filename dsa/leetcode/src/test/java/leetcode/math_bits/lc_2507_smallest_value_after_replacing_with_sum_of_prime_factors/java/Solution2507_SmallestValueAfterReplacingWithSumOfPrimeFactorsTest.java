package leetcode.math_bits.lc_2507_smallest_value_after_replacing_with_sum_of_prime_factors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors}.
 * Problem: Smallest Value After Replacing With Sum of Prime Factors - https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactorsTest {

    private final Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors solution = new Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 15
        // Output: 5
        int n = 15;
        int expected = 5;

        int actual = solution.smallestValue(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: 3
        int n = 3;
        int expected = 3;

        int actual = solution.smallestValue(n);

        assertEquals(expected, actual);
    }
}
