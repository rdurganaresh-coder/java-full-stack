package leetcode.dp.lc_1659_maximize_grid_happiness.java;

// Problem: Maximize Grid Happiness
// Approach 3/3: Easy Java Code Solution
// Source: https://leetcode.com/problems/maximize-grid-happiness/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1659 - Maximize Grid Happiness (Hard)
 *
 * You are given four integers, m, n, introvertsCount, and extrovertsCount. You have an m x n grid, and
 * there are two types of people: introverts and extroverts. There are introvertsCount introverts and
 * extrovertsCount extroverts.
 *
 * You should decide how many people you want to live in the grid and assign each of them one grid cell.
 * Note that you do not have to have all the people living in the grid.
 *
 * The happiness of each person is calculated as follows:
 *
 * - Introverts start with 120 happiness and lose 30 happiness for each neighbor (introvert or extrovert).
 *
 * - Extroverts start with 40 happiness and gain 20 happiness for each neighbor (introvert or extrovert).
 *
 * Neighbors live in the directly adjacent cells north, east, south, and west of a person's cell.
 *
 * The grid happiness is the sum of each person's happiness. Return the maximum possible grid happiness.
 *
 * Example 1:
 *
 * Input: m = 2, n = 3, introvertsCount = 1, extrovertsCount = 2
 * Output: 240
 * Explanation: Assume the grid is 1-indexed with coordinates (row, column).
 * We can put the introvert in cell (1,1) and put the extroverts in cells (1,3) and (2,3).
 * - Introvert at (1,1) happiness: 120 (starting happiness) - (0 * 30) (0 neighbors) = 120
 * - Extrovert at (1,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
 * - Extrovert at (2,3) happiness: 40 (starting happiness) + (1 * 20) (1 neighbor) = 60
 * The grid happiness is 120 + 60 + 60 = 240.
 * The above figure shows the grid in this example with each person's happiness. The introvert stays in the
 * light green cell while the extroverts live on the light purple cells.
 *
 * Example 2:
 *
 * Input: m = 3, n = 1, introvertsCount = 2, extrovertsCount = 1
 * Output: 260
 * Explanation: Place the two introverts in (1,1) and (3,1) and the extrovert at (2,1).
 * - Introvert at (1,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
 * - Extrovert at (2,1) happiness: 40 (starting happiness) + (2 * 20) (2 neighbors) = 80
 * - Introvert at (3,1) happiness: 120 (starting happiness) - (1 * 30) (1 neighbor) = 90
 * The grid happiness is 90 + 80 + 90 = 260.
 *
 * Example 3:
 *
 * Input: m = 2, n = 2, introvertsCount = 4, extrovertsCount = 0
 * Output: 240
 *
 * Constraints:
 *
 * - 1 <= m, n <= 5
 *
 * - 0 <= introvertsCount, extrovertsCount <= min(m * n, 6)
 */
public class Solution1659_MaximizeGridHappiness_Approach3 {
    public int getMaxGridHappiness(int m, int n, int introvertsCount, int extrovertsCount) {
        // introvert = -1, extrovert = 1
        return dfs(m, n, 0, introvertsCount, extrovertsCount, 0, 0, new Integer[m+1][introvertsCount+1][extrovertsCount+1][(1 << (n+1))][(1 << (n+1))]);
    }
    public int dfs(int m, int n, int row, int in_count, int ex_count, int prev_in_pos, int prev_ex_pos, Integer[][][][][] dp) {
        if(dp[row][in_count][ex_count][prev_in_pos][prev_ex_pos] != null)
            return dp[row][in_count][ex_count][prev_in_pos][prev_ex_pos];
        if((in_count == 0 && ex_count == 0) || (row == m)) 
            return 0;
        List<int[]> possible_permutations = new ArrayList<int[]>();  // get all possible ways to fill a row**** with given number of introverts & extroverts
        int[] aux = new int[n];
        getPermutations(in_count, ex_count, aux, 0, possible_permutations, n);
        
        int ans = 0;
        for(int[] possible : possible_permutations) {
            int curr_in_count = in_count, curr_ex_count = ex_count;
            int curr_in_pos = 0, curr_ex_pos = 0;
            for(int i = 0; i < n; i++) {
                if(possible[i] == 0)
                    continue;
                if(possible[i] == -1) {
                    curr_in_count--;
                    curr_in_pos |= (1 << i);
                }
                else {
                    curr_ex_count--;
                    curr_ex_pos |= (1 << i);
                }
            }
            int curr_row_val = calculate(possible, prev_in_pos, prev_ex_pos, n);            
            int rest_rows_val = dfs(m, n, row+1, curr_in_count, curr_ex_count, curr_in_pos, curr_ex_pos, dp);
            ans = Math.max(ans, curr_row_val + rest_rows_val);
        }
        return dp[row][in_count][ex_count][prev_in_pos][prev_ex_pos] = ans;
    }
    // for each row, find happiness (keeping in account : left, right and upper neighors, for people in this row) and
    //                              (keeping in account : lower neighbors for people in previous row)
    public int calculate(int[] currRow, int prev_in_pos, int prev_ex_pos, int columns) {
         int res = 0;
         // vertical neighbors
         for(int i = 0; i < columns; i++) {
             if(currRow[i] == 0)                                continue;
             if(currRow[i] == 1) {
                 res += 40;
                 if( (prev_in_pos & (1 << i)) != 0)             res += (20 - 30);       // -30 : because previous upper neighbor is introvert
                 else if( (prev_ex_pos & (1 << i)) != 0 )       res += (20 + 20);
             }
             else {
                 res += 120;
                 if( (prev_in_pos & (1 << i)) != 0)             res += (-30 - 30);
                 else if( (prev_ex_pos & (1 << i)) != 0 )       res += (-30 + 20);
             }
         }
         // horizontal neighbors
         for(int i = 0; i < columns; i++) {
             if(currRow[i] == 0)                                continue;
             if(currRow[i] == -1) {
                 if(i-1 >= 0 && currRow[i-1] != 0)              res += (-30);
                 if(i+1 < columns && currRow[i+1] != 0)         res += (-30);
             }
             else {
                 if(i-1 >= 0 && currRow[i-1] != 0)              res += (20);
                 if(i+1 < columns && currRow[i+1] != 0)         res += (20);
             }
         }
         return res;
    }
    public void getPermutations(int in_count, int ex_count, int[] curr, int index, List<int[]> possible_permutations, int len) {
        if((in_count == 0 && ex_count == 0) || index == len) {
            int[] arr = new int[len];
            for(int i = 0; i < len; i++)
                arr[i] = curr[i];
            possible_permutations.add(arr);
            return;
        }
        if(in_count > 0) {
            curr[index] = -1;
            getPermutations(in_count-1, ex_count, curr, index+1, possible_permutations, len);
            curr[index] = 0;
        }
        if(ex_count > 0) {
            curr[index] = 1;
            getPermutations(in_count, ex_count-1, curr, index+1, possible_permutations, len);
            curr[index] = 0;
        }
        getPermutations(in_count, ex_count, curr, index+1, possible_permutations, len);
    }
}
