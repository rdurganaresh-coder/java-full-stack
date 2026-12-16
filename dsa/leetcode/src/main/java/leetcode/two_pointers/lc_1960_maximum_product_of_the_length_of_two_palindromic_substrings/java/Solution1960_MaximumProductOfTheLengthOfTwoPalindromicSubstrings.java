package leetcode.two_pointers.lc_1960_maximum_product_of_the_length_of_two_palindromic_substrings.java;

// Problem: Maximum Product of the Length of Two Palindromic Substrings
// Approach 1/1: O(n) New Algorihtm LHE
// Source: https://leetcode.com/problems/maximum-product-of-the-length-of-two-palindromic-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1960 - Maximum Product of the Length of Two Palindromic Substrings (Hard)
 *
 * You are given a 0-indexed string s and are tasked with finding two non-intersecting palindromic
 * substrings of odd length such that the product of their lengths is maximized.
 *
 * More formally, you want to choose four integers i, j, k, l such that 0 <= i <= j < k <= l < s.length and
 * both the substrings s[i...j] and s[k...l] are palindromes and have odd lengths. s[i...j] denotes a
 * substring from index i to index j inclusive.
 *
 * Return the maximum possible product of the lengths of the two non-intersecting palindromic substrings.
 *
 * A palindrome is a string that is the same forward and backward. A substring is a contiguous sequence of
 * characters in a string.
 *
 * Example 1:
 *
 * Input: s = "ababbb"
 * Output: 9
 * Explanation: Substrings "aba" and "bbb" are palindromes with odd length. product = 3 * 3 = 9.
 *
 * Example 2:
 *
 * Input: s = "zaaaxbbby"
 * Output: 9
 * Explanation: Substrings "aaa" and "bbb" are palindromes with odd length. product = 3 * 3 = 9.
 *
 * Constraints:
 *
 * - 2 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 */
public class Solution1960_MaximumProductOfTheLengthOfTwoPalindromicSubstrings {
    private static final long P = 131, MOD = 1_000_000_007L;

    public long maxProduct(String s) {
        int n = s.length();
        long[] pows = new long[n + 1], pref = new long[n + 1], suff = new long[n + 1];
        pows[0] = 1;
        
        // Step 1: Precompute powers and rolling hashes
        for (int i = 0; i < n; i++) {
            pows[i + 1] = (pows[i] * P) % MOD;
            pref[i + 1] = (pref[i] * P + s.charAt(i)) % MOD;
            suff[i + 1] = (suff[i] * P + s.charAt(n - 1 - i)) % MOD;
        }

        // Step 2: Forward LHE - Max odd palindrome ending at or before i
        int[] left = new int[n];
        for (int i = 0, maxL = 1; i < n; i++) {
            int len = maxL + 2, start = i - len + 1;
            if (start >= 0 && isPal(start, i, pref, suff, pows, n)) {
                maxL = len;
            }
            left[i] = maxL;
        }
        
        // Step 3: Backward LHE - Max odd palindrome starting at or after i
        int[] right = new int[n];
        for (int i = n - 1, maxR = 1; i >= 0; i--) {
            int len = maxR + 2, end = i + len - 1;
            if (end < n && isPal(i, end, pref, suff, pows, n)) {
                maxR = len;
            }
            right[i] = maxR;
        }
        
        // Step 4: Maximize product of two non-intersecting substrings
        long maxProd = 0;
        for (int i = 1; i < n; i++) {
            maxProd = Math.max(maxProd, (long) left[i - 1] * right[i]);
        }

        return maxProd;
    }
    
    // Constant time palindrome verification
    private boolean isPal(int L, int R, long[] pref, long[] suff, long[] pows, int n) {
        long h1 = (pref[R + 1] - pref[L] * pows[R - L + 1] % MOD + MOD) % MOD;
        int mirrorL = n - 1 - R, mirrorR = n - 1 - L;
        long h2 = (suff[mirrorR + 1] - suff[mirrorL] * pows[mirrorR - mirrorL + 1] % MOD + MOD) % MOD;
        
        return h1 == h2;
    }
}
