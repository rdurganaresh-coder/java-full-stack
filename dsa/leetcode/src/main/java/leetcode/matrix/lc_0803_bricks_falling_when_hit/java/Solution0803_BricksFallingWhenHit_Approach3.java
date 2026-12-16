package leetcode.matrix.lc_0803_bricks_falling_when_hit.java;

// Problem: Bricks Falling When Hit
// Approach 3/3: Java: DFS and Union-Find Solutions with Reverse Thinking
// Source: https://leetcode.com/problems/bricks-falling-when-hit/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #803 - Bricks Falling When Hit (Hard)
 *
 * You are given an m x n binary grid, where each 1 represents a brick and 0 represents an empty space. A
 * brick is stable if:
 *
 * - It is directly connected to the top of the grid, or
 *
 * - At least one other brick in its four adjacent cells is stable.
 *
 * You are also given an array hits, which is a sequence of erasures we want to apply. Each time we want to
 * erase the brick at the location hits[i] = (row_i, col_i). The brick on that location (if it exists) will
 * disappear. Some other bricks may no longer be stable because of that erasure and will fall. Once a brick
 * falls, it is immediately erased from the grid (i.e., it does not land on other stable bricks).
 *
 * Return an array result, where each result[i] is the number of bricks that will fall after the i^th
 * erasure is applied.
 *
 * Note that an erasure may refer to a location with no brick, and if it does, no bricks drop.
 *
 * Example 1:
 *
 * Input: grid = [[1,0,0,0],[1,1,1,0]], hits = [[1,0]]
 * Output: [2]
 * Explanation: Starting with the grid:
 * [[1,0,0,0],
 *  [1,1,1,0]]
 * We erase the underlined brick at (1,0), resulting in the grid:
 * [[1,0,0,0],
 *  [0,1,1,0]]
 * The two underlined bricks are no longer stable as they are no longer connected to the top nor adjacent to
 * another stable brick, so they will fall. The resulting grid is:
 * [[1,0,0,0],
 *  [0,0,0,0]]
 * Hence the result is [2].
 *
 * Example 2:
 *
 * Input: grid = [[1,0,0,0],[1,1,0,0]], hits = [[1,1],[1,0]]
 * Output: [0,0]
 * Explanation: Starting with the grid:
 * [[1,0,0,0],
 *  [1,1,0,0]]
 * We erase the underlined brick at (1,1), resulting in the grid:
 * [[1,0,0,0],
 *  [1,0,0,0]]
 * All remaining bricks are still stable, so no bricks fall. The grid remains the same:
 * [[1,0,0,0],
 *  [1,0,0,0]]
 * Next, we erase the underlined brick at (1,0), resulting in the grid:
 * [[1,0,0,0],
 *  [0,0,0,0]]
 * Once again, all remaining bricks are still stable, so no bricks fall.
 * Hence the result is [0,0].
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 200
 *
 * - grid[i][j] is 0 or 1.
 *
 * - 1 <= hits.length <= 4 * 10^4
 *
 * - hits[i].length == 2
 *
 * - 0 <= x_i <= m - 1
 *
 * - 0 <= y_i <= n - 1
 *
 * - All (x_i, y_i) are unique.
 */
public class Solution0803_BricksFallingWhenHit_Approach3 {
    int[][] grid;
    int n, m;
    
    // DFS to count and mark all connected bricks starting from (i,j)
    // Returns number of newly stabilized bricks (excluding the starting brick)
    private int dfs(int i, int j) {
        grid[i][j] = 2;  // Mark as stable
        int count = 0;
        
        // Check 4 directions
        if (i + 1 < n && grid[i + 1][j] == 1) 
            count += 1 + dfs(i + 1, j);
        if (i - 1 >= 0 && grid[i - 1][j] == 1) 
            count += 1 + dfs(i - 1, j);
        if (j + 1 < m && grid[i][j + 1] == 1) 
            count += 1 + dfs(i, j + 1);
        if (j - 1 >= 0 && grid[i][j - 1] == 1) 
            count += 1 + dfs(i, j - 1);
            
        return count;
    }
    
    public int[] hitBricks(int[][] grid, int[][] hits) {
        this.grid = grid;
        n = grid.length;
        m = grid[0].length;
        
        // Step 1: Apply all hits (decrement to mark as removed)
        for (int[] hit : hits) {
            grid[hit[0]][hit[1]]--;
        }
        
        // Step 2: Mark all stable bricks (connected to top) as 2
        for (int i = 0; i < m; i++) {
            if (grid[0][i] == 1) {
                dfs(0, i);
            }
        }
        
        // Step 3: Process hits in reverse order
        int l = hits.length;
        int[] ans = new int[l];
        
        for (int i = l - 1; i >= 0; i--) {
            int x = hits[i][0];
            int y = hits[i][1];
            grid[x][y]++;  // Restore the brick
            
            // Check if this brick should be stable:
            // - It's on top row, OR
            // - Adjacent to any stable brick (grid value 2)
            if (grid[x][y] == 1 && 
                (x == 0 || 
                 (x > 0 && grid[x - 1][y] == 2) ||
                 (x < n - 1 && grid[x + 1][y] == 2) ||
                 (y > 0 && grid[x][y - 1] == 2) ||
                 (y < m - 1 && grid[x][y + 1] == 2))) {
                
                ans[i] = dfs(x, y);  // Count newly stabilized bricks
            }
        }
        
        return ans;
    }
}
