package leetcode.arrays.lc_0685_redundant_connection_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0685_RedundantConnectionIi_Approach2}.
 * Problem: Redundant Connection II - https://leetcode.com/problems/redundant-connection-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0685_RedundantConnectionIi_Approach2Test {

    private final Solution0685_RedundantConnectionIi_Approach2 solution = new Solution0685_RedundantConnectionIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[1,2],[1,3],[2,3]]
        // Output: [2,3]
        int[][] edges = new int[][]{{1, 2}, {1, 3}, {2, 3}};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.findRedundantDirectedConnection(edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,2],[2,3],[3,4],[4,1],[1,5]]
        // Output: [4,1]
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 1}, {1, 5}};
        int[] expected = new int[]{4, 1};

        int[] actual = solution.findRedundantDirectedConnection(edges);

        assertArrayEquals(expected, actual);
    }
}
