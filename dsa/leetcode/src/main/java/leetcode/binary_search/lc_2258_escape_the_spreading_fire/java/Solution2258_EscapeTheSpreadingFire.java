package leetcode.binary_search.lc_2258_escape_the_spreading_fire.java;

// Problem: Escape the Spreading Fire
// Approach 1/1: Simple Self-Explanatory solution || JAVA || BFS || Clean Code || Binary Search
// Source: https://leetcode.com/problems/escape-the-spreading-fire/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2258 - Escape the Spreading Fire (Hard)
 *
 * You are given a 0-indexed 2D integer array grid of size m x n which represents a field. Each cell has one
 * of three values:
 *
 * - 0 represents grass,
 *
 * - 1 represents fire,
 *
 * - 2 represents a wall that you and fire cannot pass through.
 *
 * You are situated in the top-left cell, (0, 0), and you want to travel to the safehouse at the bottom-
 * right cell, (m - 1, n - 1). Every minute, you may move to an adjacent grass cell. After your move, every
 * fire cell will spread to all adjacent cells that are not walls.
 *
 * Return the maximum number of minutes that you can stay in your initial position before moving while still
 * safely reaching the safehouse. If this is impossible, return -1. If you can always reach the safehouse
 * regardless of the minutes stayed, return 10^9.
 *
 * Note that even if the fire spreads to the safehouse immediately after you have reached it, it will be
 * counted as safely reaching the safehouse.
 *
 * A cell is adjacent to another cell if the former is directly north, east, south, or west of the latter
 * (i.e., their sides are touching).
 *
 * Example 1:
 *
 * Input: grid = [[0,2,0,0,0,0,0],[0,0,0,2,2,1,0],[0,2,0,0,1,2,0],[0,0,2,2,2,0,2],[0,0,0,0,0,0,0]]
 * Output: 3
 * Explanation: The figure above shows the scenario where you stay in the initial position for 3 minutes.
 * You will still be able to safely reach the safehouse.
 * Staying for more than 3 minutes will not allow you to safely reach the safehouse.
 *
 * Example 2:
 *
 * Input: grid = [[0,0,0,0],[0,1,2,0],[0,2,0,0]]
 * Output: -1
 * Explanation: The figure above shows the scenario where you immediately move towards the safehouse.
 * Fire will spread to any cell you move towards and it is impossible to safely reach the safehouse.
 * Thus, -1 is returned.
 *
 * Example 3:
 *
 * Input: grid = [[0,0,0],[2,2,0],[1,2,0]]
 * Output: 1000000000
 * Explanation: The figure above shows the initial grid.
 * Notice that the fire is contained by walls and you will always be able to safely reach the safehouse.
 * Thus, 10^9 is returned.
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 2 <= m, n <= 300
 *
 * - 4 <= m * n <= 2 * 10^4
 *
 * - grid[i][j] is either 0, 1, or 2.
 *
 * - grid[0][0] == grid[m - 1][n - 1] == 0
 */
public class Solution2258_EscapeTheSpreadingFire {
    
    int ROW;
    int COL;

    public int maximumMinutes(int[][] grid) {
        
        ROW = grid.length;
        COL = grid[0].length;
        int[][] timeMatrix = new int[ROW][COL];

        int[] dx = {1, 0, 0, -1};
        int[] dy = {0, 1, -1, 0};

        Queue<Cell> fireQueue = new ArrayDeque<>();

        // Storing all the places where fire is present in fireQueue
        for(int i = 0; i < ROW; i++){
            for(int j = 0; j < COL; j++){
                if(grid[i][j] == 1){
                    timeMatrix[i][j] = 0;
                    fireQueue.add(new Cell(i, j, 0));
                }
                else timeMatrix[i][j] = Integer.MAX_VALUE;
            }
        }

        // Using BFS to keep record of time taken by fire to reach to every valid cell
        while(!fireQueue.isEmpty()){
            Cell cell = fireQueue.poll();
            int row = cell.row;
            int col = cell.col;
            int time = cell.time;

            for(int i = 0; i < 4; i++){
                int r = row + dx[i];
                int c = col + dy[i];

                if(!isValid(r, c) || grid[r][c] == 2 || timeMatrix[r][c] < 1 + time)continue;
                else{
                    fireQueue.add(new Cell(r, c, time + 1));
                    timeMatrix[r][c] = time + 1;
                }
            }
        }

        // Using Binary Search for finding Maximum Time for which person can stay at (0,0) cell 
        // and safely reach (ROW - 1, COL - 1) cell
        int left = 0;
        int right = Integer.MAX_VALUE;
        int answer = -1;

        while(left<=right){
            int mid = left + (right - left)/2;
            if(mid < 0) return -1;
            if(isReachingHousePossible(grid, timeMatrix, mid)){
                left = mid + 1;
                answer = mid;
            }
            else right = mid - 1;
        }
        if(answer > Integer.MAX_VALUE - ROW * COL) return 1000000000;
        return answer;
    }

    // Function to check if it is possible for person to reach to safehouse if starting at time == currentTime
    public boolean isReachingHousePossible(int[][] grid, int[][] timeMatrix, int currentTime){
       
       // Using BFS to find time taken by person to reach all valid cells before fire reached there
        Queue<Cell> personQueue = new ArrayDeque<>();
        boolean[][] visited = new boolean[ROW][COL];
        personQueue.add(new Cell(0, 0, currentTime));
        visited[0][0] = true;

        int[] dx = {1, 0, 0, -1};
        int[] dy = {0, 1, -1, 0};

        while(!personQueue.isEmpty()){
            Cell cell = personQueue.poll();
            int row = cell.row;
            int col = cell.col;
            int time = cell.time;

            if(row == ROW - 1 && col == COL - 1) return true;

            for(int i = 0; i<4; i++){
                int r = row + dx[i];
                int c = col + dy[i];

                // Condition for edge case if person and fire reached safehouse at the same time
                // It is considered as safely reaching to safehouse
                if(r == ROW - 1 && c == COL - 1 && timeMatrix[r][c] == time + 1) return true;

                if(!isValid(r, c) || grid[r][c] == 2 || timeMatrix[r][c] <= time + 1 || visited[r][c]) continue;
                
                else{
                    personQueue.add(new Cell(r, c, time+1));
                    visited[r][c] = true;
                }
            }
        }
        return false;
    }

    // Cell class to store time taken by fire to spread to that particular cell
    public class Cell{
        int row;
        int col;
        int time;

        Cell(int row, int col, int time){
            this.row = row;
            this.col = col;
            this.time = time;
        }
    }

    public boolean isValid(int i, int j){
        if(i >= 0 && i < ROW && j >= 0 && j < COL) return true;
        return false;
    }
}
