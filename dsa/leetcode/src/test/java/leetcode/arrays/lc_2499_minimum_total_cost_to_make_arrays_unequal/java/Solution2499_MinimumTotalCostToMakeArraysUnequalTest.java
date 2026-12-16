package leetcode.arrays.lc_2499_minimum_total_cost_to_make_arrays_unequal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2499_MinimumTotalCostToMakeArraysUnequal}.
 * Problem: Minimum Total Cost to Make Arrays Unequal - https://leetcode.com/problems/minimum-total-cost-to-make-arrays-unequal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2499_MinimumTotalCostToMakeArraysUnequalTest {

    private final Solution2499_MinimumTotalCostToMakeArraysUnequal solution = new Solution2499_MinimumTotalCostToMakeArraysUnequal();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,3,4,5], nums2 = [1,2,3,4,5]
        // Output: 10
        int[] nums1 = new int[]{1, 2, 3, 4, 5};
        int[] nums2 = new int[]{1, 2, 3, 4, 5};
        long expected = 10L;

        long actual = solution.minimumTotalCost(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,2,2,1,3], nums2 = [1,2,2,3,3]
        // Output: 10
        int[] nums1 = new int[]{2, 2, 2, 1, 3};
        int[] nums2 = new int[]{1, 2, 2, 3, 3};
        long expected = 10L;

        long actual = solution.minimumTotalCost(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,2,2], nums2 = [1,2,2]
        // Output: -1
        int[] nums1 = new int[]{1, 2, 2};
        int[] nums2 = new int[]{1, 2, 2};
        long expected = -1L;

        long actual = solution.minimumTotalCost(nums1, nums2);

        assertEquals(expected, actual);
    }
}
