package leetcode.trees.lc_2920_maximum_points_after_collecting_coins_from_all_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1}.
 * Problem: Maximum Points After Collecting Coins From All Nodes - https://leetcode.com/problems/maximum-points-after-collecting-coins-from-all-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1Test {

    private final Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1 solution = new Solution2920_MaximumPointsAfterCollectingCoinsFromAllNodes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[1,2],[2,3]], coins = [10,10,3,3], k = 5
        // Output: 11
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}};
        int[] coins = new int[]{10, 10, 3, 3};
        int k = 5;
        int expected = 11;

        int actual = solution.maximumPoints(edges, coins, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1],[0,2]], coins = [8,4,4], k = 0
        // Output: 16
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int[] coins = new int[]{8, 4, 4};
        int k = 0;
        int expected = 16;

        int actual = solution.maximumPoints(edges, coins, k);

        assertEquals(expected, actual);
    }
}
