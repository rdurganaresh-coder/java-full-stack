package leetcode.strings.lc_1967_number_of_strings_that_appear_as_substrings_in_word.java;

// Problem: Number of Strings That Appear as Substrings in Word
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-strings-that-appear-as-substrings-in-word/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1967 - Number of Strings That Appear as Substrings in Word (Easy)
 *
 * Given an array of strings patterns and a string word, return the number of strings in patterns that exist
 * as a substring in word.
 *
 * A substring is a contiguous sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: patterns = ["a","abc","bc","d"], word = "abc"
 * Output: 3
 * Explanation:
 * - "a" appears as a substring in "abc".
 * - "abc" appears as a substring in "abc".
 * - "bc" appears as a substring in "abc".
 * - "d" does not appear as a substring in "abc".
 * 3 of the strings in patterns appear as a substring in word.
 *
 * Example 2:
 *
 * Input: patterns = ["a","b","c"], word = "aaaaabbbbb"
 * Output: 2
 * Explanation:
 * - "a" appears as a substring in "aaaaabbbbb".
 * - "b" appears as a substring in "aaaaabbbbb".
 * - "c" does not appear as a substring in "aaaaabbbbb".
 * 2 of the strings in patterns appear as a substring in word.
 *
 * Example 3:
 *
 * Input: patterns = ["a","a","a"], word = "ab"
 * Output: 3
 * Explanation: Each of the patterns appears as a substring in word "ab".
 *
 * Constraints:
 *
 * - 1 <= patterns.length <= 100
 *
 * - 1 <= patterns[i].length <= 100
 *
 * - 1 <= word.length <= 100
 *
 * - patterns[i] and word consist of lowercase English letters.
 */
public class Solution1967_NumberOfStringsThatAppearAsSubstringsInWord_Approach1 {

    public int numOfStrings(String[] patterns, String word) {
        int res = 0;
        for (String pattern : patterns) {
            if (check(pattern, word)) {
                res++;
            }
        }
        return res;
    }

    private boolean check(String pattern, String word) {
        int m = pattern.length();
        int n = word.length();
        for (int i = 0; i + m <= n; i++) {
            boolean flag = true;
            for (int j = 0; j < m; j++) {
                if (word.charAt(i + j) != pattern.charAt(j)) {
                    flag = false;
                    break;
                }
            }
            if (flag) {
                return true;
            }
        }
        return false;
    }
}
