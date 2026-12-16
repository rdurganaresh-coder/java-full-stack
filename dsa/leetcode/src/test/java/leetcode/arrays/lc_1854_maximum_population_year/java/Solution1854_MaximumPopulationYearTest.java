package leetcode.arrays.lc_1854_maximum_population_year.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1854_MaximumPopulationYear}.
 * Problem: Maximum Population Year - https://leetcode.com/problems/maximum-population-year/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1854_MaximumPopulationYearTest {

    private final Solution1854_MaximumPopulationYear solution = new Solution1854_MaximumPopulationYear();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  logs = [[1993,1999],[2000,2010]]
        // Output: 1993
        int[][] logs = new int[][]{{1993, 1999}, {2000, 2010}};
        int expected = 1993;

        int actual = solution.maximumPopulation(logs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  logs = [[1950,1961],[1960,1971],[1970,1981]]
        // Output: 1960
        int[][] logs = new int[][]{{1950, 1961}, {1960, 1971}, {1970, 1981}};
        int expected = 1960;

        int actual = solution.maximumPopulation(logs);

        assertEquals(expected, actual);
    }
}
