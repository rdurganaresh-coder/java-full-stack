package leetcode.dp.lc_1595_minimum_cost_to_connect_two_groups_of_points.java;

// Problem: Minimum Cost to Connect Two Groups of Points
// Approach 1/1: 1595. Minimum Cost to Connect Two Groups of Points solution, beats 98%
// Source: https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1595 - Minimum Cost to Connect Two Groups of Points (Hard)
 *
 * You are given two groups of points where the first group has size_1 points, the second group has size_2
 * points, and size_1 >= size_2.
 *
 * The cost of the connection between any two points are given in an size_1 x size_2 matrix where cost[i][j]
 * is the cost of connecting point i of the first group and point j of the second group. The groups are
 * connected if each point in both groups is connected to one or more points in the opposite group. In other
 * words, each point in the first group must be connected to at least one point in the second group, and
 * each point in the second group must be connected to at least one point in the first group.
 *
 * Return the minimum cost it takes to connect the two groups.
 *
 * Example 1:
 *
 * Input: cost = [[15, 96], [36, 2]]
 * Output: 17
 * Explanation: The optimal way of connecting the groups is:
 * 1--A
 * 2--B
 * This results in a total cost of 17.
 *
 * Example 2:
 *
 * Input: cost = [[1, 3, 5], [4, 1, 1], [1, 5, 3]]
 * Output: 4
 * Explanation: The optimal way of connecting the groups is:
 * 1--A
 * 2--B
 * 2--C
 * 3--A
 * This results in a total cost of 4.
 * Note that there are multiple points connected to point 2 in the first group and point A in the second
 * group. This does not matter as there is no limit to the number of points that can be connected. We only
 * care about the minimum total cost.
 *
 * Example 3:
 *
 * Input: cost = [[2, 5, 1], [3, 4, 7], [8, 1, 2], [6, 2, 4], [3, 8, 8]]
 * Output: 10
 *
 * Constraints:
 *
 * - size_1 == cost.length
 *
 * - size_2 == cost[i].length
 *
 * - 1 <= size_1, size_2 <= 12
 *
 * - size_1 >= size_2
 *
 * - 0 <= cost[i][j] <= 100
 */
public class Solution1595_MinimumCostToConnectTwoGroupsOfPoints {
    int[][] dp;
    int[] minCost;
    int[][] c;
    int m, n;
    public int connectTwoGroups(List<List<Integer>> cost) {
        m = cost.size();
        n = cost.get(0).size();
        c = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) 
                c[i][j] = cost.get(i).get(j);
        }
        minCost = new int[n];
        Arrays.fill(minCost, Integer.MAX_VALUE);
        for (int j = 0; j < n; j++) {
            for (int i = 0; i < m; i++) 
                minCost[j] = Math.min(minCost[j], c[i][j]);
        }
        dp = new int[m + 1][1 << n];
        for (int[] row : dp)
            Arrays.fill(row, -1);
        return solve(0, 0);
    }

    int solve(int i, int mask) {
        if (dp[i][mask] != -1)
            return dp[i][mask];
        if (i == m) {
            int ans = 0;
            for (int j = 0; j < n; j++) {
                if ((mask & (1 << j)) == 0)
                    ans += minCost[j];
            }
            return dp[i][mask] = ans;
        }
        int ans = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            ans = Math.min(ans,
                    c[i][j] + solve(i + 1, mask | (1 << j)));
        }
        return dp[i][mask] = ans;
    }
}
