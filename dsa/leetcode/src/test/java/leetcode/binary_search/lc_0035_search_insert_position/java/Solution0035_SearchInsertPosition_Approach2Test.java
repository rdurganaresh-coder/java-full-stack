package leetcode.binary_search.lc_0035_search_insert_position.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0035_SearchInsertPosition_Approach2}.
 * Problem: Search Insert Position - https://leetcode.com/problems/search-insert-position/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0035_SearchInsertPosition_Approach2Test {

    private final Solution0035_SearchInsertPosition_Approach2 solution = new Solution0035_SearchInsertPosition_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5,6], target = 5
        // Output: 2
        int[] nums = new int[]{1, 3, 5, 6};
        int target = 5;
        int expected = 2;

        int actual = solution.searchInsert(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,5,6], target = 2
        // Output: 1
        int[] nums = new int[]{1, 3, 5, 6};
        int target = 2;
        int expected = 1;

        int actual = solution.searchInsert(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,3,5,6], target = 7
        // Output: 4
        int[] nums = new int[]{1, 3, 5, 6};
        int target = 7;
        int expected = 4;

        int actual = solution.searchInsert(nums, target);

        assertEquals(expected, actual);
    }
}
