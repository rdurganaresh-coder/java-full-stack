package leetcode.dp.lc_1937_maximum_number_of_points_with_cost.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1937_MaximumNumberOfPointsWithCost_Approach2}.
 * Problem: Maximum Number of Points with Cost - https://leetcode.com/problems/maximum-number-of-points-with-cost/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1937_MaximumNumberOfPointsWithCost_Approach2Test {

    private final Solution1937_MaximumNumberOfPointsWithCost_Approach2 solution = new Solution1937_MaximumNumberOfPointsWithCost_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,2,3],[1,5,1],[3,1,1]]
        // Output: 9
        int[][] points = new int[][]{{1, 2, 3}, {1, 5, 1}, {3, 1, 1}};
        long expected = 9L;

        long actual = solution.maxPoints(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,5],[2,3],[4,2]]
        // Output: 11
        int[][] points = new int[][]{{1, 5}, {2, 3}, {4, 2}};
        long expected = 11L;

        long actual = solution.maxPoints(points);

        assertEquals(expected, actual);
    }
}
