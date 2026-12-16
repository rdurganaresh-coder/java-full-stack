package leetcode.backtracking.lc_2065_maximum_path_quality_of_a_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2065_MaximumPathQualityOfAGraph_Approach2}.
 * Problem: Maximum Path Quality of a Graph - https://leetcode.com/problems/maximum-path-quality-of-a-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2065_MaximumPathQualityOfAGraph_Approach2Test {

    private final Solution2065_MaximumPathQualityOfAGraph_Approach2 solution = new Solution2065_MaximumPathQualityOfAGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  values = [0,32,10,43], edges = [[0,1,10],[1,2,15],[0,3,10]], maxTime = 49
        // Output: 75
        int[] values = new int[]{0, 32, 10, 43};
        int[][] edges = new int[][]{{0, 1, 10}, {1, 2, 15}, {0, 3, 10}};
        int maxTime = 49;
        int expected = 75;

        int actual = solution.maximalPathQuality(values, edges, maxTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  values = [5,10,15,20], edges = [[0,1,10],[1,2,10],[0,3,10]], maxTime = 30
        // Output: 25
        int[] values = new int[]{5, 10, 15, 20};
        int[][] edges = new int[][]{{0, 1, 10}, {1, 2, 10}, {0, 3, 10}};
        int maxTime = 30;
        int expected = 25;

        int actual = solution.maximalPathQuality(values, edges, maxTime);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  values = [1,2,3,4], edges = [[0,1,10],[1,2,11],[2,3,12],[1,3,13]], maxTime = 50
        // Output: 7
        int[] values = new int[]{1, 2, 3, 4};
        int[][] edges = new int[][]{{0, 1, 10}, {1, 2, 11}, {2, 3, 12}, {1, 3, 13}};
        int maxTime = 50;
        int expected = 7;

        int actual = solution.maximalPathQuality(values, edges, maxTime);

        assertEquals(expected, actual);
    }
}
