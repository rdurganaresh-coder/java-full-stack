package leetcode.matrix.lc_2352_equal_row_and_column_pairs.java;

// Problem: Equal Row and Column Pairs
// Approach 2/2: ✅100.00% | Easy Solution | With Explanation🔥
// Source: https://leetcode.com/problems/equal-row-and-column-pairs/

import java.util.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;

/**
 * [PROBLEM STATEMENT]
 * #2352 - Equal Row and Column Pairs (Medium)
 *
 * Given a 0-indexed n x n integer matrix grid, return the number of pairs (r_i, c_j) such that row r_i and
 * column c_j are equal.
 *
 * A row and column pair is considered equal if they contain the same elements in the same order (i.e., an
 * equal array).
 *
 * Example 1:
 *
 * Input: grid = [[3,2,1],[1,7,6],[2,7,7]]
 * Output: 1
 * Explanation: There is 1 equal row and column pair:
 * - (Row 2, Column 1): [2,7,7]
 *
 * Example 2:
 *
 * Input: grid = [[3,1,2,2],[1,4,4,5],[2,4,2,2],[2,4,2,2]]
 * Output: 3
 * Explanation: There are 3 equal row and column pairs:
 * - (Row 0, Column 0): [3,1,2,2]
 * - (Row 2, Column 2): [2,4,2,2]
 * - (Row 3, Column 2): [2,4,2,2]
 *
 * Constraints:
 *
 * - n == grid.length == grid[i].length
 *
 * - 1 <= n <= 200
 *
 * - 1 <= grid[i][j] <= 10^5
 */
public class Solution2352_EqualRowAndColumnPairs_Approach2 {
    public int equalPairs(int[][] grid) {
        int n = grid.length;
        Map<String, Integer> rowCounts = new HashMap<>();

        // Store frequency of each row by converting it to a string
        for (int i = 0; i < n; i++) {
            String rowString = Arrays.toString(grid[i]);
            rowCounts.put(rowString, rowCounts.getOrDefault(rowString, 0) + 1);
        }

        int equalPairsCount = 0;
        // Check each column
        for (int j = 0; j < n; j++) {
            int[] colArray = new int[n];
            for (int i = 0; i < n; i++) {
                colArray[i] = grid[i][j];
            }
            String colString = Arrays.toString(colArray);
            if (rowCounts.containsKey(colString)) {
                equalPairsCount += rowCounts.get(colString);
            }
        }
        return equalPairsCount;
    }
}
