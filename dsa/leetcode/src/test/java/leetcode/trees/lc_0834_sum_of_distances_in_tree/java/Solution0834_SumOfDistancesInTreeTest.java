package leetcode.trees.lc_0834_sum_of_distances_in_tree.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0834_SumOfDistancesInTree}.
 * Problem: Sum of Distances in Tree - https://leetcode.com/problems/sum-of-distances-in-tree/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0834_SumOfDistancesInTreeTest {

    private final Solution0834_SumOfDistancesInTree solution = new Solution0834_SumOfDistancesInTree();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 6, edges = [[0,1],[0,2],[2,3],[2,4],[2,5]]
        // Output: [8,12,6,10,10,10]
        int n = 6;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {2, 3}, {2, 4}, {2, 5}};
        int[] expected = new int[]{8, 12, 6, 10, 10, 10};

        int[] actual = solution.sumOfDistancesInTree(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, edges = []
        // Output: [0]
        int n = 1;
        int[][] edges = new int[][]{};
        int[] expected = new int[]{0};

        int[] actual = solution.sumOfDistancesInTree(n, edges);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, edges = [[1,0]]
        // Output: [1,1]
        int n = 2;
        int[][] edges = new int[][]{{1, 0}};
        int[] expected = new int[]{1, 1};

        int[] actual = solution.sumOfDistancesInTree(n, edges);

        assertArrayEquals(expected, actual);
    }
}
