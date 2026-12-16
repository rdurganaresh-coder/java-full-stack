package leetcode.heaps.lc_2462_total_cost_to_hire_k_workers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2462_TotalCostToHireKWorkers_Approach2}.
 * Problem: Total Cost to Hire K Workers - https://leetcode.com/problems/total-cost-to-hire-k-workers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2462_TotalCostToHireKWorkers_Approach2Test {

    private final Solution2462_TotalCostToHireKWorkers_Approach2 solution = new Solution2462_TotalCostToHireKWorkers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  costs = [17,12,10,2,7,2,11,20,8], k = 3, candidates = 4
        // Output: 11
        int[] costs = new int[]{17, 12, 10, 2, 7, 2, 11, 20, 8};
        int k = 3;
        int candidates = 4;
        long expected = 11L;

        long actual = solution.totalCost(costs, k, candidates);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  costs = [1,2,4,1], k = 3, candidates = 3
        // Output: 4
        int[] costs = new int[]{1, 2, 4, 1};
        int k = 3;
        int candidates = 3;
        long expected = 4L;

        long actual = solution.totalCost(costs, k, candidates);

        assertEquals(expected, actual);
    }
}
