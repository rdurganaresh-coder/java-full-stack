package leetcode.arrays.lc_2644_find_the_maximum_divisibility_score.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2644_FindTheMaximumDivisibilityScore_Approach1}.
 * Problem: Find the Maximum Divisibility Score - https://leetcode.com/problems/find-the-maximum-divisibility-score/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2644_FindTheMaximumDivisibilityScore_Approach1Test {

    private final Solution2644_FindTheMaximumDivisibilityScore_Approach1 solution = new Solution2644_FindTheMaximumDivisibilityScore_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,9,15,50], divisors = [5,3,7,2]
        // Output: 2
        int[] nums = new int[]{2, 9, 15, 50};
        int[] divisors = new int[]{5, 3, 7, 2};
        int expected = 2;

        int actual = solution.maxDivScore(nums, divisors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,7,9,3,9], divisors = [5,2,3]
        // Output: 3
        int[] nums = new int[]{4, 7, 9, 3, 9};
        int[] divisors = new int[]{5, 2, 3};
        int expected = 3;

        int actual = solution.maxDivScore(nums, divisors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [20,14,21,10], divisors = [10,16,20]
        // Output: 10
        int[] nums = new int[]{20, 14, 21, 10};
        int[] divisors = new int[]{10, 16, 20};
        int expected = 10;

        int actual = solution.maxDivScore(nums, divisors);

        assertEquals(expected, actual);
    }
}
