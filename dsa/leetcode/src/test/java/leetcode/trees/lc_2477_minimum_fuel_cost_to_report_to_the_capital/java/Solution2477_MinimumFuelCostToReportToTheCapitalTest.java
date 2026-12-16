package leetcode.trees.lc_2477_minimum_fuel_cost_to_report_to_the_capital.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2477_MinimumFuelCostToReportToTheCapital}.
 * Problem: Minimum Fuel Cost to Report to the Capital - https://leetcode.com/problems/minimum-fuel-cost-to-report-to-the-capital/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2477_MinimumFuelCostToReportToTheCapitalTest {

    private final Solution2477_MinimumFuelCostToReportToTheCapital solution = new Solution2477_MinimumFuelCostToReportToTheCapital();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  roads = [[0,1],[0,2],[0,3]], seats = 5
        // Output: 3
        int[][] roads = new int[][]{{0, 1}, {0, 2}, {0, 3}};
        int seats = 5;
        long expected = 3L;

        long actual = solution.minimumFuelCost(roads, seats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  roads = [[3,1],[3,2],[1,0],[0,4],[0,5],[4,6]], seats = 2
        // Output: 7
        int[][] roads = new int[][]{{3, 1}, {3, 2}, {1, 0}, {0, 4}, {0, 5}, {4, 6}};
        int seats = 2;
        long expected = 7L;

        long actual = solution.minimumFuelCost(roads, seats);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  roads = [], seats = 1
        // Output: 0
        int[][] roads = new int[][]{};
        int seats = 1;
        long expected = 0L;

        long actual = solution.minimumFuelCost(roads, seats);

        assertEquals(expected, actual);
    }
}
