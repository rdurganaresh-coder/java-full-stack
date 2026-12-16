package leetcode.arrays.lc_1129_shortest_path_with_alternating_colors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1129_ShortestPathWithAlternatingColors}.
 * Problem: Shortest Path with Alternating Colors - https://leetcode.com/problems/shortest-path-with-alternating-colors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1129_ShortestPathWithAlternatingColorsTest {

    private final Solution1129_ShortestPathWithAlternatingColors solution = new Solution1129_ShortestPathWithAlternatingColors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, redEdges = [[0,1],[1,2]], blueEdges = []
        // Output: [0,1,-1]
        int n = 3;
        int[][] redEdges = new int[][]{{0, 1}, {1, 2}};
        int[][] blueEdges = new int[][]{};
        int[] expected = new int[]{0, 1, -1};

        int[] actual = solution.shortestAlternatingPaths(n, redEdges, blueEdges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, redEdges = [[0,1]], blueEdges = [[2,1]]
        // Output: [0,1,-1]
        int n = 3;
        int[][] redEdges = new int[][]{{0, 1}};
        int[][] blueEdges = new int[][]{{2, 1}};
        int[] expected = new int[]{0, 1, -1};

        int[] actual = solution.shortestAlternatingPaths(n, redEdges, blueEdges);

        assertArrayEquals(expected, actual);
    }
}
