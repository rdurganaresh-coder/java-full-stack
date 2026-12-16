package leetcode.arrays.lc_2768_number_of_black_blocks.java;

// Problem: Number of Black Blocks
// Approach 3/3: Easy Approach and Easy to Understand (Beginner Friendly) 😊😊
// Source: https://leetcode.com/problems/number-of-black-blocks/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2768 - Number of Black Blocks (Medium)
 *
 * You are given two integers m and n representing the dimensions of a 0-indexed m x n grid.
 *
 * You are also given a 0-indexed 2D integer matrix coordinates, where coordinates[i] = [x, y] indicates
 * that the cell with coordinates [x, y] is colored black. All cells in the grid that do not appear in
 * coordinates are white.
 *
 * A block is defined as a 2 x 2 submatrix of the grid. More formally, a block with cell [x, y] as its top-
 * left corner where 0 <= x < m - 1 and 0 <= y < n - 1 contains the coordinates [x, y], [x + 1, y], [x, y +
 * 1], and [x + 1, y + 1].
 *
 * Return a 0-indexed integer array arr of size 5 such that arr[i] is the number of blocks that contains
 * exactly i black cells.
 *
 * Example 1:
 *
 * Input: m = 3, n = 3, coordinates = [[0,0]]
 * Output: [3,1,0,0,0]
 * Explanation: The grid looks like this:
 *
 * There is only 1 block with one black cell, and it is the block starting with cell [0,0].
 * The other 3 blocks start with cells [0,1], [1,0] and [1,1]. They all have zero black cells.
 * Thus, we return [3,1,0,0,0].
 *
 * Example 2:
 *
 * Input: m = 3, n = 3, coordinates = [[0,0],[1,1],[0,2]]
 * Output: [0,2,2,0,0]
 * Explanation: The grid looks like this:
 *
 * There are 2 blocks with two black cells (the ones starting with cell coordinates [0,0] and [0,1]).
 * The other 2 blocks have starting cell coordinates of [1,0] and [1,1]. They both have 1 black cell.
 * Therefore, we return [0,2,2,0,0].
 *
 * Constraints:
 *
 * - 2 <= m <= 10^5
 *
 * - 2 <= n <= 10^5
 *
 * - 0 <= coordinates.length <= 10^4
 *
 * - coordinates[i].length == 2
 *
 * - 0 <= coordinates[i][0] < m
 *
 * - 0 <= coordinates[i][1] < n
 *
 * - It is guaranteed that coordinates contains pairwise distinct coordinates.
 */
public class Solution2768_NumberOfBlackBlocks_Approach3 {
    public long[] countBlackBlocks(int m, int n, int[][] coordinates) {
        Set<Long> set = new HashSet<>();
        for(int[] coordinate : coordinates) {
            set.add(((long) coordinate[0] * n) + coordinate[1]);
        }

        long[] ans = new long[5];
        for(int[] cord : coordinates) {
            
            int cnt = 1;
            int[][] dirs1 = {{0, 1}, {1, 1}, {1, 0}};
            for (int[] dir : dirs1) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;

            cnt = 1;
            int[][] dirs2 = {{0, -1}, {1, 0}, {1, -1}};
            for (int[] dir : dirs2) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;

            cnt = 1;
            int[][] dirs3 = {{0, -1}, {-1, -1}, {-1, 0}};
            for (int[] dir : dirs3) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;

            cnt = 1;
            int[][] dirs4 = {{0, 1}, {-1, 0}, {-1, 1}};
            for (int[] dir : dirs4) {
                int x = cord[0] + dir[0];
                int y = cord[1] + dir[1];
                if (x < 0 || y < 0 || x >= m || y >= n) {
                    cnt = -1;
                    break;
                }

                if (set.contains(((long) x * n) + y)) cnt++;
            }
            if (cnt != -1) ans[cnt]++;
        }

        for(int i = 2; i < 5;i++) {
            ans[i] /= i;
        }

        long total = (long) (m - 1) *(n-1);

        for(long ele: ans) total -= ele;
        ans[0] = total;

        return ans;
    }
}
