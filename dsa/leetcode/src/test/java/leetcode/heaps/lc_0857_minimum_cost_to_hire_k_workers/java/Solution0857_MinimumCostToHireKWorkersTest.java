package leetcode.heaps.lc_0857_minimum_cost_to_hire_k_workers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0857_MinimumCostToHireKWorkers}.
 * Problem: Minimum Cost to Hire K Workers - https://leetcode.com/problems/minimum-cost-to-hire-k-workers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0857_MinimumCostToHireKWorkersTest {

    private final Solution0857_MinimumCostToHireKWorkers solution = new Solution0857_MinimumCostToHireKWorkers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  quality = [10,20,5], wage = [70,50,30], k = 2
        // Output: 105.00000
        int[] quality = new int[]{10, 20, 5};
        int[] wage = new int[]{70, 50, 30};
        int k = 2;
        double expected = 105.0;

        double actual = solution.mincostToHireWorkers(quality, wage, k);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  quality = [3,1,10,10,1], wage = [4,8,2,2,7], k = 3
        // Output: 30.66667
        int[] quality = new int[]{3, 1, 10, 10, 1};
        int[] wage = new int[]{4, 8, 2, 2, 7};
        int k = 3;
        double expected = 30.66667;

        double actual = solution.mincostToHireWorkers(quality, wage, k);

        assertEquals(expected, actual, 1e-5);
    }
}
