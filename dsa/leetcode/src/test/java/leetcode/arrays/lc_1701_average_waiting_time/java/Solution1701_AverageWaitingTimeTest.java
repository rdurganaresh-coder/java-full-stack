package leetcode.arrays.lc_1701_average_waiting_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1701_AverageWaitingTime}.
 * Problem: Average Waiting Time - https://leetcode.com/problems/average-waiting-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1701_AverageWaitingTimeTest {

    private final Solution1701_AverageWaitingTime solution = new Solution1701_AverageWaitingTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  customers = [[1,2],[2,5],[4,3]]
        // Output: 5.00000
        int[][] customers = new int[][]{{1, 2}, {2, 5}, {4, 3}};
        double expected = 5.0;

        double actual = solution.averageWaitingTime(customers);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  customers = [[5,2],[5,4],[10,3],[20,1]]
        // Output: 3.25000
        int[][] customers = new int[][]{{5, 2}, {5, 4}, {10, 3}, {20, 1}};
        double expected = 3.25;

        double actual = solution.averageWaitingTime(customers);

        assertEquals(expected, actual, 1e-5);
    }
}
