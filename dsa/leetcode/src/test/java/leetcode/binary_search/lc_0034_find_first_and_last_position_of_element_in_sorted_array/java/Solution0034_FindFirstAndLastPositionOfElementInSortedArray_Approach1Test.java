package leetcode.binary_search.lc_0034_find_first_and_last_position_of_element_in_sorted_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1}.
 * Problem: Find First and Last Position of Element in Sorted Array - https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1Test {

    private final Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1 solution = new Solution0034_FindFirstAndLastPositionOfElementInSortedArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,7,7,8,8,10], target = 8
        // Output: [3,4]
        int[] nums = new int[]{5, 7, 7, 8, 8, 10};
        int target = 8;
        int[] expected = new int[]{3, 4};

        int[] actual = solution.searchRange(nums, target);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,7,7,8,8,10], target = 6
        // Output: [-1,-1]
        int[] nums = new int[]{5, 7, 7, 8, 8, 10};
        int target = 6;
        int[] expected = new int[]{-1, -1};

        int[] actual = solution.searchRange(nums, target);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [], target = 0
        // Output: [-1,-1]
        int[] nums = new int[]{};
        int target = 0;
        int[] expected = new int[]{-1, -1};

        int[] actual = solution.searchRange(nums, target);

        assertArrayEquals(expected, actual);
    }
}
