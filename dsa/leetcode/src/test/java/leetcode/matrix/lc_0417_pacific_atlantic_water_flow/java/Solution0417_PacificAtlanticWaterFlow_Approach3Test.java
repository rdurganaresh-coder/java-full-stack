package leetcode.matrix.lc_0417_pacific_atlantic_water_flow.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0417_PacificAtlanticWaterFlow_Approach3}.
 * Problem: Pacific Atlantic Water Flow - https://leetcode.com/problems/pacific-atlantic-water-flow/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0417_PacificAtlanticWaterFlow_Approach3Test {

    private final Solution0417_PacificAtlanticWaterFlow_Approach3 solution = new Solution0417_PacificAtlanticWaterFlow_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [[1,2,2,3,5],[3,2,3,4,4],[2,4,5,3,1],[6,7,1,4,5],[5,1,1,2,4]]
        // Output: [[0,4],[1,3],[1,4],[2,2],[3,0],[3,1],[4,0]]
        int[][] heights = new int[][]{{1, 2, 2, 3, 5}, {3, 2, 3, 4, 4}, {2, 4, 5, 3, 1}, {6, 7, 1, 4, 5}, {5, 1, 1, 2, 4}};
        List<List<Integer>> expected = List.of(List.of(0, 4), List.of(1, 3), List.of(1, 4), List.of(2, 2), List.of(3, 0), List.of(3, 1), List.of(4, 0));

        List<List<Integer>> actual = solution.pacificAtlantic(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [[1]]
        // Output: [[0,0]]
        int[][] heights = new int[][]{{1}};
        List<List<Integer>> expected = List.of(List.of(0, 0));

        List<List<Integer>> actual = solution.pacificAtlantic(heights);

        assertEquals(expected, actual);
    }
}
