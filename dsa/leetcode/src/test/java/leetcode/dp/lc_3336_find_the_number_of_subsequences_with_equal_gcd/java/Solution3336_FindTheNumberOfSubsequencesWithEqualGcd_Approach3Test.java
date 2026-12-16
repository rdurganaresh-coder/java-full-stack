package leetcode.dp.lc_3336_find_the_number_of_subsequences_with_equal_gcd.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3}.
 * Problem: Find the Number of Subsequences With Equal GCD - https://leetcode.com/problems/find-the-number-of-subsequences-with-equal-gcd/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3Test {

    private final Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3 solution = new Solution3336_FindTheNumberOfSubsequencesWithEqualGcd_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4]
        // Output: 10
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 10;

        int actual = solution.subsequencePairCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,20,30]
        // Output: 2
        int[] nums = new int[]{10, 20, 30};
        int expected = 2;

        int actual = solution.subsequencePairCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,1]
        // Output: 50
        int[] nums = new int[]{1, 1, 1, 1};
        int expected = 50;

        int actual = solution.subsequencePairCount(nums);

        assertEquals(expected, actual);
    }
}
