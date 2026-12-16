package leetcode.trees.lc_2407_longest_increasing_subsequence_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2407_LongestIncreasingSubsequenceIi}.
 * Problem: Longest Increasing Subsequence II - https://leetcode.com/problems/longest-increasing-subsequence-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2407_LongestIncreasingSubsequenceIiTest {

    private final Solution2407_LongestIncreasingSubsequenceIi solution = new Solution2407_LongestIncreasingSubsequenceIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,1,4,3,4,5,8,15], k = 3
        // Output: 5
        int[] nums = new int[]{4, 2, 1, 4, 3, 4, 5, 8, 15};
        int k = 3;
        int expected = 5;

        int actual = solution.lengthOfLIS(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,4,5,1,8,12,4,7], k = 5
        // Output: 4
        int[] nums = new int[]{7, 4, 5, 1, 8, 12, 4, 7};
        int k = 5;
        int expected = 4;

        int actual = solution.lengthOfLIS(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,5], k = 1
        // Output: 1
        int[] nums = new int[]{1, 5};
        int k = 1;
        int expected = 1;

        int actual = solution.lengthOfLIS(nums, k);

        assertEquals(expected, actual);
    }
}
