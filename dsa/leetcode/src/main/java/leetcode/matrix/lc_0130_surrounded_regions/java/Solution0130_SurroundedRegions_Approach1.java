package leetcode.matrix.lc_0130_surrounded_regions.java;

// Problem: Surrounded Regions
// Approach 1/2: Graph Traversal DFS 🎯| Optimised Approach 🧠| Java, Javascript, C++, Python Code
// Source: https://leetcode.com/problems/surrounded-regions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #130 - Surrounded Regions (Medium)
 *
 * You are given an m x n matrix board containing letters 'X' and 'O', capture regions that are surrounded:
 *
 * - Connect: A cell is connected to adjacent cells horizontally or vertically.
 *
 * - Region: To form a region connect every 'O' cell.
 *
 * - Surround: A region is surrounded if none of the 'O' cells in that region are on the edge of the board.
 * Such regions are completely enclosed by 'X' cells.
 *
 * To capture a surrounded region, replace all 'O's with 'X's in-place within the original board. You do not
 * need to return anything.
 *
 * Example 1:
 *
 * Input: board = [["X","X","X","X"],["X","O","O","X"],["X","X","O","X"],["X","O","X","X"]]
 *
 * Output: [["X","X","X","X"],["X","X","X","X"],["X","X","X","X"],["X","O","X","X"]]
 *
 * Explanation:
 *
 * In the above diagram, the bottom region is not captured because it is on the edge of the board and cannot
 * be surrounded.
 *
 * Example 2:
 *
 * Input: board = [["X"]]
 *
 * Output: [["X"]]
 *
 * Constraints:
 *
 * - m == board.length
 *
 * - n == board[i].length
 *
 * - 1 <= m, n <= 200
 *
 * - board[i][j] is 'X' or 'O'.
 */
public class Solution0130_SurroundedRegions_Approach1 {
    public void solve(char[][] board) {
        int m = board.length;
        int n = board[0].length;
        // visited matrix to mark all 'O's connected to the boundary
        boolean[][] vis = new boolean[m][n];

        // 1. DFS from first/last columns
        for(int i =0;i<m;i++){
            if(board[i][0] == 'O' && vis[i][0] == false){
                dfs(i,0,board,vis);
            }
            if(board[i][n-1] == 'O' && vis[i][n-1] == false){
                dfs(i,n-1,board,vis);
            }
        }
        // 2. DFS from first/last rows
        for(int j = 0;j<n;j++){
            if(board[0][j] == 'O' && vis[0][j] == false){
                dfs(0,j,board,vis);
            }
            if(board[m-1][j] == 'O' && vis[m-1][j] == false){
                dfs(m-1,j,board,vis);
            }
        }

        // 3. Flip surrounded 'O's
        for(int i =0;i<m;i++){
            for(int j =0;j<n;j++){
                // Flip 'O' if it's not marked as visited (i.e., not connected to border)
                if(board[i][j] == 'O' && vis[i][j] == false){
                    board[i][j] = 'X';
                }
            }
        }
    }
    
    public void dfs(int i, int j, char[][] board, boolean[][] vis){
        int m = board.length;
        int n = board[0].length;

        // Base case: out of bounds, already visited, or 'X'
        if(i<0 || j<0 || i>=m || j>=n || vis[i][j] == true || board[i][j] == 'X'){
            return;
        }
        
        vis[i][j] = true;

        // DFS in all 4 directions
        dfs(i+1,j,board,vis);
        dfs(i,j+1,board,vis);
        dfs(i-1,j,board,vis);
        dfs(i,j-1,board,vis);
    }
}
