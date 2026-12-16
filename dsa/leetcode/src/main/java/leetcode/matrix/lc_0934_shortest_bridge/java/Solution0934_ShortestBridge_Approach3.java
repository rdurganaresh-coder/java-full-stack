package leetcode.matrix.lc_0934_shortest_bridge.java;

// Problem: Shortest Bridge
// Approach 3/3: [Beats 100%🔥] | DFS + Multi-Source BFS , Easy Explanation🚀 | Java, C++, Python, JavaScript
// Source: https://leetcode.com/problems/shortest-bridge/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #934 - Shortest Bridge (Medium)
 *
 * You are given an n x n binary matrix grid where 1 represents land and 0 represents water.
 *
 * An island is a 4-directionally connected group of 1's not connected to any other 1's. There are exactly
 * two islands in grid.
 *
 * You may change 0's to 1's to connect the two islands to form one island.
 *
 * Return the smallest number of 0's you must flip to connect the two islands.
 *
 * Example 1:
 *
 * Input: grid = [[0,1],[1,0]]
 * Output: 1
 *
 * Example 2:
 *
 * Input: grid = [[0,1,0],[0,0,0],[0,0,1]]
 * Output: 2
 *
 * Example 3:
 *
 * Input: grid = [[1,1,1,1,1],[1,0,0,0,1],[1,0,1,0,1],[1,0,0,0,1],[1,1,1,1,1]]
 * Output: 1
 *
 * Constraints:
 *
 * - n == grid.length == grid[i].length
 *
 * - 2 <= n <= 100
 *
 * - grid[i][j] is either 0 or 1.
 *
 * - There are exactly two islands in grid.
 */
public class Solution0934_ShortestBridge_Approach3 {
    int n;
    boolean[][] visited;
    Queue<int[]> que = new LinkedList<>();
    int[][] directions = {{-1,0},{1,0},{0,1},{0,-1}};

    public int shortestBridge(int[][] grid) {
        n = grid.length;
        visited = new boolean[n][n];
        boolean found = false;

        // Step 1: Find the first island and push its border/cells into the queue via DFS
        for (int i = 0; i < n && !found; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1) {
                    dfs(grid, i, j);
                    found = true;
                    break;
                }
            }
        }   

        // Step 2: BFS to expand outward until hitting the second island
        while(!que.isEmpty()){
            int[] node = que.poll();
            int r = node[0], c = node[1], val = node[2];
            
            for(int[] dir : directions){
                int newR = r + dir[0], newC = c + dir[1];
                if(newR >= 0 && newR < n && newC >= 0 && newC < n && !visited[newR][newC]){
                    if(grid[newR][newC] == 0){
                        visited[newR][newC] = true;
                        que.offer(new int[]{newR, newC, val + 1});
                    }
                    else if(grid[newR][newC] == 1){
                        // Found the second island
                        return val - 2; 
                    }
                }
            }
        }
        return 0;
    }
    
    void dfs(int[][] grid, int i, int j){
        visited[i][j] = true;
        for(int[] dir : directions){
            int newR = i + dir[0], newC = j + dir[1];
            if(newR >= 0 && newR < n && newC >= 0 && newC < n && !visited[newR][newC]){
                if(grid[newR][newC] == 0) {
                    visited[newR][newC] = true;
                    que.offer(new int[]{newR, newC, 2}); // Start bridge count at 2
                }
                else if(grid[newR][newC] == 1) dfs(grid, newR, newC);
            }
        }
    }
}
