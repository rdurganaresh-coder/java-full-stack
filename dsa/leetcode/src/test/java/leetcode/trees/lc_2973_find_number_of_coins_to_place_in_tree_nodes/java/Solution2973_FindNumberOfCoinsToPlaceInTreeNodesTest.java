package leetcode.trees.lc_2973_find_number_of_coins_to_place_in_tree_nodes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2973_FindNumberOfCoinsToPlaceInTreeNodes}.
 * Problem: Find Number of Coins to Place in Tree Nodes - https://leetcode.com/problems/find-number-of-coins-to-place-in-tree-nodes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2973_FindNumberOfCoinsToPlaceInTreeNodesTest {

    private final Solution2973_FindNumberOfCoinsToPlaceInTreeNodes solution = new Solution2973_FindNumberOfCoinsToPlaceInTreeNodes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  edges = [[0,1],[0,2],[0,3],[0,4],[0,5]], cost = [1,2,3,4,5,6]
        // Output: [120,1,1,1,1,1]
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {0, 3}, {0, 4}, {0, 5}};
        int[] cost = new int[]{1, 2, 3, 4, 5, 6};
        long[] expected = new long[]{120L, 1L, 1L, 1L, 1L, 1L};

        long[] actual = solution.placedCoins(edges, cost);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  edges = [[0,1],[0,2],[1,3],[1,4],[1,5],[2,6],[2,7],[2,8]], cost = [1,4,2,3,5,7,8,-4,2]
        // Output: [280,140,32,1,1,1,1,1,1]
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {1, 5}, {2, 6}, {2, 7}, {2, 8}};
        int[] cost = new int[]{1, 4, 2, 3, 5, 7, 8, -4, 2};
        long[] expected = new long[]{280L, 140L, 32L, 1L, 1L, 1L, 1L, 1L, 1L};

        long[] actual = solution.placedCoins(edges, cost);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  edges = [[0,1],[0,2]], cost = [1,2,-2]
        // Output: [0,1,1]
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int[] cost = new int[]{1, 2, -2};
        long[] expected = new long[]{0L, 1L, 1L};

        long[] actual = solution.placedCoins(edges, cost);

        assertArrayEquals(expected, actual);
    }
}
