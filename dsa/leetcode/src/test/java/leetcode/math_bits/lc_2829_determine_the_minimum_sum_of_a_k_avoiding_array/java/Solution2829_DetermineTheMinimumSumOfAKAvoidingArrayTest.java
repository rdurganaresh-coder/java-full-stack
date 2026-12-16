package leetcode.math_bits.lc_2829_determine_the_minimum_sum_of_a_k_avoiding_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2829_DetermineTheMinimumSumOfAKAvoidingArray}.
 * Problem: Determine the Minimum Sum of a k-avoiding Array - https://leetcode.com/problems/determine-the-minimum-sum-of-a-k-avoiding-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2829_DetermineTheMinimumSumOfAKAvoidingArrayTest {

    private final Solution2829_DetermineTheMinimumSumOfAKAvoidingArray solution = new Solution2829_DetermineTheMinimumSumOfAKAvoidingArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, k = 4
        // Output: 18
        int n = 5;
        int k = 4;
        int expected = 18;

        int actual = solution.minimumSum(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, k = 6
        // Output: 3
        int n = 2;
        int k = 6;
        int expected = 3;

        int actual = solution.minimumSum(n, k);

        assertEquals(expected, actual);
    }
}
