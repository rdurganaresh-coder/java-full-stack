package leetcode.dp.lc_1147_longest_chunked_palindrome_decomposition.java;

// Problem: Longest Chunked Palindrome Decomposition
// Approach 1/2: Most Easiest Approach Without DP and Rolling Hash , Works 100 % 
// Source: https://leetcode.com/problems/longest-chunked-palindrome-decomposition/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1147 - Longest Chunked Palindrome Decomposition (Hard)
 *
 * You are given a string text. You should split it to k substrings (subtext_1, subtext_2, ..., subtext_k)
 * such that:
 *
 * - subtext_i is a non-empty string.
 *
 * - The concatenation of all the substrings is equal to text (i.e., subtext_1 + subtext_2 + ... + subtext_k
 * == text).
 *
 * - subtext_i == subtext_k - i + 1 for all valid values of i (i.e., 1 <= i <= k).
 *
 * Return the largest possible value of k.
 *
 * Example 1:
 *
 * Input: text = "ghiabcdefhelloadamhelloabcdefghi"
 * Output: 7
 * Explanation: We can split the string on "(ghi)(abcdef)(hello)(adam)(hello)(abcdef)(ghi)".
 *
 * Example 2:
 *
 * Input: text = "merchant"
 * Output: 1
 * Explanation: We can split the string on "(merchant)".
 *
 * Example 3:
 *
 * Input: text = "antaprezatepzapreanta"
 * Output: 11
 * Explanation: We can split the string on "(a)(nt)(a)(pre)(za)(tep)(za)(pre)(a)(nt)(a)".
 *
 * Constraints:
 *
 * - 1 <= text.length <= 1000
 *
 * - text consists only of lowercase English characters.
 */
public class Solution1147_LongestChunkedPalindromeDecomposition_Approach1 {
    public int longestDecomposition(String text) {
        int n = text.length();
        int k = 0, totalLength = 0;
        int str1Start = 0, str1End = 0;
        int str2Start = n-1, str2End = n;
        while (str1End < str2Start) {
            if (text.substring(str1Start, str1End + 1).equals(text.substring(str2Start, str2End))) {
                totalLength += (str2End - str2Start) * 2; 
                k++;
                str1Start = str1End + 1; 
                str2End = str2Start; 
            }
            str1End++;
            str2Start--;
        }
        if (totalLength < n) return (k * 2) + 1;
        return k * 2;
    }
}
