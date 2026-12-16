package leetcode.strings.lc_0214_shortest_palindrome.java;

// Problem: Shortest Palindrome
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/shortest-palindrome/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #214 - Shortest Palindrome (Hard)
 *
 * You are given a string s. You can convert s to a palindrome by adding characters in front of it.
 *
 * Return the shortest palindrome you can find by performing this transformation.
 *
 * Example 1:
 *
 * Input: s = "aacecaaa"
 * Output: "aaacecaaa"
 *
 * Example 2:
 *
 * Input: s = "abcd"
 * Output: "dcbabcd"
 *
 * Constraints:
 *
 * - 0 <= s.length <= 5 * 10^4
 *
 * - s consists of lowercase English letters only.
 */
public class Solution0214_ShortestPalindrome_Approach3 {

    public String shortestPalindrome(String s) {
        String reversedString = new StringBuilder(s).reverse().toString();
        String combinedString = s + "#" + reversedString;
        int[] prefixTable = buildPrefixTable(combinedString);

        int palindromeLength = prefixTable[combinedString.length() - 1];
        StringBuilder suffix = new StringBuilder(
            s.substring(palindromeLength)
        ).reverse();
        return suffix.append(s).toString();
    }

    private int[] buildPrefixTable(String s) {
        int[] prefixTable = new int[s.length()];
        int length = 0;
        for (int i = 1; i < s.length(); i++) {
            while (length > 0 && s.charAt(i) != s.charAt(length)) {
                length = prefixTable[length - 1];
            }
            if (s.charAt(i) == s.charAt(length)) {
                length++;
            }
            prefixTable[i] = length;
        }
        return prefixTable;
    }
}
