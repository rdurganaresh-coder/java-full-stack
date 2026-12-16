package leetcode.dp.lc_2547_minimum_cost_to_split_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2547_MinimumCostToSplitAnArray}.
 * Problem: Minimum Cost to Split an Array - https://leetcode.com/problems/minimum-cost-to-split-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2547_MinimumCostToSplitAnArrayTest {

    private final Solution2547_MinimumCostToSplitAnArray solution = new Solution2547_MinimumCostToSplitAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,2,1,3,3], k = 2
        // Output: 8
        int[] nums = new int[]{1, 2, 1, 2, 1, 3, 3};
        int k = 2;
        int expected = 8;

        int actual = solution.minCost(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,1,2,1], k = 2
        // Output: 6
        int[] nums = new int[]{1, 2, 1, 2, 1};
        int k = 2;
        int expected = 6;

        int actual = solution.minCost(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,1,2,1], k = 5
        // Output: 10
        int[] nums = new int[]{1, 2, 1, 2, 1};
        int k = 5;
        int expected = 10;

        int actual = solution.minCost(nums, k);

        assertEquals(expected, actual);
    }
}
