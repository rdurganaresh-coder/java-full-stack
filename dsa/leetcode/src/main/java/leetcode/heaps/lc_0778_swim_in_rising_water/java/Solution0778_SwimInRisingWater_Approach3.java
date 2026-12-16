package leetcode.heaps.lc_0778_swim_in_rising_water.java;

// Problem: Swim in Rising Water
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/swim-in-rising-water/

import java.util.*;

// Solution: Greedy Approach with Min Heap
// Time Complexity: O((n^2)*log(n))
/**
 * [PROBLEM STATEMENT]
 * #778 - Swim in Rising Water (Hard)
 *
 * You are given an n x n integer matrix grid where each value grid[i][j] represents the elevation at that
 * point (i, j).
 *
 * It starts raining, and water gradually rises over time. At time t, the water level is t, meaning any cell
 * with elevation less than equal to t is submerged or reachable.
 *
 * You can swim from a square to another 4-directionally adjacent square if and only if the elevation of
 * both squares individually are at most t. You can swim infinite distances in zero time. Of course, you
 * must stay within the boundaries of the grid during your swim.
 *
 * Return the minimum time until you can reach the bottom right square (n - 1, n - 1) if you start at the
 * top left square (0, 0).
 *
 * Example 1:
 *
 * Input: grid = [[0,2],[1,3]]
 * Output: 3
 * Explanation:
 * At time 0, you are in grid location (0, 0).
 * You cannot go anywhere else because 4-directionally adjacent neighbors have a higher elevation than t = 0.
 * You cannot reach point (1, 1) until time 3.
 * When the depth of water is 3, we can swim anywhere inside the grid.
 *
 * Example 2:
 *
 * Input: grid = [[0,1,2,3,4],[24,23,22,21,5],[12,13,14,15,16],[11,17,18,19,20],[10,9,8,7,6]]
 * Output: 16
 * Explanation: The final route is shown.
 * We need to wait until time 16 so that (0, 0) and (4, 4) are connected.
 *
 * Constraints:
 *
 * - n == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= n <= 50
 *
 * - 0 <= grid[i][j] < n^2
 *
 * - Each value grid[i][j] is unique.
 */
public class Solution0778_SwimInRisingWater_Approach3 {

    private int[][] dirs = { { -1, 0 }, { 1, 0 }, { 0, -1 }, { 0, 1 } };

    public int swimInWater(int[][] grid) {
        int len = grid.length;

        if (len == 1) {
            return 0;
        }

        var seen = new boolean[len][len];
        seen[0][0] = true;

        var minHeap = new PriorityQueue<Integer[]>((a, b) -> a[0] - b[0]);
        minHeap.add(new Integer[] { grid[0][0], 0, 0 });

        int result = 0;

        while (!minHeap.isEmpty()) {
            var curr = minHeap.poll();

            result = Math.max(result, curr[0]);

            if (curr[1] == len - 1 && curr[2] == len - 1) {
                break;
            }

            for (int i = 0; i < 4; i++) {
                int x = curr[1] + dirs[i][0];
                int y = curr[2] + dirs[i][1];

                if (x < 0 || x >= len || y < 0 || y >= len || seen[x][y]) {
                    continue;
                }

                minHeap.add(new Integer[] { grid[x][y], x, y });
                seen[x][y] = true;
            }
        }

        return result;
    }
}
