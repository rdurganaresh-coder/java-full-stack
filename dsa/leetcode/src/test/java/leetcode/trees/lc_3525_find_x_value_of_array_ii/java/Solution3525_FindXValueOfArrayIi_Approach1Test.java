package leetcode.trees.lc_3525_find_x_value_of_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3525_FindXValueOfArrayIi_Approach1}.
 * Problem: Find X Value of Array II - https://leetcode.com/problems/find-x-value-of-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3525_FindXValueOfArrayIi_Approach1Test {

    private final Solution3525_FindXValueOfArrayIi_Approach1 solution = new Solution3525_FindXValueOfArrayIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], k = 3, queries = [[2,2,0,2],[3,3,3,0],[0,1,0,1]]
        // Output: [2,2,2]
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 3;
        int[][] queries = new int[][]{{2, 2, 0, 2}, {3, 3, 3, 0}, {0, 1, 0, 1}};
        int[] expected = new int[]{2, 2, 2};

        int[] actual = solution.resultArray(nums, k, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,4,8,16,32], k = 4, queries = [[0,2,0,2],[0,2,0,1]]
        // Output: [1,0]
        int[] nums = new int[]{1, 2, 4, 8, 16, 32};
        int k = 4;
        int[][] queries = new int[][]{{0, 2, 0, 2}, {0, 2, 0, 1}};
        int[] expected = new int[]{1, 0};

        int[] actual = solution.resultArray(nums, k, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,2,1,1], k = 2, queries = [[2,1,0,1]]
        // Output: [5]
        int[] nums = new int[]{1, 1, 2, 1, 1};
        int k = 2;
        int[][] queries = new int[][]{{2, 1, 0, 1}};
        int[] expected = new int[]{5};

        int[] actual = solution.resultArray(nums, k, queries);

        assertArrayEquals(expected, actual);
    }
}
