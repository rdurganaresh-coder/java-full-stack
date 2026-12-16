package leetcode.arrays.lc_3111_minimum_rectangles_to_cover_points.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3111_MinimumRectanglesToCoverPoints}.
 * Problem: Minimum Rectangles to Cover Points - https://leetcode.com/problems/minimum-rectangles-to-cover-points/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3111_MinimumRectanglesToCoverPointsTest {

    private final Solution3111_MinimumRectanglesToCoverPoints solution = new Solution3111_MinimumRectanglesToCoverPoints();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[2,1],[1,0],[1,4],[1,8],[3,5],[4,6]], w = 1
        // Output: 2
        int[][] points = new int[][]{{2, 1}, {1, 0}, {1, 4}, {1, 8}, {3, 5}, {4, 6}};
        int w = 1;
        int expected = 2;

        int actual = solution.minRectanglesToCoverPoints(points, w);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[0,0],[1,1],[2,2],[3,3],[4,4],[5,5],[6,6]], w = 2
        // Output: 3
        int[][] points = new int[][]{{0, 0}, {1, 1}, {2, 2}, {3, 3}, {4, 4}, {5, 5}, {6, 6}};
        int w = 2;
        int expected = 3;

        int actual = solution.minRectanglesToCoverPoints(points, w);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[2,3],[1,2]], w = 0
        // Output: 2
        int[][] points = new int[][]{{2, 3}, {1, 2}};
        int w = 0;
        int expected = 2;

        int actual = solution.minRectanglesToCoverPoints(points, w);

        assertEquals(expected, actual);
    }
}
