package leetcode.dp.lc_0119_pascal_s_triangle_ii.java;

// Problem: Pascal's Triangle II
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/pascals-triangle-ii/

import java.util.*;

//Approach 1 using recursion

/**
 * [PROBLEM STATEMENT]
 * #119 - Pascal's Triangle II (Easy)
 *
 * Given an integer rowIndex, return the rowIndex^th (0-indexed) row of the Pascal's triangle.
 *
 * In Pascal's triangle, each number is the sum of the two numbers directly above it as shown:
 *
 * Example 1:
 *
 * Input: rowIndex = 3
 * Output: [1,3,3,1]
 *
 * Example 2:
 *
 * Input: rowIndex = 0
 * Output: [1]
 *
 * Example 3:
 *
 * Input: rowIndex = 1
 * Output: [1,1]
 *
 * Constraints:
 *
 * - 0 <= rowIndex <= 33
 *
 * Follow up: Could you optimize your algorithm to use only O(rowIndex) extra space?
 */
public class Solution0119_PascalSTriangleIi_Approach2 {

    public List<Integer> getRow(int rowIndex) {
        List<Integer> ans = new ArrayList<>();
        int[][] dp = new int[rowIndex + 1][rowIndex + 1];
        for (int i = 0; i <= rowIndex; i++) {
            ans.add(value(rowIndex, i, dp));
        }
        return ans;
    }

    public int value(int row, int col, int[][] dp) {
        if (row == 0 || col == 0 || col == row) return 1;
        if (dp[row][col] != 0) return dp[row][col];
        dp[row][col] = value(row - 1, col - 1, dp) + value(row - 1, col, dp);
        return dp[row][col];
    }

    /** Iterative approach to solving the problem - follows Neetcode's solution in Python
     *  O(n) time complexity
     * */
    public List<Integer> getRow(int rowIndex) {
        List<Integer> res = new ArrayList<>(rowIndex + 1);
        for (int i = 0; i < rowIndex + 1; i++) {
            res.add(1);
        }

        for (int i = 2; i < rowIndex + 1; i++) {
            for (int j = i - 1; j > 0; j--) {
                res.set(j, res.get(j) + res.get(j - 1));
            }
        }
        return res;
    }


}
//todo: add bottom up approach
