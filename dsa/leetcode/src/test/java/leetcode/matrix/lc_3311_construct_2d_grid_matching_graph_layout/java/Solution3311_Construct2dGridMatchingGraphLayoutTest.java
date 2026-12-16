package leetcode.matrix.lc_3311_construct_2d_grid_matching_graph_layout.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3311_Construct2dGridMatchingGraphLayout}.
 * Problem: Construct 2D Grid Matching Graph Layout - https://leetcode.com/problems/construct-2d-grid-matching-graph-layout/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution3311_Construct2dGridMatchingGraphLayoutTest {

    private final Solution3311_Construct2dGridMatchingGraphLayout solution = new Solution3311_Construct2dGridMatchingGraphLayout();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, edges = [[0,1],[0,2],[1,3],[2,3]]
        // Output: [[3,1],[2,0]]
        int n = 4;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}};
        int[][] expected = new int[][]{{3, 1}, {2, 0}};

        int[][] actual = solution.constructGridLayout(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, edges = [[0,1],[1,3],[2,3],[2,4]]
        // Output: [[4,2,3,1,0]]
        int n = 5;
        int[][] edges = new int[][]{{0, 1}, {1, 3}, {2, 3}, {2, 4}};
        int[][] expected = new int[][]{{4, 2, 3, 1, 0}};

        int[][] actual = solution.constructGridLayout(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 9, edges = [[0,1],[0,4],[0,5],[1,7],[2,3],[2,4],[2,5],[3,6],[4,6],[4,7],[6,8],[7,8]]
        // Output: [[8,6,3],[7,4,2],[1,0,5]]
        int n = 9;
        int[][] edges = new int[][]{{0, 1}, {0, 4}, {0, 5}, {1, 7}, {2, 3}, {2, 4}, {2, 5}, {3, 6}, {4, 6}, {4, 7}, {6, 8}, {7, 8}};
        int[][] expected = new int[][]{{8, 6, 3}, {7, 4, 2}, {1, 0, 5}};

        int[][] actual = solution.constructGridLayout(n, edges);

        assertArrayEquals(expected, actual);
    }
}
