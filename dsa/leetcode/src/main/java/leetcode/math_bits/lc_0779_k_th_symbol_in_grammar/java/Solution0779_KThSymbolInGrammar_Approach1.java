package leetcode.math_bits.lc_0779_k_th_symbol_in_grammar.java;

// Problem: K-th Symbol in Grammar
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/k-th-symbol-in-grammar/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #779 - K-th Symbol in Grammar (Medium)
 *
 * We build a table of n rows (1-indexed). We start by writing 0 in the 1^st row. Now in every subsequent
 * row, we look at the previous row and replace each occurrence of 0 with 01, and each occurrence of 1 with
 * 10.
 *
 * - For example, for n = 3, the 1^st row is 0, the 2^nd row is 01, and the 3^rd row is 0110.
 *
 * Given two integer n and k, return the k^th (1-indexed) symbol in the n^th row of a table of n rows.
 *
 * Example 1:
 *
 * Input: n = 1, k = 1
 * Output: 0
 * Explanation: row 1: 0
 *
 * Example 2:
 *
 * Input: n = 2, k = 1
 * Output: 0
 * Explanation:
 * row 1: 0
 * row 2: 01
 *
 * Example 3:
 *
 * Input: n = 2, k = 2
 * Output: 1
 * Explanation:
 * row 1: 0
 * row 2: 01
 *
 * Constraints:
 *
 * - 1 <= n <= 30
 *
 * - 1 <= k <= 2^n - 1
 */
public class Solution0779_KThSymbolInGrammar_Approach1 {
    public int depthFirstSearch(int n, int k, int rootVal) {
        if (n == 1) {
            return rootVal;
        }

        int totalNodes = (int) Math.pow(2, n - 1);

        // Target node will be present in the right half sub-tree of the current root node.
        if (k > (totalNodes / 2)) {
            int nextRootVal = (rootVal == 0) ? 1 : 0;
            return depthFirstSearch(n - 1, k - (totalNodes / 2), nextRootVal);
        }
        // Otherwise, the target node is in the left sub-tree of the current root node.
        else {
            int nextRootVal = (rootVal == 0) ? 0 : 1;
            return depthFirstSearch(n - 1, k, nextRootVal);
        }
    }

    public int kthGrammar(int n, int k) {
        return depthFirstSearch(n, k, 0);
    }
}
