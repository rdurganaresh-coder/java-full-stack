package leetcode.arrays.lc_0724_find_pivot_index.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0724_FindPivotIndex_Approach1}.
 * Problem: Find Pivot Index - https://leetcode.com/problems/find-pivot-index/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0724_FindPivotIndex_Approach1Test {

    private final Solution0724_FindPivotIndex_Approach1 solution = new Solution0724_FindPivotIndex_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,7,3,6,5,6]
        // Output: 3
        int[] nums = new int[]{1, 7, 3, 6, 5, 6};
        int expected = 3;

        int actual = solution.pivotIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3]
        // Output: -1
        int[] nums = new int[]{1, 2, 3};
        int expected = -1;

        int actual = solution.pivotIndex(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,1,-1]
        // Output: 0
        int[] nums = new int[]{2, 1, -1};
        int expected = 0;

        int actual = solution.pivotIndex(nums);

        assertEquals(expected, actual);
    }
}
