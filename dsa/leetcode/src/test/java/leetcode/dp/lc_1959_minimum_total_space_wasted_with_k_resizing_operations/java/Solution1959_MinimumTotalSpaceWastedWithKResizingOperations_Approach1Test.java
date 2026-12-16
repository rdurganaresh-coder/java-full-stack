package leetcode.dp.lc_1959_minimum_total_space_wasted_with_k_resizing_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1}.
 * Problem: Minimum Total Space Wasted With K Resizing Operations - https://leetcode.com/problems/minimum-total-space-wasted-with-k-resizing-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1Test {

    private final Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1 solution = new Solution1959_MinimumTotalSpaceWastedWithKResizingOperations_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [10,20], k = 0
        // Output: 10
        int[] nums = new int[]{10, 20};
        int k = 0;
        int expected = 10;

        int actual = solution.minSpaceWastedKResizing(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,20,30], k = 1
        // Output: 10
        int[] nums = new int[]{10, 20, 30};
        int k = 1;
        int expected = 10;

        int actual = solution.minSpaceWastedKResizing(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [10,20,15,30,20], k = 2
        // Output: 15
        int[] nums = new int[]{10, 20, 15, 30, 20};
        int k = 2;
        int expected = 15;

        int actual = solution.minSpaceWastedKResizing(nums, k);

        assertEquals(expected, actual);
    }
}
