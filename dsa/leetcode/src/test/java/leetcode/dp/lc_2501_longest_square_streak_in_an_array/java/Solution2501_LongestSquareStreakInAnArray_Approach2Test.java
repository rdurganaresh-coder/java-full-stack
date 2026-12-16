package leetcode.dp.lc_2501_longest_square_streak_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2501_LongestSquareStreakInAnArray_Approach2}.
 * Problem: Longest Square Streak in an Array - https://leetcode.com/problems/longest-square-streak-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2501_LongestSquareStreakInAnArray_Approach2Test {

    private final Solution2501_LongestSquareStreakInAnArray_Approach2 solution = new Solution2501_LongestSquareStreakInAnArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,6,16,8,2]
        // Output: 3
        int[] nums = new int[]{4, 3, 6, 16, 8, 2};
        int expected = 3;

        int actual = solution.longestSquareStreak(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,5,6,7]
        // Output: -1
        int[] nums = new int[]{2, 3, 5, 6, 7};
        int expected = -1;

        int actual = solution.longestSquareStreak(nums);

        assertEquals(expected, actual);
    }
}
