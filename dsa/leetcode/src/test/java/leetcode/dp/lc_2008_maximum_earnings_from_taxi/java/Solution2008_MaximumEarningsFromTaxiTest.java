package leetcode.dp.lc_2008_maximum_earnings_from_taxi.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2008_MaximumEarningsFromTaxi}.
 * Problem: Maximum Earnings From Taxi - https://leetcode.com/problems/maximum-earnings-from-taxi/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2008_MaximumEarningsFromTaxiTest {

    private final Solution2008_MaximumEarningsFromTaxi solution = new Solution2008_MaximumEarningsFromTaxi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, rides = [[2,5,4],[1,5,1]]
        // Output: 7
        int n = 5;
        int[][] rides = new int[][]{{2, 5, 4}, {1, 5, 1}};
        long expected = 7L;

        long actual = solution.maxTaxiEarnings(n, rides);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 20, rides = [[1,6,1],[3,10,2],[10,12,3],[11,12,2],[12,15,2],[13,18,1]]
        // Output: 20
        int n = 20;
        int[][] rides = new int[][]{{1, 6, 1}, {3, 10, 2}, {10, 12, 3}, {11, 12, 2}, {12, 15, 2}, {13, 18, 1}};
        long expected = 20L;

        long actual = solution.maxTaxiEarnings(n, rides);

        assertEquals(expected, actual);
    }
}
