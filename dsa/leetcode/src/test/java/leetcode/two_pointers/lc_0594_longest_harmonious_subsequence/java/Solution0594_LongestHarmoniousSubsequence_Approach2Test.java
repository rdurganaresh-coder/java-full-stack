package leetcode.two_pointers.lc_0594_longest_harmonious_subsequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0594_LongestHarmoniousSubsequence_Approach2}.
 * Problem: Longest Harmonious Subsequence - https://leetcode.com/problems/longest-harmonious-subsequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0594_LongestHarmoniousSubsequence_Approach2Test {

    private final Solution0594_LongestHarmoniousSubsequence_Approach2 solution = new Solution0594_LongestHarmoniousSubsequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,2,5,2,3,7]
        // Output: 5
        int[] nums = new int[]{1, 3, 2, 2, 5, 2, 3, 7};
        int expected = 5;

        int actual = solution.findLHS(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4]
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 4};
        int expected = 2;

        int actual = solution.findLHS(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1, 1};
        int expected = 0;

        int actual = solution.findLHS(nums);

        assertEquals(expected, actual);
    }
}
