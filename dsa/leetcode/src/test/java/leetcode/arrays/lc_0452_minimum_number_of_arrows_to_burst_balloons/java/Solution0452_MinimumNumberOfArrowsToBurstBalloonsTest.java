package leetcode.arrays.lc_0452_minimum_number_of_arrows_to_burst_balloons.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0452_MinimumNumberOfArrowsToBurstBalloons}.
 * Problem: Minimum Number of Arrows to Burst Balloons - https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0452_MinimumNumberOfArrowsToBurstBalloonsTest {

    private final Solution0452_MinimumNumberOfArrowsToBurstBalloons solution = new Solution0452_MinimumNumberOfArrowsToBurstBalloons();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  points = [[10,16],[2,8],[1,6],[7,12]]
        // Output: 2
        int[][] points = new int[][]{{10, 16}, {2, 8}, {1, 6}, {7, 12}};
        int expected = 2;

        int actual = solution.findMinArrowShots(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  points = [[1,2],[3,4],[5,6],[7,8]]
        // Output: 4
        int[][] points = new int[][]{{1, 2}, {3, 4}, {5, 6}, {7, 8}};
        int expected = 4;

        int actual = solution.findMinArrowShots(points);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  points = [[1,2],[2,3],[3,4],[4,5]]
        // Output: 2
        int[][] points = new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}};
        int expected = 2;

        int actual = solution.findMinArrowShots(points);

        assertEquals(expected, actual);
    }
}
