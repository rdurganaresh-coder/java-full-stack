package leetcode.dp.lc_0983_minimum_cost_for_tickets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0983_MinimumCostForTickets_Approach1}.
 * Problem: Minimum Cost For Tickets - https://leetcode.com/problems/minimum-cost-for-tickets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0983_MinimumCostForTickets_Approach1Test {

    private final Solution0983_MinimumCostForTickets_Approach1 solution = new Solution0983_MinimumCostForTickets_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  days = [1,4,6,7,8,20], costs = [2,7,15]
        // Output: 11
        int[] days = new int[]{1, 4, 6, 7, 8, 20};
        int[] costs = new int[]{2, 7, 15};
        int expected = 11;

        int actual = solution.mincostTickets(days, costs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  days = [1,2,3,4,5,6,7,8,9,10,30,31], costs = [2,7,15]
        // Output: 17
        int[] days = new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 30, 31};
        int[] costs = new int[]{2, 7, 15};
        int expected = 17;

        int actual = solution.mincostTickets(days, costs);

        assertEquals(expected, actual);
    }
}
