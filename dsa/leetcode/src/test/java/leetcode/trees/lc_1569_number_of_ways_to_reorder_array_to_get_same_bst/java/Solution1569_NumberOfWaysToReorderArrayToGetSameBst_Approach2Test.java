package leetcode.trees.lc_1569_number_of_ways_to_reorder_array_to_get_same_bst.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2}.
 * Problem: Number of Ways to Reorder Array to Get Same BST - https://leetcode.com/problems/number-of-ways-to-reorder-array-to-get-same-bst/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2Test {

    private final Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2 solution = new Solution1569_NumberOfWaysToReorderArrayToGetSameBst_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3]
        // Output: 1
        int[] nums = new int[]{2, 1, 3};
        int expected = 1;

        int actual = solution.numOfWays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,5,1,2]
        // Output: 5
        int[] nums = new int[]{3, 4, 5, 1, 2};
        int expected = 5;

        int actual = solution.numOfWays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int expected = 0;

        int actual = solution.numOfWays(nums);

        assertEquals(expected, actual);
    }
}
