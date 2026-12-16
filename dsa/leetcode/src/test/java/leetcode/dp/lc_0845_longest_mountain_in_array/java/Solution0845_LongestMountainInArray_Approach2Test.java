package leetcode.dp.lc_0845_longest_mountain_in_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0845_LongestMountainInArray_Approach2}.
 * Problem: Longest Mountain in Array - https://leetcode.com/problems/longest-mountain-in-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0845_LongestMountainInArray_Approach2Test {

    private final Solution0845_LongestMountainInArray_Approach2 solution = new Solution0845_LongestMountainInArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [2,1,4,7,3,2,5]
        // Output: 5
        int[] arr = new int[]{2, 1, 4, 7, 3, 2, 5};
        int expected = 5;

        int actual = solution.longestMountain(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,2,2]
        // Output: 0
        int[] arr = new int[]{2, 2, 2};
        int expected = 0;

        int actual = solution.longestMountain(arr);

        assertEquals(expected, actual);
    }
}
