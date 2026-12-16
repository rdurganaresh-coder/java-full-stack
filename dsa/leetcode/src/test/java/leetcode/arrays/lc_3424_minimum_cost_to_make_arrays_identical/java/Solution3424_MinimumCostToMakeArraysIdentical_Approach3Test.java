package leetcode.arrays.lc_3424_minimum_cost_to_make_arrays_identical.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3424_MinimumCostToMakeArraysIdentical_Approach3}.
 * Problem: Minimum Cost to Make Arrays Identical - https://leetcode.com/problems/minimum-cost-to-make-arrays-identical/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution3424_MinimumCostToMakeArraysIdentical_Approach3Test {

    private final Solution3424_MinimumCostToMakeArraysIdentical_Approach3 solution = new Solution3424_MinimumCostToMakeArraysIdentical_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [-7,9,5], brr = [7,-2,-5], k = 2
        // Output: 13
        int[] arr = new int[]{-7, 9, 5};
        int[] brr = new int[]{7, -2, -5};
        long k = 2L;
        long expected = 13L;

        long actual = solution.minCost(arr, brr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,1], brr = [2,1], k = 0
        // Output: 0
        int[] arr = new int[]{2, 1};
        int[] brr = new int[]{2, 1};
        long k = 0L;
        long expected = 0L;

        long actual = solution.minCost(arr, brr, k);

        assertEquals(expected, actual);
    }
}
