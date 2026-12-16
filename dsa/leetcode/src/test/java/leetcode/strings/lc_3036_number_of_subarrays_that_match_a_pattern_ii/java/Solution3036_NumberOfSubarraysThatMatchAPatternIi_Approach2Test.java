package leetcode.strings.lc_3036_number_of_subarrays_that_match_a_pattern_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2}.
 * Problem: Number of Subarrays That Match a Pattern II - https://leetcode.com/problems/number-of-subarrays-that-match-a-pattern-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2Test {

    private final Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2 solution = new Solution3036_NumberOfSubarraysThatMatchAPatternIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5,6], pattern = [1,1]
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        int[] pattern = new int[]{1, 1};
        int expected = 4;

        int actual = solution.countMatchingSubarrays(nums, pattern);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,4,1,3,5,5,3], pattern = [1,0,-1]
        // Output: 2
        int[] nums = new int[]{1, 4, 4, 1, 3, 5, 5, 3};
        int[] pattern = new int[]{1, 0, -1};
        int expected = 2;

        int actual = solution.countMatchingSubarrays(nums, pattern);

        assertEquals(expected, actual);
    }
}
