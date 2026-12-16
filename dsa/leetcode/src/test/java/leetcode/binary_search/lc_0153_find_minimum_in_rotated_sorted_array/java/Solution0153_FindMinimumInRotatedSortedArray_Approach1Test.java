package leetcode.binary_search.lc_0153_find_minimum_in_rotated_sorted_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0153_FindMinimumInRotatedSortedArray_Approach1}.
 * Problem: Find Minimum in Rotated Sorted Array - https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0153_FindMinimumInRotatedSortedArray_Approach1Test {

    private final Solution0153_FindMinimumInRotatedSortedArray_Approach1 solution = new Solution0153_FindMinimumInRotatedSortedArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,5,1,2]
        // Output: 1
        int[] nums = new int[]{3, 4, 5, 1, 2};
        int expected = 1;

        int actual = solution.findMin(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,6,7,0,1,2]
        // Output: 0
        int[] nums = new int[]{4, 5, 6, 7, 0, 1, 2};
        int expected = 0;

        int actual = solution.findMin(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [11,13,15,17]
        // Output: 11
        int[] nums = new int[]{11, 13, 15, 17};
        int expected = 11;

        int actual = solution.findMin(nums);

        assertEquals(expected, actual);
    }
}
