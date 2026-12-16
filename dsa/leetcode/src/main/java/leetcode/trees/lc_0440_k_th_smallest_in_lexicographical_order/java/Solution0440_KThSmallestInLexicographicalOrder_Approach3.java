package leetcode.trees.lc_0440_k_th_smallest_in_lexicographical_order.java;

// Problem: K-th Smallest in Lexicographical Order
// Approach 3/3: CPP / JAVA / PYTHON ||🫅TRIE ||👍100% BEATS ||😊EASY TO UNDERSTAND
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
public class Solution0440_KThSmallestInLexicographicalOrder_Approach3 {
    public int findKthNumber(int n, int k) {
        long curr = 1;
        k -= 1; // we already include 1 in our result

        while (k > 0) {
            long count = getCount(curr, n);
            if (count <= k) {
                // skip current prefix subtree
                curr++;
                k -= count;
            } else {
                // go deeper in the tree
                curr *= 10;
                k -= 1;
            }
        }
        return (int) curr;
    }

    private long getCount(long prefix, long n) {
        long count = 0;
        long current = prefix;
        long next = prefix + 1;

        while (current <= n) {
            count += Math.min(n + 1, next) - current;
            current *= 10;
            next *= 10;
        }
        return count;
    }
}
