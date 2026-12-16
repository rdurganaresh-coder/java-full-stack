package leetcode.dp.lc_1301_number_of_paths_with_max_score.java;

// Problem: Number of Paths with Max Score
// Approach 3/3: Using Dynamic Programming
// Source: https://leetcode.com/problems/number-of-paths-with-max-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1301 - Number of Paths with Max Score (Hard)
 *
 * You are given a square board of characters. You can move on the board starting at the bottom right square
 * marked with the character 'S'.
 *
 * You need to reach the top left square marked with the character 'E'. The rest of the squares are labeled
 * either with a numeric character 1, 2, ..., 9 or with an obstacle 'X'. In one move you can go up, left or
 * up-left (diagonally) only if there is no obstacle there.
 *
 * Return a list of two integers: the first integer is the maximum sum of numeric characters you can
 * collect, and the second is the number of such paths that you can take to get that maximum sum, taken
 * modulo 10^9 + 7.
 *
 * In case there is no path, return [0, 0].
 *
 * Example 1:
 *
 * Input: board = ["E23","2X2","12S"]
 * Output: [7,1]
 *
 * Example 2:
 *
 * Input: board = ["E12","1X1","21S"]
 * Output: [4,2]
 *
 * Example 3:
 *
 * Input: board = ["E11","XXX","11S"]
 * Output: [0,0]
 *
 * Constraints:
 *
 * - 2 <= board.length == board[i].length <= 100
 */
public class Solution1301_NumberOfPathsWithMaxScore_Approach3 {
    public int[] pathsWithMaxScore(List<String> board) {
        int MOD = 1_000_000_007;
        int n = board.size();

        int[][] dp = new int[n][n];
        int[][] ways = new int[n][n];

        for (int[] row : dp) Arrays.fill(row, -1);

        dp[n - 1][n - 1] = 0;
        ways[n - 1][n - 1] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                char c = board.get(i).charAt(j);

                if (c == 'X' || (i == n - 1 && j == n - 1))
                    continue;

                int best = -1;
                long cnt = 0;

                int[][] dir = {{1,0},{0,1},{1,1}};

                for (int[] d : dir) {
                    int x = i + d[0], y = j + d[1];

                    if (x >= n || y >= n || dp[x][y] == -1)
                        continue;

                    if (dp[x][y] > best) {
                        best = dp[x][y];
                        cnt = ways[x][y];
                    } else if (dp[x][y] == best) {
                        cnt = (cnt + ways[x][y]) % MOD;
                    }
                }

                if (best == -1) continue;

                int val = Character.isDigit(c) ? c - '0' : 0;

                dp[i][j] = best + val;
                ways[i][j] = (int)(cnt % MOD);
            }
        }

        if (dp[0][0] == -1) return new int[]{0,0};
        return new int[]{dp[0][0], ways[0][0]};
    }
}
