package leetcode.heaps.lc_0407_trapping_rain_water_ii.java;

// Problem: Trapping Rain Water II
// Approach 3/3: From Brute force to BFS + heap Detailed Guide | Multiple Languages ✅
// Source: https://leetcode.com/problems/trapping-rain-water-ii/

import java.util.*;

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
public class Solution0407_TrappingRainWaterIi_Approach3 {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length, n = heightMap[0].length;
        if (m <= 2 || n <= 2) return 0;

        boolean[][] visited = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // push borders
        for (int i = 0; i < m; i++) {
            pq.offer(new int[]{heightMap[i][0], i, 0});
            pq.offer(new int[]{heightMap[i][n-1], i, n-1});
            visited[i][0] = visited[i][n-1] = true;
        }
        for (int j = 0; j < n; j++) {
            pq.offer(new int[]{heightMap[0][j], 0, j});
            pq.offer(new int[]{heightMap[m-1][j], m-1, j});
            visited[0][j] = visited[m-1][j] = true;
        }

        int res = 0;
        int[] dirs = {1, 0, -1, 0, 1};

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int h = cur[0], x = cur[1], y = cur[2];

            for (int k = 0; k < 4; k++) {
                int nx = x + dirs[k], ny = y + dirs[k+1];
                if (nx < 0 || nx >= m || ny < 0 || ny >= n || visited[nx][ny]) continue;

                visited[nx][ny] = true;
                if (heightMap[nx][ny] < h) {
                    res += h - heightMap[nx][ny];
                }
                pq.offer(new int[]{Math.max(heightMap[nx][ny], h), nx, ny});
            }
        }
        return res;
    }
}
