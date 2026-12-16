package leetcode.arrays.lc_1615_maximal_network_rank.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1615_MaximalNetworkRank}.
 * Problem: Maximal Network Rank - https://leetcode.com/problems/maximal-network-rank/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1615_MaximalNetworkRankTest {

    private final Solution1615_MaximalNetworkRank solution = new Solution1615_MaximalNetworkRank();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, roads = [[0,1],[0,3],[1,2],[1,3]]
        // Output: 4
        int n = 4;
        int[][] roads = new int[][]{{0, 1}, {0, 3}, {1, 2}, {1, 3}};
        int expected = 4;

        int actual = solution.maximalNetworkRank(n, roads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, roads = [[0,1],[0,3],[1,2],[1,3],[2,3],[2,4]]
        // Output: 5
        int n = 5;
        int[][] roads = new int[][]{{0, 1}, {0, 3}, {1, 2}, {1, 3}, {2, 3}, {2, 4}};
        int expected = 5;

        int actual = solution.maximalNetworkRank(n, roads);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 8, roads = [[0,1],[1,2],[2,3],[2,4],[5,6],[5,7]]
        // Output: 5
        int n = 8;
        int[][] roads = new int[][]{{0, 1}, {1, 2}, {2, 3}, {2, 4}, {5, 6}, {5, 7}};
        int expected = 5;

        int actual = solution.maximalNetworkRank(n, roads);

        assertEquals(expected, actual);
    }
}
