package leetcode.binary_search.lc_3143_maximum_points_inside_the_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3143_MaximumPointsInsideTheSquare}.
 * Problem: Maximum Points Inside the Square - https://leetcode.com/problems/maximum-points-inside-the-square/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution3143_MaximumPointsInsideTheSquareTest {

    private final Solution3143_MaximumPointsInsideTheSquare solution = new Solution3143_MaximumPointsInsideTheSquare();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[2,2],[-1,-2],[-4,4],[-3,1],[3,-3]], s = "abdca"
        // Output: 2
        int[][] points = new int[][]{{2, 2}, {-1, -2}, {-4, 4}, {-3, 1}, {3, -3}};
        String s = "abdca";
        int expected = 2;

        int actual = solution.maxPointsInsideSquare(points, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,1],[-2,-2],[-2,2]], s = "abb"
        // Output: 1
        int[][] points = new int[][]{{1, 1}, {-2, -2}, {-2, 2}};
        String s = "abb";
        int expected = 1;

        int actual = solution.maxPointsInsideSquare(points, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[1,1],[-1,-1],[2,-2]], s = "ccd"
        // Output: 0
        int[][] points = new int[][]{{1, 1}, {-1, -1}, {2, -2}};
        String s = "ccd";
        int expected = 0;

        int actual = solution.maxPointsInsideSquare(points, s);

        assertEquals(expected, actual);
    }
}
