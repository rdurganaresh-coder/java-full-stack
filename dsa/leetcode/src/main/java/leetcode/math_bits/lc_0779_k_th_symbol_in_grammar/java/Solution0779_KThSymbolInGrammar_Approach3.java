package leetcode.math_bits.lc_0779_k_th_symbol_in_grammar.java;

// Problem: K-th Symbol in Grammar
// Approach 3/3: Official Editorial #3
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
public class Solution0779_KThSymbolInGrammar_Approach3 {
    public int kthGrammar(int n, int k) {
        if (n == 1) {
            return 0;
        }

        // We assume the symbol at the target position is '1'.
        int symbol = 1;

        for (int currRow = n; currRow > 1; --currRow) {
            int totalElements = (int) Math.pow(2, (currRow - 1));
            int halfElements = totalElements / 2;

            // If 'k' lies in the right half symbol, then we flip over to the respective left half symbol.
            if (k > halfElements) {
                // Flip the symbol.
                symbol = 1 - symbol;
                // Change the position after flipping.
                k -= halfElements;
            }
        }

        // We reached the 1st row; if the symbol is not '0', we started with the wrong symbol.
        if (symbol != 0) {
            // Thus, the start symbol was '0', not '1'.
            return 0;
        }

        // The start symbol was indeed what we started with, a '1'.
        return 1;
    }
}
