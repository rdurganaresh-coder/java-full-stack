package leetcode.arrays.lc_1791_find_center_of_star_graph.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1791_FindCenterOfStarGraph_Approach2}.
 * Problem: Find Center of Star Graph - https://leetcode.com/problems/find-center-of-star-graph/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1791_FindCenterOfStarGraph_Approach2Test {

    private final Solution1791_FindCenterOfStarGraph_Approach2 solution = new Solution1791_FindCenterOfStarGraph_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[1,2],[2,3],[4,2]]
        // Output: 2
        int[][] edges = new int[][]{{1, 2}, {2, 3}, {4, 2}};
        int expected = 2;

        int actual = solution.findCenter(edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[1,2],[5,1],[1,3],[1,4]]
        // Output: 1
        int[][] edges = new int[][]{{1, 2}, {5, 1}, {1, 3}, {1, 4}};
        int expected = 1;

        int actual = solution.findCenter(edges);

        assertEquals(expected, actual);
    }
}
