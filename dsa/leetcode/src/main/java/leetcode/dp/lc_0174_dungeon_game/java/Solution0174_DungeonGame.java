package leetcode.dp.lc_0174_dungeon_game.java;

// Problem: Dungeon Game
// Approach 1/1: ✅🔥Detailed Dry Run with Diagram ||✅Beginner-Friendly 🔥|| Memoization ||Step-by-Step Solution ✅ ||
// Source: https://leetcode.com/problems/dungeon-game/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #174 - Dungeon Game (Hard)
 *
 * The demons had captured the princess and imprisoned her in the bottom-right corner of a dungeon. The
 * dungeon consists of m x n rooms laid out in a 2D grid. Our valiant knight was initially positioned in the
 * top-left room and must fight his way through dungeon to rescue the princess.
 *
 * The knight has an initial health point represented by a positive integer. If at any point his health
 * point drops to 0 or below, he dies immediately.
 *
 * Some of the rooms are guarded by demons (represented by negative integers), so the knight loses health
 * upon entering these rooms; other rooms are either empty (represented as 0) or contain magic orbs that
 * increase the knight's health (represented by positive integers).
 *
 * To reach the princess as quickly as possible, the knight decides to move only rightward or downward in
 * each step.
 *
 * Return the knight's minimum initial health so that he can rescue the princess.
 *
 * Note that any room can contain threats or power-ups, even the first room the knight enters and the
 * bottom-right room where the princess is imprisoned.
 *
 * Example 1:
 *
 * Input: dungeon = [[-2,-3,3],[-5,-10,1],[10,30,-5]]
 * Output: 7
 * Explanation: The initial health of the knight must be at least 7 if he follows the optimal path: RIGHT->
 * RIGHT -> DOWN -> DOWN.
 *
 * Example 2:
 *
 * Input: dungeon = [[0]]
 * Output: 1
 *
 * Constraints:
 *
 * - m == dungeon.length
 *
 * - n == dungeon[i].length
 *
 * - 1 <= m, n <= 200
 *
 * - -1000 <= dungeon[i][j] <= 1000
 */
public class Solution0174_DungeonGame {
    public int solve(int i, int j, int[][] dungeon, int[][] dp) {
        int m = dungeon.length;
        int n = dungeon[0].length;

        // Base case: Bottom-right cell (princess's room)
        if (i == m - 1 && j == n - 1) {
            return Math.max(1, 1 - dungeon[i][j]);
        }

        // If out of bounds
        if (i >= m || j >= n) {
            return Integer.MAX_VALUE;
        }

        // If the value is already calculated
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Recursive calculation for the minimum health needed
        int right = solve(i, j + 1, dungeon, dp);
        int down = solve(i + 1, j, dungeon, dp);

        // The knight needs at least 1 health point to survive
        int min_health = Math.min(right, down) - dungeon[i][j];
        dp[i][j] = Math.max(1, min_health);

        return dp[i][j];
    }

    public int calculateMinimumHP(int[][] dungeon) {
        int m = dungeon.length;
        int n = dungeon[0].length;

        // Create a memoization table initialized with -1
        int[][] dp = new int[m][n];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }

        // Start from the top-left cell
        return solve(0, 0, dungeon, dp);
    }
}
