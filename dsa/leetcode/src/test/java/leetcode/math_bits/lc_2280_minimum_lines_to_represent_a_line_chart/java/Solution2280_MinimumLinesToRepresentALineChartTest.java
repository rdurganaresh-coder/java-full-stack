package leetcode.math_bits.lc_2280_minimum_lines_to_represent_a_line_chart.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2280_MinimumLinesToRepresentALineChart}.
 * Problem: Minimum Lines to Represent a Line Chart - https://leetcode.com/problems/minimum-lines-to-represent-a-line-chart/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2280_MinimumLinesToRepresentALineChartTest {

    private final Solution2280_MinimumLinesToRepresentALineChart solution = new Solution2280_MinimumLinesToRepresentALineChart();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stockPrices = [[1,7],[2,6],[3,5],[4,4],[5,4],[6,3],[7,2],[8,1]]
        // Output: 3
        int[][] stockPrices = new int[][]{{1, 7}, {2, 6}, {3, 5}, {4, 4}, {5, 4}, {6, 3}, {7, 2}, {8, 1}};
        int expected = 3;

        int actual = solution.minimumLines(stockPrices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stockPrices = [[3,4],[1,2],[7,8],[2,3]]
        // Output: 1
        int[][] stockPrices = new int[][]{{3, 4}, {1, 2}, {7, 8}, {2, 3}};
        int expected = 1;

        int actual = solution.minimumLines(stockPrices);

        assertEquals(expected, actual);
    }
}
