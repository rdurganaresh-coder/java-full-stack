package leetcode.binary_search.lc_0668_kth_smallest_number_in_multiplication_table.java;

// Problem: Kth Smallest Number in Multiplication Table
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #668 - Kth Smallest Number in Multiplication Table (Hard)
 *
 * Nearly everyone has used the Multiplication Table. The multiplication table of size m x n is an integer
 * matrix mat where mat[i][j] == i * j (1-indexed).
 *
 * Given three integers m, n, and k, return the k^th smallest element in the m x n multiplication table.
 *
 * Example 1:
 *
 * Input: m = 3, n = 3, k = 5
 * Output: 3
 * Explanation: The 5^th smallest number is 3.
 *
 * Example 2:
 *
 * Input: m = 2, n = 3, k = 6
 * Output: 6
 * Explanation: The 6^th smallest number is 6.
 *
 * Constraints:
 *
 * - 1 <= m, n <= 3 * 10^4
 *
 * - 1 <= k <= m * n
 */
public class Solution0668_KthSmallestNumberInMultiplicationTable_Approach1 {
    public int findKthNumber(int m, int n, int k) {
        int[] table = new int[m*n];
        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                table[(i - 1) * n + j - 1] = i * j;
            }
        }
        Arrays.sort(table);
        return table[k-1];
    }
}
