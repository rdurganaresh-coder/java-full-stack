package leetcode.trees.lc_2872_maximum_number_of_k_divisible_components.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2872_MaximumNumberOfKDivisibleComponents_Approach1}.
 * Problem: Maximum Number of K-Divisible Components - https://leetcode.com/problems/maximum-number-of-k-divisible-components/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2872_MaximumNumberOfKDivisibleComponents_Approach1Test {

    private final Solution2872_MaximumNumberOfKDivisibleComponents_Approach1 solution = new Solution2872_MaximumNumberOfKDivisibleComponents_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, edges = [[0,2],[1,2],[1,3],[2,4]], values = [1,8,1,4,4], k = 6
        // Output: 2
        int n = 5;
        int[][] edges = new int[][]{{0, 2}, {1, 2}, {1, 3}, {2, 4}};
        int[] values = new int[]{1, 8, 1, 4, 4};
        int k = 6;
        int expected = 2;

        int actual = solution.maxKDivisibleComponents(n, edges, values, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7, edges = [[0,1],[0,2],[1,3],[1,4],[2,5],[2,6]], values = [3,0,6,1,5,2,1], k = 3
        // Output: 3
        int n = 7;
        int[][] edges = new int[][]{{0, 1}, {0, 2}, {1, 3}, {1, 4}, {2, 5}, {2, 6}};
        int[] values = new int[]{3, 0, 6, 1, 5, 2, 1};
        int k = 3;
        int expected = 3;

        int actual = solution.maxKDivisibleComponents(n, edges, values, k);

        assertEquals(expected, actual);
    }
}
