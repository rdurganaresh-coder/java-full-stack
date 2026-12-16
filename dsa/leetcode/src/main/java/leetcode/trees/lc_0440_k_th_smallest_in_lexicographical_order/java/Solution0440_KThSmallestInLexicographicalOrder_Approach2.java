package leetcode.trees.lc_0440_k_th_smallest_in_lexicographical_order.java;

// Problem: K-th Smallest in Lexicographical Order
// Approach 2/3: 100% beat ||🔍Count children ✂️skip branches 🚀| O((log n)²) | Well explained using sparse tree🌲✨
// Source: https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #440 - K-th Smallest in Lexicographical Order (Hard)
 *
 * Given two integers n and k, return the k^th lexicographically smallest integer in the range [1, n].
 *
 * Example 1:
 *
 * Input: n = 13, k = 2
 * Output: 10
 * Explanation: The lexicographical order is [1, 10, 11, 12, 13, 2, 3, 4, 5, 6, 7, 8, 9], so the second
 * smallest number is 10.
 *
 * Example 2:
 *
 * Input: n = 1, k = 1
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= k <= n <= 10^9
 */
public class Solution0440_KThSmallestInLexicographicalOrder_Approach2 {
    // Entry point
    static public int findKthNumber(int n, int K) {
        long k = K;                    // Use long to avoid overflow
        return solve(0, n, k);        // Start DFS from prefix 0
    }
    
    // Recursive solver
    static int solve(long current, long n, long k) {
        if (k == 0)
            return (int)(current / 10); // Found the kᵗʰ number
    
        // Try each next digit under this prefix
        for (long i = Math.max(current, 1); i < current + 10; i++) {
            long count = numOfChildren(i, i + 1, n);
            if (count >= k) {
                // Descend: consume node i => k-1
                return solve(i * 10, n, k - 1);
            }
            // Skip entire subtree of i
            k -= count;
        }
        return -1;  // Guard, never reached
    }
    
    // Count how many numbers start with prefixes in [curr, next)
    static long numOfChildren(long curr, long next, long n) {
        if (next > n) {
            if (curr > n) return 0;
            // Partial block: [curr … n]
            return n - curr + 1;
        }
        // Full block at this level + deeper blocks
        return (next - curr)
             + numOfChildren(curr * 10, next * 10, n);
    }
}
