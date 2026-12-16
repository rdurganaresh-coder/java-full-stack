package leetcode.trees.lc_2603_collect_coins_in_a_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2603_CollectCoinsInATree}.
 * Problem: Collect Coins in a Tree - https://leetcode.com/problems/collect-coins-in-a-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2603_CollectCoinsInATreeTest {

    private final Solution2603_CollectCoinsInATree solution = new Solution2603_CollectCoinsInATree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coins = [1,0,0,0,0,1], edges = [[0,1],[1,2],[2,3],[3,4],[4,5]]
        // Output: 2
        int[] coins = new int[]{1, 0, 0, 0, 0, 1};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5}};
        int expected = 2;

        int actual = solution.collectTheCoins(coins, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coins = [0,0,0,1,1,0,0,1], edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[5,6],[5,7]]
        // Output: 2
        int[] coins = new int[]{0, 0, 0, 1, 1, 0, 0, 1};
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {5, 6}, {5, 7}};
        int expected = 2;

        int actual = solution.collectTheCoins(coins, edges);

        assertEquals(expected, actual);
    }
}
