package leetcode.dp.lc_3418_maximum_amount_of_money_robot_can_earn.java;

// Problem: Maximum Amount of Money Robot Can Earn
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/maximum-amount-of-money-robot-can-earn/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3418 - Maximum Amount of Money Robot Can Earn (Medium)
 *
 * You are given an m x n grid. A robot starts at the top-left corner of the grid (0, 0) and wants to reach
 * the bottom-right corner (m - 1, n - 1). The robot can move either right or down at any point in time.
 *
 * The grid contains a value coins[i][j] in each cell:
 *
 * - If coins[i][j] >= 0, the robot gains that many coins.
 *
 * - If coins[i][j] < 0, the robot encounters a robber, and the robber steals the absolute value of
 * coins[i][j] coins.
 *
 * The robot has a special ability to neutralize robbers in at most 2 cells on its path, preventing them
 * from stealing coins in those cells.
 *
 * Note: The robot's total coins can be negative.
 *
 * Return the maximum profit the robot can gain on the route.
 *
 * Example 1:
 *
 * Input: coins = [[0,1,-1],[1,-2,3],[2,-3,4]]
 *
 * Output: 8
 *
 * Explanation:
 *
 * An optimal path for maximum coins is:
 *
 * - Start at (0, 0) with 0 coins (total coins = 0).
 *
 * - Move to (0, 1), gaining 1 coin (total coins = 0 + 1 = 1).
 *
 * - Move to (1, 1), where there's a robber stealing 2 coins. The robot uses one neutralization here,
 * avoiding the robbery (total coins = 1).
 *
 * - Move to (1, 2), gaining 3 coins (total coins = 1 + 3 = 4).
 *
 * - Move to (2, 2), gaining 4 coins (total coins = 4 + 4 = 8).
 *
 * Example 2:
 *
 * Input: coins = [[10,10,10],[10,10,10]]
 *
 * Output: 40
 *
 * Explanation:
 *
 * An optimal path for maximum coins is:
 *
 * - Start at (0, 0) with 10 coins (total coins = 10).
 *
 * - Move to (0, 1), gaining 10 coins (total coins = 10 + 10 = 20).
 *
 * - Move to (0, 2), gaining another 10 coins (total coins = 20 + 10 = 30).
 *
 * - Move to (1, 2), gaining the final 10 coins (total coins = 30 + 10 = 40).
 *
 * Constraints:
 *
 * - m == coins.length
 *
 * - n == coins[i].length
 *
 * - 1 <= m, n <= 500
 *
 * - -1000 <= coins[i][j] <= 1000
 */
public class Solution3418_MaximumAmountOfMoneyRobotCanEarn_Approach3 {

    public int maximumAmount(int[][] coins) {
        int n = coins[0].length;
        int[][] dp = new int[n + 1][3];
        for (int i = 0; i <= n; i++) {
            Arrays.fill(dp[i], Integer.MIN_VALUE / 2);
        }

        for (int i = 0; i < 3; i++) {
            dp[1][i] = 0;
        }
        for (int[] row : coins) {
            for (int j = 1; j <= n; j++) {
                int x = row[j - 1];
                dp[j][2] = Math.max(
                    Math.max(dp[j - 1][2] + x, dp[j][2] + x),
                    Math.max(dp[j - 1][1], dp[j][1])
                );
                dp[j][1] = Math.max(
                    Math.max(dp[j - 1][1] + x, dp[j][1] + x),
                    Math.max(dp[j - 1][0], dp[j][0])
                );
                dp[j][0] = Math.max(dp[j - 1][0], dp[j][0]) + x;
            }
        }

        return dp[n][2];
    }
}
