package leetcode.graphs.lc_1976_number_of_ways_to_arrive_at_destination.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1976_NumberOfWaysToArriveAtDestination_Approach2}.
 * Problem: Number of Ways to Arrive at Destination - https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1976_NumberOfWaysToArriveAtDestination_Approach2Test {

    private final Solution1976_NumberOfWaysToArriveAtDestination_Approach2 solution = new Solution1976_NumberOfWaysToArriveAtDestination_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, roads = [[0,6,7],[0,1,2],[1,2,3],[1,3,3],[6,3,3],[3,5,1],[6,5,1],[2,5,1],[0,4,5],[4,6,2]]
        // Output: 4
        int n = 7;
        int[][] roads = new int[][]{{0, 6, 7}, {0, 1, 2}, {1, 2, 3}, {1, 3, 3}, {6, 3, 3}, {3, 5, 1}, {6, 5, 1}, {2, 5, 1}, {0, 4, 5}, {4, 6, 2}};
        int expected = 4;

        int actual = solution.countPaths(n, roads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, roads = [[1,0,10]]
        // Output: 1
        int n = 2;
        int[][] roads = new int[][]{{1, 0, 10}};
        int expected = 1;

        int actual = solution.countPaths(n, roads);

        assertEquals(expected, actual);
    }
}
