package leetcode.heaps.lc_0407_trapping_rain_water_ii.java;

// Problem: Trapping Rain Water II
// Approach 2/3: 🌟31ms | Beats 51.01% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
// Source: https://leetcode.com/problems/trapping-rain-water-ii/

import java.util.*;

import java.util.PriorityQueue;

/**
 * [PROBLEM STATEMENT]
 * #407 - Trapping Rain Water II (Hard)
 *
 * Given an m x n integer matrix heightMap representing the height of each unit cell in a 2D elevation map,
 * return the volume of water it can trap after raining.
 *
 * Example 1:
 *
 * Input: heightMap = [[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]
 * Output: 4
 * Explanation: After the rain, water is trapped between the blocks.
 * We have two small ponds 1 and 3 units trapped.
 * The total volume of water trapped is 4.
 *
 * Example 2:
 *
 * Input: heightMap = [[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]
 * Output: 10
 *
 * Constraints:
 *
 * - m == heightMap.length
 *
 * - n == heightMap[i].length
 *
 * - 1 <= m, n <= 200
 *
 * - 0 <= heightMap[i][j] <= 2 * 10^4
 */
public class Solution0407_TrappingRainWaterIi_Approach2 {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length, n = heightMap[0].length;
        if (m < 3 || n < 3)
            return 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            pq.offer(new int[] { heightMap[i][0], i, 0 });
            pq.offer(new int[] { heightMap[i][n - 1], i, n - 1 });
            visited[i][0] = visited[i][n - 1] = true;
        }
        for (int j = 0; j < n; j++) {
            pq.offer(new int[] { heightMap[0][j], 0, j });
            pq.offer(new int[] { heightMap[m - 1][j], m - 1, j });
            visited[0][j] = visited[m - 1][j] = true;
        }

        int result = 0;
        int[][] directions = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        while (!pq.isEmpty()) {
            int[] cell = pq.poll();
            int height = cell[0], x = cell[1], y = cell[2];

            for (int[] dir : directions) {
                int nx = x + dir[0], ny = y + dir[1];
                if (nx >= 0 && ny >= 0 && nx < m && ny < n && !visited[nx][ny]) {
                    result += Math.max(0, height - heightMap[nx][ny]);
                    pq.offer(new int[] { Math.max(height, heightMap[nx][ny]), nx, ny });
                    visited[nx][ny] = true;
                }
            }
        }

        return result;
    }
}
