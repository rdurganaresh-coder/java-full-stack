package leetcode.graphs.lc_1568_minimum_number_of_days_to_disconnect_island.java;

// Problem: Minimum Number of Days to Disconnect Island
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/minimum-number-of-days-to-disconnect-island/

import java.util.*;

/*------------------------------------
  Time complexity: (m*n)^2
  Space complexity: (m*n)
------------------------------------*/  

/**
 * [PROBLEM STATEMENT]
 * #1568 - Minimum Number of Days to Disconnect Island (Hard)
 *
 * You are given an m x n binary grid grid where 1 represents land and 0 represents water. An island is a
 * maximal 4-directionally (horizontal or vertical) connected group of 1's.
 *
 * The grid is said to be connected if we have exactly one island, otherwise is said disconnected.
 *
 * In one day, we are allowed to change any single land cell (1) into a water cell (0).
 *
 * Return the minimum number of days to disconnect the grid.
 *
 * Example 1:
 *
 * Input: grid = [[0,1,1,0],[0,1,1,0],[0,0,0,0]]
 *
 * Output: 2
 * Explanation: We need at least 2 days to get a disconnected grid.
 * Change land grid[1][1] and grid[0][2] to water and get 2 disconnected island.
 *
 * Example 2:
 *
 * Input: grid = [[1,1]]
 * Output: 2
 * Explanation: Grid of full water is also disconnected ([[1,1]] -> [[0,0]]), 0 islands.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 30
 *
 * - grid[i][j] is either 0 or 1.
 */
public class Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3 {
    public int minDays(int[][] grid) {
        if(count_lands(grid) != 1)
            return 0;

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[r].length; c++){
                if(grid[r][c] == 0)
                    continue;

                grid[r][c] = 0;
                if(count_lands(grid) != 1)
                    return 1;

                grid[r][c] = 1;        
            }
        }

        return 2;
    }
    private void dfs(int[][] grid, int r, int c, Set<String> visited){
        if(r < 0 || c < 0 || r >= grid.length || c >= grid[r].length || grid[r][c] == 0)
            return;

        String pos = r + "," + c;
        if(visited.contains(pos))
            return;

        visited.add(pos);

        dfs(grid, r+1, c, visited);    
        dfs(grid, r, c+1, visited);    
        dfs(grid, r-1, c, visited);    
        dfs(grid, r, c-1, visited);    
    }
    
    private int count_lands(int[][] grid){
        Set<String> visited = new HashSet<>();
        int count = 0;

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[r].length; c++){
                if(grid[r][c] == 1 && !visited.contains(r + "," + c)){
                    dfs(grid, r, c, visited);
                    count += 1;
                }
            }
        }

        return count;
    }
}
