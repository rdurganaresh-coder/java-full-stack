package leetcode.graphs.lc_3123_find_edges_in_shortest_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3123_FindEdgesInShortestPaths_Approach3}.
 * Problem: Find Edges in Shortest Paths - https://leetcode.com/problems/find-edges-in-shortest-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3123_FindEdgesInShortestPaths_Approach3Test {

    private final Solution3123_FindEdgesInShortestPaths_Approach3 solution = new Solution3123_FindEdgesInShortestPaths_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[0,1,4],[0,2,1],[1,3,2],[1,4,3],[1,5,1],[2,3,1],[3,5,3],[4,5,2]]
        // Output: [true,true,true,false,true,true,true,false]
        int n = 6;
        int[][] edges = new int[][]{{0, 1, 4}, {0, 2, 1}, {1, 3, 2}, {1, 4, 3}, {1, 5, 1}, {2, 3, 1}, {3, 5, 3}, {4, 5, 2}};
        boolean[] expected = new boolean[]{true, true, true, false, true, true, true, false};

        boolean[] actual = solution.findAnswer(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, edges = [[2,0,1],[0,1,1],[0,3,4],[3,2,2]]
        // Output: [true,false,false,true]
        int n = 4;
        int[][] edges = new int[][]{{2, 0, 1}, {0, 1, 1}, {0, 3, 4}, {3, 2, 2}};
        boolean[] expected = new boolean[]{true, false, false, true};

        boolean[] actual = solution.findAnswer(n, edges);

        assertArrayEquals(expected, actual);
    }
}
