package leetcode.graphs.lc_3530_maximum_profit_from_valid_topological_order_in_dag.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1}.
 * Problem: Maximum Profit from Valid Topological Order in DAG - https://leetcode.com/problems/maximum-profit-from-valid-topological-order-in-dag/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1Test {

    private final Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1 solution = new Solution3530_MaximumProfitFromValidTopologicalOrderInDag_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2, edges = [[0,1]], score = [2,3]
        // Output: 8
        int n = 2;
        int[][] edges = new int[][]{{0, 1}};
        int[] score = new int[]{2, 3};
        int expected = 8;

        int actual = solution.maxProfit(n, edges, score);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, edges = [[0,1],[0,2]], score = [1,6,3]
        // Output: 25
        int n = 3;
        int[][] edges = new int[][]{{0, 1}, {0, 2}};
        int[] score = new int[]{1, 6, 3};
        int expected = 25;

        int actual = solution.maxProfit(n, edges, score);

        assertEquals(expected, actual);
    }
}
