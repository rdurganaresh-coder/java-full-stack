package leetcode.binary_search.lc_0033_search_in_rotated_sorted_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0033_SearchInRotatedSortedArray_Approach1}.
 * Problem: Search in Rotated Sorted Array - https://leetcode.com/problems/search-in-rotated-sorted-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0033_SearchInRotatedSortedArray_Approach1Test {

    private final Solution0033_SearchInRotatedSortedArray_Approach1 solution = new Solution0033_SearchInRotatedSortedArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,5,6,7,0,1,2], target = 0
        // Output: 4
        int[] nums = new int[]{4, 5, 6, 7, 0, 1, 2};
        int target = 0;
        int expected = 4;

        int actual = solution.search(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,6,7,0,1,2], target = 3
        // Output: -1
        int[] nums = new int[]{4, 5, 6, 7, 0, 1, 2};
        int target = 3;
        int expected = -1;

        int actual = solution.search(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1], target = 0
        // Output: -1
        int[] nums = new int[]{1};
        int target = 0;
        int expected = -1;

        int actual = solution.search(nums, target);

        assertEquals(expected, actual);
    }
}
