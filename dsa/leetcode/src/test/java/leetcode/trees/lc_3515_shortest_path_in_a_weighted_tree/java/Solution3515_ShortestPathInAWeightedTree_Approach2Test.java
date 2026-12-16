package leetcode.trees.lc_3515_shortest_path_in_a_weighted_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3515_ShortestPathInAWeightedTree_Approach2}.
 * Problem: Shortest Path in a Weighted Tree - https://leetcode.com/problems/shortest-path-in-a-weighted-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3515_ShortestPathInAWeightedTree_Approach2Test {

    private final Solution3515_ShortestPathInAWeightedTree_Approach2 solution = new Solution3515_ShortestPathInAWeightedTree_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, edges = [[1,2,7]], queries = [[2,2],[1,1,2,4],[2,2]]
        // Output: [7,4]
        int n = 2;
        int[][] edges = new int[][]{{1, 2, 7}};
        int[][] queries = new int[][]{{2, 2}, {1, 1, 2, 4}, {2, 2}};
        long[] expected = new long[]{7L, 4L};

        long[] actual = solution.treeQueries(n, edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[1,2,2],[1,3,4]], queries = [[2,1],[2,3],[1,1,3,7],[2,2],[2,3]]
        // Output: [0,4,2,7]
        int n = 3;
        int[][] edges = new int[][]{{1, 2, 2}, {1, 3, 4}};
        int[][] queries = new int[][]{{2, 1}, {2, 3}, {1, 1, 3, 7}, {2, 2}, {2, 3}};
        long[] expected = new long[]{0L, 4L, 2L, 7L};

        long[] actual = solution.treeQueries(n, edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, edges = [[1,2,2],[2,3,1],[3,4,5]], queries = [[2,4],[2,3],[1,2,3,3],[2,2],[2,3]]
        // Output: [8,3,2,5]
        int n = 4;
        int[][] edges = new int[][]{{1, 2, 2}, {2, 3, 1}, {3, 4, 5}};
        int[][] queries = new int[][]{{2, 4}, {2, 3}, {1, 2, 3, 3}, {2, 2}, {2, 3}};
        long[] expected = new long[]{8L, 3L, 2L, 5L};

        long[] actual = solution.treeQueries(n, edges, queries);

        assertArrayEquals(expected, actual);
    }
}
