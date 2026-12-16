package leetcode.binary_search.lc_1901_find_a_peak_element_ii.java;

// Problem: Find a Peak Element II
// Approach 2/3: Binary Search on Columns || O(M log N)  ✅
// Source: https://leetcode.com/problems/find-a-peak-element-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1901 - Find a Peak Element II (Medium)
 *
 * A peak element in a 2D grid is an element that is strictly greater than all of its adjacent neighbors to
 * the left, right, top, and bottom.
 *
 * Given a 0-indexed m x n matrix mat where no two adjacent cells are equal, find any peak element mat[i][j]
 * and return the length 2 array [i,j].
 *
 * You may assume that the entire matrix is surrounded by an outer perimeter with the value -1 in each cell.
 *
 * You must write an algorithm that runs in O(m log(n)) or O(n log(m)) time.
 *
 * Example 1:
 *
 * Input: mat = [[1,4],[3,2]]
 * Output: [0,1]
 * Explanation: Both 3 and 4 are peak elements so [1,0] and [0,1] are both acceptable answers.
 *
 * Example 2:
 *
 * Input: mat = [[10,20,15],[21,30,14],[7,16,32]]
 * Output: [1,1]
 * Explanation: Both 30 and 32 are peak elements so [1,1] and [2,2] are both acceptable answers.
 *
 * Constraints:
 *
 * - m == mat.length
 *
 * - n == mat[i].length
 *
 * - 1 <= m, n <= 500
 *
 * - 1 <= mat[i][j] <= 10^5
 *
 * - No two adjacent cells are equal.
 */
public class Solution1901_FindAPeakElementIi_Approach2 {
    public int[] findPeakGrid(int[][] mat) {
        int n = mat.length;
        int m = mat[0].length;
        
        int startCol = 0;
        int endCol = m - 1;

        while (startCol <= endCol) {
            int midCol = startCol + (endCol - startCol) / 2;
            
            // 1. Find the row with the maximum element in the current midCol
            int maxRow = 0;
            for (int i = 0; i < n; i++) {
                if (mat[i][midCol] > mat[maxRow][midCol]) {
                    maxRow = i;
                }
            }
            
            // 2. Compare with Left and Right neighbors
            // Check Left Neighbor
            boolean isLeftBig = midCol > 0 && mat[maxRow][midCol - 1] > mat[maxRow][midCol];
            // Check Right Neighbor
            boolean isRightBig = midCol < m - 1 && mat[maxRow][midCol + 1] > mat[maxRow][midCol];

            if (isLeftBig) {
                // Peak must be on the left side
                endCol = midCol - 1;
            } else if (isRightBig) {
                // Peak must be on the right side
                startCol = midCol + 1;
            } else {
                // Determine if it is a peak:
                // It is already max in its column (so > top and bottom).
                // We checked left and right, and neither is bigger.
                return new int[]{maxRow, midCol};
            }
        }
        
        return new int[]{-1, -1};
    }
}
