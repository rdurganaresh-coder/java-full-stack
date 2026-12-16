package leetcode.trees.lc_3585_find_weighted_median_node_in_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3585_FindWeightedMedianNodeInTree_Approach2}.
 * Problem: Find Weighted Median Node in Tree - https://leetcode.com/problems/find-weighted-median-node-in-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3585_FindWeightedMedianNodeInTree_Approach2Test {

    private final Solution3585_FindWeightedMedianNodeInTree_Approach2 solution = new Solution3585_FindWeightedMedianNodeInTree_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, edges = [[0,1,7]], queries = [[1,0],[0,1]]
        // Output: [0,1]
        int n = 2;
        int[][] edges = new int[][]{{0, 1, 7}};
        int[][] queries = new int[][]{{1, 0}, {0, 1}};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.findMedian(n, edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1,2],[2,0,4]], queries = [[0,1],[2,0],[1,2]]
        // Output: [1,0,2]
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 2}, {2, 0, 4}};
        int[][] queries = new int[][]{{0, 1}, {2, 0}, {1, 2}};
        int[] expected = new int[]{1, 0, 2};

        int[] actual = solution.findMedian(n, edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, edges = [[0,1,2],[0,2,5],[1,3,1],[2,4,3]], queries = [[3,4],[1,2]]
        // Output: [2,2]
        int n = 5;
        int[][] edges = new int[][]{{0, 1, 2}, {0, 2, 5}, {1, 3, 1}, {2, 4, 3}};
        int[][] queries = new int[][]{{3, 4}, {1, 2}};
        int[] expected = new int[]{2, 2};

        int[] actual = solution.findMedian(n, edges, queries);

        assertArrayEquals(expected, actual);
    }
}
