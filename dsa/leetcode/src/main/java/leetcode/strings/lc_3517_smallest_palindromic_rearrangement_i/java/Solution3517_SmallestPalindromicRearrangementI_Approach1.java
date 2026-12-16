package leetcode.strings.lc_3517_smallest_palindromic_rearrangement_i.java;

// Problem: Smallest Palindromic Rearrangement I
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/smallest-palindromic-rearrangement-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3517 - Smallest Palindromic Rearrangement I (Medium)
 *
 * You are given a palindromic string s.
 *
 * Return the lexicographically smallest palindromic permutation of s.
 *
 * Example 1:
 *
 * Input: s = "z"
 *
 * Output: "z"
 *
 * Explanation:
 *
 * A string of only one character is already the lexicographically smallest palindrome.
 *
 * Example 2:
 *
 * Input: s = "babab"
 *
 * Output: "abbba"
 *
 * Explanation:
 *
 * Rearranging "babab" -> "abbba" gives the smallest lexicographic palindrome.
 *
 * Example 3:
 *
 * Input: s = "daccad"
 *
 * Output: "acddca"
 *
 * Explanation:
 *
 * Rearranging "daccad" -> "acddca" gives the smallest lexicographic palindrome.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 *
 * - s is guaranteed to be palindromic.
 */
public class Solution3517_SmallestPalindromicRearrangementI_Approach1 {

    public String smallestPalindrome(String s) {
        int len = s.length();
        int partition = len / 2;

        char[] chars = s.toCharArray();
        Arrays.sort(chars, 0, partition);

        for (int i = 0; i < partition; i++) {
            chars[len - 1 - i] = chars[i];
        }

        return new String(chars);
    }
}
