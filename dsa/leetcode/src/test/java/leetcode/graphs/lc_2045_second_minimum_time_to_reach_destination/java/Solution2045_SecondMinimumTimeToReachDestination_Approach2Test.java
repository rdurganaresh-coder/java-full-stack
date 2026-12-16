package leetcode.graphs.lc_2045_second_minimum_time_to_reach_destination.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2045_SecondMinimumTimeToReachDestination_Approach2}.
 * Problem: Second Minimum Time to Reach Destination - https://leetcode.com/problems/second-minimum-time-to-reach-destination/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2045_SecondMinimumTimeToReachDestination_Approach2Test {

    private final Solution2045_SecondMinimumTimeToReachDestination_Approach2 solution = new Solution2045_SecondMinimumTimeToReachDestination_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[1,2],[1,3],[1,4],[3,4],[4,5]], time = 3, change = 5
        // Output: 13
        int n = 5;
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {1, 4}, {3, 4}, {4, 5}};
        int time = 3;
        int change = 5;
        int expected = 13;

        int actual = solution.secondMinimum(n, edges, time, change);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, edges = [[1,2]], time = 3, change = 2
        // Output: 11
        int n = 2;
        int[][] edges = new int[][]{{1, 2}};
        int time = 3;
        int change = 2;
        int expected = 11;

        int actual = solution.secondMinimum(n, edges, time, change);

        assertEquals(expected, actual);
    }
}
