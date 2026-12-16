package leetcode.arrays.lc_1466_reorder_routes_to_make_all_paths_lead_to_the_city_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1}.
 * Problem: Reorder Routes to Make All Paths Lead to the City Zero - https://leetcode.com/problems/reorder-routes-to-make-all-paths-lead-to-the-city-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1Test {

    private final Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1 solution = new Solution1466_ReorderRoutesToMakeAllPathsLeadToTheCityZero_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, connections = [[0,1],[1,3],[2,3],[4,0],[4,5]]
        // Output: 3
        int n = 6;
        int[][] connections = new int[][]{{0, 1}, {1, 3}, {2, 3}, {4, 0}, {4, 5}};
        int expected = 3;

        int actual = solution.minReorder(n, connections);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, connections = [[1,0],[1,2],[3,2],[3,4]]
        // Output: 2
        int n = 5;
        int[][] connections = new int[][]{{1, 0}, {1, 2}, {3, 2}, {3, 4}};
        int expected = 2;

        int actual = solution.minReorder(n, connections);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3, connections = [[1,0],[2,0]]
        // Output: 0
        int n = 3;
        int[][] connections = new int[][]{{1, 0}, {2, 0}};
        int expected = 0;

        int actual = solution.minReorder(n, connections);

        assertEquals(expected, actual);
    }
}
