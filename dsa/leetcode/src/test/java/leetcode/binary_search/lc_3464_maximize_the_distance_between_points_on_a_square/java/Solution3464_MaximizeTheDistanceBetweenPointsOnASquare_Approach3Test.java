package leetcode.binary_search.lc_3464_maximize_the_distance_between_points_on_a_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3}.
 * Problem: Maximize the Distance Between Points on a Square - https://leetcode.com/problems/maximize-the-distance-between-points-on-a-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3Test {

    private final Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3 solution = new Solution3464_MaximizeTheDistanceBetweenPointsOnASquare_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  side = 2, points = [[0,2],[2,0],[2,2],[0,0]], k = 4
        // Output: 2
        int side = 2;
        int[][] points = new int[][]{{0, 2}, {2, 0}, {2, 2}, {0, 0}};
        int k = 4;
        int expected = 2;

        int actual = solution.maxDistance(side, points, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  side = 2, points = [[0,0],[1,2],[2,0],[2,2],[2,1]], k = 4
        // Output: 1
        int side = 2;
        int[][] points = new int[][]{{0, 0}, {1, 2}, {2, 0}, {2, 2}, {2, 1}};
        int k = 4;
        int expected = 1;

        int actual = solution.maxDistance(side, points, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  side = 2, points = [[0,0],[0,1],[0,2],[1,2],[2,0],[2,2],[2,1]], k = 5
        // Output: 1
        int side = 2;
        int[][] points = new int[][]{{0, 0}, {0, 1}, {0, 2}, {1, 2}, {2, 0}, {2, 2}, {2, 1}};
        int k = 5;
        int expected = 1;

        int actual = solution.maxDistance(side, points, k);

        assertEquals(expected, actual);
    }
}
