package leetcode.matrix.lc_1034_coloring_a_border.java;

// Problem: Coloring A Border
// Approach 1/1: solve this !!
// Source: https://leetcode.com/problems/coloring-a-border/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1034 - Coloring A Border (Medium)
 *
 * You are given an m x n integer matrix grid, and three integers row, col, and color. Each value in the
 * grid represents the color of the grid square at that location.
 *
 * Two squares are called adjacent if they are next to each other in any of the 4 directions.
 *
 * Two squares belong to the same connected component if they have the same color and they are adjacent.
 *
 * The border of a connected component is all the squares in the connected component that are either
 * adjacent to (at least) a square not in the component, or on the boundary of the grid (the first or last
 * row or column).
 *
 * You should color the border of the connected component that contains the square grid[row][col] with color.
 *
 * Return the final grid.
 *
 * Example 1:
 *
 * Input: grid = [[1,1],[1,2]], row = 0, col = 0, color = 3
 * Output: [[3,3],[3,2]]
 *
 * Example 2:
 *
 * Input: grid = [[1,2,2],[2,3,2]], row = 0, col = 1, color = 3
 * Output: [[1,3,3],[2,3,3]]
 *
 * Example 3:
 *
 * Input: grid = [[1,1,1],[1,1,1],[1,1,1]], row = 1, col = 1, color = 2
 * Output: [[2,2,2],[2,1,2],[2,2,2]]
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 50
 *
 * - 1 <= grid[i][j], color <= 1000
 *
 * - 0 <= row < m
 *
 * - 0 <= col < n
 */
public class Solution1034_ColoringABorder 
{
    int m, n;
    int originalColor;
    boolean[][] visited;
    boolean[][] isBorder;
    int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

    public int[][] colorBorder(int[][] grid, int row, int col, int color) 
    {
        m = grid.length;
        n = grid[0].length;
        originalColor = grid[row][col];
        visited = new boolean[m][n];
        isBorder = new boolean[m][n];
        dfs(grid, row, col);
        for (int i = 0; i < m; i++)
         {
            for (int j = 0; j < n; j++) 
            {
                if (isBorder[i][j]) 
                {
                    grid[i][j] = color;
                }
            }
        }
        return grid;
    }
    public void dfs(int[][] grid, int r, int c) 
    {
        visited[r][c] = true;
        boolean border = false;
        for (int[] d : directions) 
        {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr < 0 || nc < 0 || nr >= m || nc >= n) 
            {
                border = true;
            } 
            else if (grid[nr][nc] != originalColor)
            {
                border = true;
            } 
            else if (!visited[nr][nc]) 
            {
                dfs(grid, nr, nc);
            }
        }
        if (border)
        {
            isBorder[r][c] = true;
        }
    }
}
