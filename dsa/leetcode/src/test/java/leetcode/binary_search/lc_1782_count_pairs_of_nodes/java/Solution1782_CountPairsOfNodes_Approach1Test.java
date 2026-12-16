package leetcode.binary_search.lc_1782_count_pairs_of_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1782_CountPairsOfNodes_Approach1}.
 * Problem: Count Pairs Of Nodes - https://leetcode.com/problems/count-pairs-of-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1782_CountPairsOfNodes_Approach1Test {

    private final Solution1782_CountPairsOfNodes_Approach1 solution = new Solution1782_CountPairsOfNodes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[1,2],[2,4],[1,3],[2,3],[2,1]], queries = [2,3]
        // Output: [6,5]
        int n = 4;
        int[][] edges = new int[][]{{1, 2}, {2, 4}, {1, 3}, {2, 3}, {2, 1}};
        int[] queries = new int[]{2, 3};
        int[] expected = new int[]{6, 5};

        int[] actual = solution.countPairs(n, edges, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, edges = [[1,5],[1,5],[3,4],[2,5],[1,3],[5,1],[2,3],[2,5]], queries = [1,2,3,4,5]
        // Output: [10,10,9,8,6]
        int n = 5;
        int[][] edges = new int[][]{{1, 5}, {1, 5}, {3, 4}, {2, 5}, {1, 3}, {5, 1}, {2, 3}, {2, 5}};
        int[] queries = new int[]{1, 2, 3, 4, 5};
        int[] expected = new int[]{10, 10, 9, 8, 6};

        int[] actual = solution.countPairs(n, edges, queries);

        assertArrayEquals(expected, actual);
    }
}
