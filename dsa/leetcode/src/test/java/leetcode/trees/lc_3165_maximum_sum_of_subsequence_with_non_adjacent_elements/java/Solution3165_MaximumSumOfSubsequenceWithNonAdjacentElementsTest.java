package leetcode.trees.lc_3165_maximum_sum_of_subsequence_with_non_adjacent_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements}.
 * Problem: Maximum Sum of Subsequence With Non-adjacent Elements - https://leetcode.com/problems/maximum-sum-of-subsequence-with-non-adjacent-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElementsTest {

    private final Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements solution = new Solution3165_MaximumSumOfSubsequenceWithNonAdjacentElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5,9], queries = [[1,-2],[0,-3]]
        // Output: 21
        int[] nums = new int[]{3, 5, 9};
        int[][] queries = new int[][]{{1, -2}, {0, -3}};
        int expected = 21;

        int actual = solution.maximumSumSubsequence(nums, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,-1], queries = [[0,-5]]
        // Output: 0
        int[] nums = new int[]{0, -1};
        int[][] queries = new int[][]{{0, -5}};
        int expected = 0;

        int actual = solution.maximumSumSubsequence(nums, queries);

        assertEquals(expected, actual);
    }
}
