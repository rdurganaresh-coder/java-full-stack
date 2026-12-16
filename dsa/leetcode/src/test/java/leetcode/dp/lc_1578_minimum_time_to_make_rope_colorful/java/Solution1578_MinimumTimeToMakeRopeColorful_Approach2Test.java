package leetcode.dp.lc_1578_minimum_time_to_make_rope_colorful.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1578_MinimumTimeToMakeRopeColorful_Approach2}.
 * Problem: Minimum Time to Make Rope Colorful - https://leetcode.com/problems/minimum-time-to-make-rope-colorful/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1578_MinimumTimeToMakeRopeColorful_Approach2Test {

    private final Solution1578_MinimumTimeToMakeRopeColorful_Approach2 solution = new Solution1578_MinimumTimeToMakeRopeColorful_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  colors = "abaac", neededTime = [1,2,3,4,5]
        // Output: 3
        String colors = "abaac";
        int[] neededTime = new int[]{1, 2, 3, 4, 5};
        int expected = 3;

        int actual = solution.minCost(colors, neededTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  colors = "abc", neededTime = [1,2,3]
        // Output: 0
        String colors = "abc";
        int[] neededTime = new int[]{1, 2, 3};
        int expected = 0;

        int actual = solution.minCost(colors, neededTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  colors = "aabaa", neededTime = [1,2,3,4,1]
        // Output: 2
        String colors = "aabaa";
        int[] neededTime = new int[]{1, 2, 3, 4, 1};
        int expected = 2;

        int actual = solution.minCost(colors, neededTime);

        assertEquals(expected, actual);
    }
}
