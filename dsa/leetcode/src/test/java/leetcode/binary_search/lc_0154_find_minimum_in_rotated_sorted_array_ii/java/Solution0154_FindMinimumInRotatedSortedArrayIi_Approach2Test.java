package leetcode.binary_search.lc_0154_find_minimum_in_rotated_sorted_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2}.
 * Problem: Find Minimum in Rotated Sorted Array II - https://leetcode.com/problems/find-minimum-in-rotated-sorted-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2Test {

    private final Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2 solution = new Solution0154_FindMinimumInRotatedSortedArrayIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5]
        // Output: 1
        int[] nums = new int[]{1, 3, 5};
        int expected = 1;

        int actual = solution.findMin(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2,0,1]
        // Output: 0
        int[] nums = new int[]{2, 2, 2, 0, 1};
        int expected = 0;

        int actual = solution.findMin(nums);

        assertEquals(expected, actual);
    }
}
