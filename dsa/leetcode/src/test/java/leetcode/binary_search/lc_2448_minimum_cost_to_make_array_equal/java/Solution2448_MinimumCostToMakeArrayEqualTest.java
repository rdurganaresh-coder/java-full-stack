package leetcode.binary_search.lc_2448_minimum_cost_to_make_array_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2448_MinimumCostToMakeArrayEqual}.
 * Problem: Minimum Cost to Make Array Equal - https://leetcode.com/problems/minimum-cost-to-make-array-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2448_MinimumCostToMakeArrayEqualTest {

    private final Solution2448_MinimumCostToMakeArrayEqual solution = new Solution2448_MinimumCostToMakeArrayEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,5,2], cost = [2,3,1,14]
        // Output: 8
        int[] nums = new int[]{1, 3, 5, 2};
        int[] cost = new int[]{2, 3, 1, 14};
        long expected = 8L;

        long actual = solution.minCost(nums, cost);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2,2,2], cost = [4,2,8,1,3]
        // Output: 0
        int[] nums = new int[]{2, 2, 2, 2, 2};
        int[] cost = new int[]{4, 2, 8, 1, 3};
        long expected = 0L;

        long actual = solution.minCost(nums, cost);

        assertEquals(expected, actual);
    }
}
