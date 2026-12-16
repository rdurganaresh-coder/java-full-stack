package leetcode.binary_search.lc_0668_kth_smallest_number_in_multiplication_table.java;

// Problem: Kth Smallest Number in Multiplication Table
// Approach 3/3: Official Editorial #3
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
public class Solution0668_KthSmallestNumberInMultiplicationTable_Approach3 {
    public boolean enough(int x, int m, int n, int k) {
        int count = 0;
        for (int i = 1; i <= m; i++) {
            count += Math.min(x / i, n);
        }
        return count >= k;
    }

    public int findKthNumber(int m, int n, int k) {
        int lo = 1, hi = m * n;
        while (lo < hi) {
            int mi = lo + (hi - lo) / 2;
            if (!enough(mi, m, n, k)) lo = mi + 1;
            else hi = mi;
        }
        return lo;
    }
}
