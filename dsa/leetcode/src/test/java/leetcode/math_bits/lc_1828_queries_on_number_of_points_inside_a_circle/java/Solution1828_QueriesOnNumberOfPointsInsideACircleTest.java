package leetcode.math_bits.lc_1828_queries_on_number_of_points_inside_a_circle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1828_QueriesOnNumberOfPointsInsideACircle}.
 * Problem: Queries on Number of Points Inside a Circle - https://leetcode.com/problems/queries-on-number-of-points-inside-a-circle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1828_QueriesOnNumberOfPointsInsideACircleTest {

    private final Solution1828_QueriesOnNumberOfPointsInsideACircle solution = new Solution1828_QueriesOnNumberOfPointsInsideACircle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[1,3],[3,3],[5,3],[2,2]], queries = [[2,3,1],[4,3,1],[1,1,2]]
        // Output: [3,2,2]
        int[][] points = new int[][]{{1, 3}, {3, 3}, {5, 3}, {2, 2}};
        int[][] queries = new int[][]{{2, 3, 1}, {4, 3, 1}, {1, 1, 2}};
        int[] expected = new int[]{3, 2, 2};

        int[] actual = solution.countPoints(points, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[2,2],[3,3],[4,4],[5,5]], queries = [[1,2,2],[2,2,2],[4,3,2],[4,3,3]]
        // Output: [2,3,2,4]
        int[][] points = new int[][]{{1, 1}, {2, 2}, {3, 3}, {4, 4}, {5, 5}};
        int[][] queries = new int[][]{{1, 2, 2}, {2, 2, 2}, {4, 3, 2}, {4, 3, 3}};
        int[] expected = new int[]{2, 3, 2, 4};

        int[] actual = solution.countPoints(points, queries);

        assertArrayEquals(expected, actual);
    }
}
