package leetcode.matrix.lc_0803_bricks_falling_when_hit.java;

// Problem: Bricks Falling When Hit
// Approach 2/3: Bricks Falling After Hit. JAVA(EASY DSU)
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
public class Solution0803_BricksFallingWhenHit_Approach2 {
    // DSU is always good at joining, not breaking.
    // So, we will firstly create a copy grid, where all hitted cells will be removed...we'll amrk them as 0
    // Now, in this copy grid, we will apply DSU to find the size of the big stable component. 
    // Note that we will connect all the stable components to a virtual TOP node
    // After that, we will start joining the hitted cells in the reversed order.
    // After each join, we will calculate the new size, and answer for that query will be (new - old - 1)
    // -1 since the hitted brick isn't counted

    int m, n;
    int[] parent;
    int[] size;
    static int[] dr = {1, -1, 0, 0};
    static int[] dc = {0, 0, 1, -1};
  
    public int[] hitBricks(int[][] grid, int[][] hits){
        m = grid.length;
        n = grid[0].length;

        int[][] copy = new int[m][n];

        // copy original grid
        for (int i = 0; i < m; i++){
            copy[i] = grid[i].clone();
        }

        // create a TOP virtual node which will connect all the stable components together
        int TOP = m * n;  // because (0 to (n * m - 1)) ids are already assigned to cells of the grid

        // 1 size extra for TOP node
        parent = new int[m * n + 1];
        size = new int[m * n + 1];

        for(int i = 0; i <= m * n; i++){
            parent[i] = i;
            size[i] = 1;
        }
        
        // marking all hits first
        for(int it[] : hits){
            copy[it[0]][it[1]] = 0;
        }

        // build dsu 
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                if(copy[i][j] == 0){    
                    continue;    // we only want to connect cells have value = 1
                }

                if(i == 0){
                    union(id(i, j), TOP); // connect with TOP node
                }

                if(i > 0 && copy[i - 1][j] == 1){
                    union(id(i, j), id(i - 1, j));  // connecting with top
                }

                if(j > 0 && copy[i][j - 1] == 1){
                    union(id(i, j), id(i, j - 1));  // connecting with left
                }
            }
        }

        int[] res = new int[hits.length];

        // start joining hit cells
        for(int k = hits.length - 1; k >= 0; k--){
            int r = hits[k][0];
            int c = hits[k][1];

            if(grid[r][c] == 0){
                res[k] = 0;
                continue;
            }

            int before = size[find(TOP)];
            copy[r][c] = 1;
            int curr = id(r, c);

            // connect curr to all its neighbors with val = 1, coz we want to connect curr to the TOP component
            if(r == 0){
                union(curr, TOP);
            }

            for(int i = 0; i < 4; i++){
                int nr = r + dr[i];
                int nc = c + dc[i];

                if(nr >= 0 && nr < m && nc >= 0 && nc < n && copy[nr][nc] == 1){
                    union(curr, id(nr, nc));
                }
            }

            int after = size[find(TOP)];
            res[k] = Math.max(0, (after - before - 1)); // to avoid -1
        }
        return res;
    }
    public int id(int i, int j){
        return i * n + j;
    }

    public int find(int x){
        if(parent[x] == x){
            return x;
        }
        return parent[x] = find(parent[x]);
    }

    public void union(int x, int y){
        int px = find(x);
        int py = find(y);

        if(px == py){
            return;
        }
        if(size[py] > size[px]){
            int temp = px;
            px = py;
            py = temp;
        }
        size[px] += size[py];
        parent[py] = px;
        return;
    }
}
