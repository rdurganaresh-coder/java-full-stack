package leetcode.strings.lc_0214_shortest_palindrome.java;

// Problem: Shortest Palindrome
// Approach 1/3: Official Editorial #1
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
public class Solution0214_ShortestPalindrome_Approach1 {

    public String shortestPalindrome(String s) {
        int length = s.length();
        String reversedString = new StringBuilder(s).reverse().toString();

        // Iterate through the string to find the longest palindromic prefix
        for (int i = 0; i < length; i++) {
            if (
                s.substring(0, length - i).equals(reversedString.substring(i))
            ) {
                return new StringBuilder(reversedString.substring(0, i))
                    .append(s)
                    .toString();
            }
        }
        return "";
    }
}
