package leetcode.heaps.lc_2497_maximum_star_sum_of_a_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2497_MaximumStarSumOfAGraph_Approach2}.
 * Problem: Maximum Star Sum of a Graph - https://leetcode.com/problems/maximum-star-sum-of-a-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2497_MaximumStarSumOfAGraph_Approach2Test {

    private final Solution2497_MaximumStarSumOfAGraph_Approach2 solution = new Solution2497_MaximumStarSumOfAGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  vals = [1,2,3,4,10,-10,-20], edges = [[0,1],[1,2],[1,3],[3,4],[3,5],[3,6]], k = 2
        // Output: 16
        int[] vals = new int[]{1, 2, 3, 4, 10, -10, -20};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}, {3, 4}, {3, 5}, {3, 6}};
        int k = 2;
        int expected = 16;

        int actual = solution.maxStarSum(vals, edges, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  vals = [-5], edges = [], k = 0
        // Output: -5
        int[] vals = new int[]{-5};
        int[][] edges = new int[][]{};
        int k = 0;
        int expected = -5;

        int actual = solution.maxStarSum(vals, edges, k);

        assertEquals(expected, actual);
    }
}
