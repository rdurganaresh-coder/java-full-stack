package leetcode.dp.lc_1671_minimum_number_of_removals_to_make_mountain_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2}.
 * Problem: Minimum Number of Removals to Make Mountain Array - https://leetcode.com/problems/minimum-number-of-removals-to-make-mountain-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2Test {

    private final Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2 solution = new Solution1671_MinimumNumberOfRemovalsToMakeMountainArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,1]
        // Output: 0
        int[] nums = new int[]{1, 3, 1};
        int expected = 0;

        int actual = solution.minimumMountainRemovals(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,1,5,6,2,3,1]
        // Output: 3
        int[] nums = new int[]{2, 1, 1, 5, 6, 2, 3, 1};
        int expected = 3;

        int actual = solution.minimumMountainRemovals(nums);

        assertEquals(expected, actual);
    }
}
