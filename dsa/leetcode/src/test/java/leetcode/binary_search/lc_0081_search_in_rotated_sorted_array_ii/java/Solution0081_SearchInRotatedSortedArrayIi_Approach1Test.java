package leetcode.binary_search.lc_0081_search_in_rotated_sorted_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0081_SearchInRotatedSortedArrayIi_Approach1}.
 * Problem: Search in Rotated Sorted Array II - https://leetcode.com/problems/search-in-rotated-sorted-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0081_SearchInRotatedSortedArrayIi_Approach1Test {

    private final Solution0081_SearchInRotatedSortedArrayIi_Approach1 solution = new Solution0081_SearchInRotatedSortedArrayIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,6,0,0,1,2], target = 0
        // Output: true
        int[] nums = new int[]{2, 5, 6, 0, 0, 1, 2};
        int target = 0;
        boolean expected = true;

        boolean actual = solution.search(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,5,6,0,0,1,2], target = 3
        // Output: false
        int[] nums = new int[]{2, 5, 6, 0, 0, 1, 2};
        int target = 3;
        boolean expected = false;

        boolean actual = solution.search(nums, target);

        assertEquals(expected, actual);
    }
}
