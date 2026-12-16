package leetcode.dp.lc_1411_number_of_ways_to_paint_n_3_grid.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1411_NumberOfWaysToPaintN3Grid_Approach3}.
 * Problem: Number of Ways to Paint N x 3 Grid - https://leetcode.com/problems/number-of-ways-to-paint-n-3-grid/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1411_NumberOfWaysToPaintN3Grid_Approach3Test {

    private final Solution1411_NumberOfWaysToPaintN3Grid_Approach3 solution = new Solution1411_NumberOfWaysToPaintN3Grid_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 12
        int n = 1;
        int expected = 12;

        int actual = solution.numOfWays(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5000
        // Output: 30228214
        int n = 5000;
        int expected = 30228214;

        int actual = solution.numOfWays(n);

        assertEquals(expected, actual);
    }
}
