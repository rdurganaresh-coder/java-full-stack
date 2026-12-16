package leetcode.dp.lc_1755_closest_subsequence_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1755_ClosestSubsequenceSum}.
 * Problem: Closest Subsequence Sum - https://leetcode.com/problems/closest-subsequence-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1755_ClosestSubsequenceSumTest {

    private final Solution1755_ClosestSubsequenceSum solution = new Solution1755_ClosestSubsequenceSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,-7,3,5], goal = 6
        // Output: 0
        int[] nums = new int[]{5, -7, 3, 5};
        int goal = 6;
        int expected = 0;

        int actual = solution.minAbsDifference(nums, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [7,-9,15,-2], goal = -5
        // Output: 1
        int[] nums = new int[]{7, -9, 15, -2};
        int goal = -5;
        int expected = 1;

        int actual = solution.minAbsDifference(nums, goal);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3], goal = -7
        // Output: 7
        int[] nums = new int[]{1, 2, 3};
        int goal = -7;
        int expected = 7;

        int actual = solution.minAbsDifference(nums, goal);

        assertEquals(expected, actual);
    }
}
