package leetcode.math_bits.lc_3560_find_minimum_log_transportation_cost.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3560_FindMinimumLogTransportationCost_Approach1}.
 * Problem: Find Minimum Log Transportation Cost - https://leetcode.com/problems/find-minimum-log-transportation-cost/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3560_FindMinimumLogTransportationCost_Approach1Test {

    private final Solution3560_FindMinimumLogTransportationCost_Approach1 solution = new Solution3560_FindMinimumLogTransportationCost_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, m = 5, k = 5
        // Output: 5
        int n = 6;
        int m = 5;
        int k = 5;
        long expected = 5L;

        long actual = solution.minCuttingCost(n, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, m = 4, k = 6
        // Output: 0
        int n = 4;
        int m = 4;
        int k = 6;
        long expected = 0L;

        long actual = solution.minCuttingCost(n, m, k);

        assertEquals(expected, actual);
    }
}
