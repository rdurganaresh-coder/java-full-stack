package leetcode.strings.lc_1328_break_a_palindrome.java;

// Problem: Break a Palindrome
// Approach 1/1: Break a Palindrome | Animation + Visualization | Easy Greedy Solution
// Source: https://leetcode.com/problems/break-a-palindrome/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1328 - Break a Palindrome (Medium)
 *
 * Given a palindromic string of lowercase English letters palindrome, replace exactly one character with
 * any lowercase English letter so that the resulting string is not a palindrome and that it is the
 * lexicographically smallest one possible.
 *
 * Return the resulting string. If there is no way to replace a character to make it not a palindrome,
 * return an empty string.
 *
 * A string a is lexicographically smaller than a string b (of the same length) if in the first position
 * where a and b differ, a has a character strictly smaller than the corresponding character in b. For
 * example, "abcc" is lexicographically smaller than "abcd" because the first position they differ is at the
 * fourth character, and 'c' is smaller than 'd'.
 *
 * Example 1:
 *
 * Input: palindrome = "abccba"
 * Output: "aaccba"
 * Explanation: There are many ways to make "abccba" not a palindrome, such as "zbccba", "aaccba", and "abacba".
 * Of all the ways, "aaccba" is the lexicographically smallest.
 *
 * Example 2:
 *
 * Input: palindrome = "a"
 * Output: ""
 * Explanation: There is no way to replace a single character to make "a" not a palindrome, so return an
 * empty string.
 *
 * Constraints:
 *
 * - 1 <= palindrome.length <= 1000
 *
 * - palindrome consists of only lowercase English letters.
 */
public class Solution1328_BreakAPalindrome {
    public String breakPalindrome(String str) {

        if (str.length() == 1) {
            return "";
        }

        char[] arr = str.toCharArray();

        for (int i = 0; i < arr.length / 2; i++) {

            if (arr[i] != 'a') {
                arr[i] = 'a';
                return new String(arr);
            }
        }

        arr[arr.length - 1] = 'b';

        return new String(arr);
    }
}
