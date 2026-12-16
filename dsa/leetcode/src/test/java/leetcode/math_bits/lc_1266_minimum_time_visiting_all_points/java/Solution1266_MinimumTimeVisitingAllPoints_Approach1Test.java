package leetcode.math_bits.lc_1266_minimum_time_visiting_all_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1266_MinimumTimeVisitingAllPoints_Approach1}.
 * Problem: Minimum Time Visiting All Points - https://leetcode.com/problems/minimum-time-visiting-all-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1266_MinimumTimeVisitingAllPoints_Approach1Test {

    private final Solution1266_MinimumTimeVisitingAllPoints_Approach1 solution = new Solution1266_MinimumTimeVisitingAllPoints_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,1],[3,4],[-1,0]]
        // Output: 7
        int[][] points = new int[][]{{1, 1}, {3, 4}, {-1, 0}};
        int expected = 7;

        int actual = solution.minTimeToVisitAllPoints(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[3,2],[-2,2]]
        // Output: 5
        int[][] points = new int[][]{{3, 2}, {-2, 2}};
        int expected = 5;

        int actual = solution.minTimeToVisitAllPoints(points);

        assertEquals(expected, actual);
    }
}
