package leetcode.dp.lc_0920_number_of_music_playlists.java;

// Problem: Number of Music Playlists
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/number-of-music-playlists/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #920 - Number of Music Playlists (Hard)
 *
 * Your music player contains n different songs. You want to listen to goal songs (not necessarily
 * different) during your trip. To avoid boredom, you will create a playlist so that:
 *
 * - Every song is played at least once.
 *
 * - A song can only be played again only if k other songs have been played.
 *
 * Given n, goal, and k, return the number of possible playlists that you can create. Since the answer can
 * be very large, return it modulo 10^9 + 7.
 *
 * Example 1:
 *
 * Input: n = 3, goal = 3, k = 1
 * Output: 6
 * Explanation: There are 6 possible playlists: [1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], and
 * [3, 2, 1].
 *
 * Example 2:
 *
 * Input: n = 2, goal = 3, k = 0
 * Output: 6
 * Explanation: There are 6 possible playlists: [1, 1, 2], [1, 2, 1], [2, 1, 1], [2, 2, 1], [2, 1, 2], and
 * [1, 2, 2].
 *
 * Example 3:
 *
 * Input: n = 2, goal = 3, k = 1
 * Output: 2
 * Explanation: There are 2 possible playlists: [1, 2, 1] and [2, 1, 2].
 *
 * Constraints:
 *
 * - 0 <= k < n <= goal <= 100
 */
public class Solution0920_NumberOfMusicPlaylists_Approach2 {
    private final int MOD = 1_000_000_007;
    private Long[][] dp;

    public int numMusicPlaylists(int n, int goal, int k) {
        dp = new Long[goal + 1][n + 1];
        for(Long[] row : dp) {
            Arrays.fill(row, -1L);
        }
        return (int) (numberOfPlaylists(goal, n, k, n));
    }

    private long numberOfPlaylists(int i, int j, int k, int n) {
        // Base cases
        if (i == 0 && j == 0) {
            return 1;
        }
        if (i == 0 || j == 0) {
            return 0;
        }
        if (dp[i][j] != -1) {
            return dp[i][j];
        }
        // DP transition: add a new song or replay an old one
        dp[i][j] = (numberOfPlaylists(i - 1, j - 1, k, n) * (n - j + 1)) % MOD;
        if (j > k) {
            dp[i][j] += (numberOfPlaylists(i - 1, j, k, n) * (j - k)) % MOD;
            dp[i][j] %= MOD;
        }
        return dp[i][j];
    }
}
