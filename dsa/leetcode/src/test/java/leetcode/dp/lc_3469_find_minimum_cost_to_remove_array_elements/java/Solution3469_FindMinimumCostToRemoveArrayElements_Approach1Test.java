package leetcode.dp.lc_3469_find_minimum_cost_to_remove_array_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3469_FindMinimumCostToRemoveArrayElements_Approach1}.
 * Problem: Find Minimum Cost to Remove Array Elements - https://leetcode.com/problems/find-minimum-cost-to-remove-array-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3469_FindMinimumCostToRemoveArrayElements_Approach1Test {

    private final Solution3469_FindMinimumCostToRemoveArrayElements_Approach1 solution = new Solution3469_FindMinimumCostToRemoveArrayElements_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [6,2,8,4]
        // Output: 12
        int[] nums = new int[]{6, 2, 8, 4};
        int expected = 12;

        int actual = solution.minCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,3,3]
        // Output: 5
        int[] nums = new int[]{2, 1, 3, 3};
        int expected = 5;

        int actual = solution.minCost(nums);

        assertEquals(expected, actual);
    }
}
