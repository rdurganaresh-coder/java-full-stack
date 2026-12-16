package leetcode.graphs.lc_3341_find_minimum_time_to_reach_last_room_i.java;

// Problem: Find Minimum Time to Reach Last Room I
// Approach 3/3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART 
// Source: https://leetcode.com/problems/find-minimum-time-to-reach-last-room-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3341 - Find Minimum Time to Reach Last Room I (Medium)
 *
 * There is a dungeon with n x m rooms arranged as a grid.
 *
 * You are given a 2D array moveTime of size n x m, where moveTime[i][j] represents the minimum time in
 * seconds after which the room opens and can be moved to. You start from the room (0, 0) at time t = 0 and
 * can move to an adjacent room. Moving between adjacent rooms takes exactly one second.
 *
 * Return the minimum time to reach the room (n - 1, m - 1).
 *
 * Two rooms are adjacent if they share a common wall, either horizontally or vertically.
 *
 * Example 1:
 *
 * Input: moveTime = [[0,4],[4,4]]
 *
 * Output: 6
 *
 * Explanation:
 *
 * The minimum time required is 6 seconds.
 *
 * - At time t == 4, move from room (0, 0) to room (1, 0) in one second.
 *
 * - At time t == 5, move from room (1, 0) to room (1, 1) in one second.
 *
 * Example 2:
 *
 * Input: moveTime = [[0,0,0],[0,0,0]]
 *
 * Output: 3
 *
 * Explanation:
 *
 * The minimum time required is 3 seconds.
 *
 * - At time t == 0, move from room (0, 0) to room (1, 0) in one second.
 *
 * - At time t == 1, move from room (1, 0) to room (1, 1) in one second.
 *
 * - At time t == 2, move from room (1, 1) to room (1, 2) in one second.
 *
 * Example 3:
 *
 * Input: moveTime = [[0,1],[1,2]]
 *
 * Output: 3
 *
 * Constraints:
 *
 * - 2 <= n == moveTime.length <= 50
 *
 * - 2 <= m == moveTime[i].length <= 50
 *
 * - 0 <= moveTime[i][j] <= 10^9
 */
public class Solution3341_FindMinimumTimeToReachLastRoomI_Approach3 {
    public int minTimeToReach(int[][] moveTime) {
        int n = moveTime.length;
        int m = moveTime[0].length;
        boolean[][] visited = new boolean[n][m];
        
        int[][] bestTime = new int[n][m];
        for (int[] row : bestTime) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        
        int[][] dir = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};
        int ans = Integer.MAX_VALUE;

        // Helper function
        void helper(int i, int j, int time) {
            if (time >= bestTime[i][j]) return;
            bestTime[i][j] = time;

            if (i == n - 1 && j == m - 1) {
                ans = Math.min(ans, time);
                return;
            }

            for (int[] d : dir) {
                int x = i + d[0];
                int y = j + d[1];
                if (x >= 0 && x < n && y >= 0 && y < m && !visited[x][y]) {
                    visited[x][y] = true;
                    int wait = moveTime[x][y];
                    int nextTime = wait > time ? wait + 1 : time + 1;
                    if (i == 0 && j == 0 && wait <= time) {
                        nextTime = 1 + wait;
                    }
                    helper(x, y, nextTime);
                    visited[x][y] = false;
                }
            }
        }

        visited[0][0] = true;
        helper(0, 0, 0);
        return ans;
    }
}
