package leetcode.matrix.lc_1260_shift_2d_grid.java;

// Problem: Shift 2D Grid
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/shift-2d-grid/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1260 - Shift 2D Grid (Easy)
 *
 * Given a 2D grid of size m x n and an integer k. You need to shift the grid k times.
 *
 * In one shift operation:
 *
 * - Element at grid[i][j] moves to grid[i][j + 1].
 *
 * - Element at grid[i][n - 1] moves to grid[i + 1][0].
 *
 * - Element at grid[m - 1][n - 1] moves to grid[0][0].
 *
 * Return the 2D grid after applying shift operation k times.
 *
 * Example 1:
 *
 * Input: grid = [[1,2,3],[4,5,6],[7,8,9]], k = 1
 * Output: [[9,1,2],[3,4,5],[6,7,8]]
 *
 * Example 2:
 *
 * Input: grid = [[3,8,1,9],[19,7,2,5],[4,6,11,10],[12,0,21,13]], k = 4
 * Output: [[12,0,21,13],[3,8,1,9],[19,7,2,5],[4,6,11,10]]
 *
 * Example 3:
 *
 * Input: grid = [[1,2,3],[4,5,6],[7,8,9]], k = 9
 * Output: [[1,2,3],[4,5,6],[7,8,9]]
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m <= 50
 *
 * - 1 <= n <= 50
 *
 * - -1000 <= grid[i][j] <= 1000
 *
 * - 0 <= k <= 100
 */
public class Solution1260_Shift2dGrid_Approach3 {
    static final int ROW = 0, COL = 1;
    public List<List<Integer>> shiftGrid(int[][] grid, int k) {
        final int M = grid.length, N = grid[0].length;
        
        BiFunction<Integer, Integer, Integer> posToVal = (r, c) ->
            r * N + c;
        Function<Integer, int[]> valToPos = (v) ->
            new int[] {v / N, v % N};
        
        List<List<Integer>> res = new ArrayList<>();
        for(int i = 0; i < M; i++) {
            Integer[] tmp = new Integer[N];
            for(int j = 0; j < N; j++)
                tmp[j] = 0;
            res.add(Arrays.asList(tmp));
        }
        for(int r = 0; r < M; r++)
            for(int c = 0; c < N; c++) {
                int newVal = (posToVal.apply(r, c) + k) % (M * N);
                int[] newRC = valToPos.apply(newVal);
                res.get(newRC[ROW]).set(newRC[COL], grid[r][c]);
            }
        return res;
    }
}
