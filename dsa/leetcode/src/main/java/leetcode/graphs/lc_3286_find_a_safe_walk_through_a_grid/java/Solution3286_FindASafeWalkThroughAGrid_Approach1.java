package leetcode.graphs.lc_3286_find_a_safe_walk_through_a_grid.java;

// Problem: Find a Safe Walk Through a Grid
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/find-a-safe-walk-through-a-grid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3286 - Find a Safe Walk Through a Grid (Medium)
 *
 * You are given an m x n binary matrix grid and an integer health.
 *
 * You start on the upper-left corner (0, 0) and would like to get to the lower-right corner (m - 1, n - 1).
 *
 * You can move up, down, left, or right from one cell to another adjacent cell as long as your health
 * remains positive.
 *
 * Cells (i, j) with grid[i][j] = 1 are considered unsafe and reduce your health by 1.
 *
 * Return true if you can reach the final cell with a health value of 1 or more, and false otherwise.
 *
 * Example 1:
 *
 * Input: grid = [[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]], health = 1
 *
 * Output: true
 *
 * Explanation:
 *
 * The final cell can be reached safely by walking along the gray cells below.
 *
 * Example 2:
 *
 * Input: grid = [[0,1,1,0,0,0],[1,0,1,0,0,0],[0,1,1,1,0,1],[0,0,1,0,1,0]], health = 3
 *
 * Output: false
 *
 * Explanation:
 *
 * A minimum of 4 health points is needed to reach the final cell safely.
 *
 * Example 3:
 *
 * Input: grid = [[1,1,1],[1,0,1],[1,1,1]], health = 5
 *
 * Output: true
 *
 * Explanation:
 *
 * The final cell can be reached safely by walking along the gray cells below.
 *
 * Any path that does not go through the cell (1, 1) is unsafe since your health will drop to 0 when
 * reaching the final cell.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 50
 *
 * - 2 <= m * n
 *
 * - 1 <= health <= m + n
 *
 * - grid[i][j] is either 0 or 1.
 */
public class Solution3286_FindASafeWalkThroughAGrid_Approach1 {

    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        int[][] dis = new int[m][n];
        for (int i = 0; i < m; i++) {
            Arrays.fill(dis[i], -1);
        }
        int[][] dirs = { { 0, 1 }, { 1, 0 }, { -1, 0 }, { 0, -1 } };

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            Comparator.comparingInt(a -> a[0])
        );
        pq.offer(new int[] { grid.get(0).get(0), 0, 0 });

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int val = cur[0];
            int cx = cur[1];
            int cy = cur[2];
            if (dis[cx][cy] >= 0) {
                continue;
            }
            dis[cx][cy] = val;
            for (int[] d : dirs) {
                int nx = cx + d[0];
                int ny = cy + d[1];
                if (nx < 0 || ny < 0 || nx >= m || ny >= n) {
                    continue;
                }
                if (dis[nx][ny] >= 0) {
                    continue;
                }
                pq.offer(new int[] { val + grid.get(nx).get(ny), nx, ny });
            }
        }

        return dis[m - 1][n - 1] < health;
    }
}
