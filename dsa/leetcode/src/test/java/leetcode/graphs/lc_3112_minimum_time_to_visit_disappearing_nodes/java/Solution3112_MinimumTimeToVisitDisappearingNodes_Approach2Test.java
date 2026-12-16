package leetcode.graphs.lc_3112_minimum_time_to_visit_disappearing_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2}.
 * Problem: Minimum Time to Visit Disappearing Nodes - https://leetcode.com/problems/minimum-time-to-visit-disappearing-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2Test {

    private final Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2 solution = new Solution3112_MinimumTimeToVisitDisappearingNodes_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,1,5]
        // Output: [0,-1,4]
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 2}, {1, 2, 1}, {0, 2, 4}};
        int[] disappear = new int[]{1, 1, 5};
        int[] expected = new int[]{0, -1, 4};

        int[] actual = solution.minimumTime(n, edges, disappear);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1,2],[1,2,1],[0,2,4]], disappear = [1,3,5]
        // Output: [0,2,3]
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 2}, {1, 2, 1}, {0, 2, 4}};
        int[] disappear = new int[]{1, 3, 5};
        int[] expected = new int[]{0, 2, 3};

        int[] actual = solution.minimumTime(n, edges, disappear);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, edges = [[0,1,1]], disappear = [1,1]
        // Output: [0,-1]
        int n = 2;
        int[][] edges = new int[][]{{0, 1, 1}};
        int[] disappear = new int[]{1, 1};
        int[] expected = new int[]{0, -1};

        int[] actual = solution.minimumTime(n, edges, disappear);

        assertArrayEquals(expected, actual);
    }
}
