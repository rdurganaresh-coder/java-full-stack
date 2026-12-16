package leetcode.matrix.lc_0994_rotting_oranges.java;

// Problem: Rotting Oranges
// Approach 1/2: From Fresh to Rotten🍊: A BFS Epidemic Simulation 🦠
// Source: https://leetcode.com/problems/rotting-oranges/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #994 - Rotting Oranges (Medium)
 *
 * You are given an m x n grid where each cell can have one of three values:
 *
 * - 0 representing an empty cell,
 *
 * - 1 representing a fresh orange, or
 *
 * - 2 representing a rotten orange.
 *
 * Every minute, any fresh orange that is 4-directionally adjacent to a rotten orange becomes rotten.
 *
 * Return the minimum number of minutes that must elapse until no cell has a fresh orange. If this is
 * impossible, return -1.
 *
 * Example 1:
 *
 * Input: grid = [[2,1,1],[1,1,0],[0,1,1]]
 * Output: 4
 *
 * Example 2:
 *
 * Input: grid = [[2,1,1],[0,1,1],[1,0,1]]
 * Output: -1
 * Explanation: The orange in the bottom left corner (row 2, column 0) is never rotten, because rotting only
 * happens 4-directionally.
 *
 * Example 3:
 *
 * Input: grid = [[0,2]]
 * Output: 0
 * Explanation: Since there are already no fresh oranges at minute 0, the answer is just 0.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 10
 *
 * - grid[i][j] is 0, 1, or 2.
 */
public class Solution0994_RottingOranges_Approach1 {
    class Pair{
        int row,col,time;

        Pair(int r, int c, int t){
            row = r;
            col = c;
            time = t;
        }
    }

    public int orangesRotting(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;

        Queue<Pair> q = new LinkedList<>();

        //1.add all rotten oranges to queue , also keep a track of fresh oranges
        int freshCnt = 0;

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j] == 2){
                    q.add(new Pair(i,j,0));
                }
                if(grid[i][j] == 1){
                    freshCnt++;
                }
            }
        }

        //2. the adj 4 directions , where we can move
        int dRow[] = {-1,1,0,0};
        int dCol[] = {0,0,-1,1};

        //3.4-directional bfs on the ele of queue , also keeping RottenCnt and Maxtime

        int rc =0,maxTime =0;

        while(!q.isEmpty()){
            Pair curr = q.poll();
            int row = curr.row;
            int col = curr.col;
            int time = curr.time;
            //we need to update the maxTime
            maxTime = Math.max(maxTime,time);

            //traverse in all 4 directions
            for(int k=0;k<4;k++){
                int newR = row+dRow[k];
                int newC = col+dCol[k];

                //check if are we within the bounds
                if(newR >=0 && newR < n && newC >= 0 && newC < m && grid[newR]
                [newC] == 1){
                    //if 1 we can rot it so add to queue
                    //rot the orange
                    grid[newR][newC] = 2;
                    q.add(new Pair(newR,newC,time+1));
                    rc++; //increment the rottenCnt
                }
            }
        }

        // 4.return the ans 
        return rc == freshCnt ? maxTime:-1;
        //we can say if rc == freshcnt all oranges have been rottenn out , else some are remaining.

    }
}
