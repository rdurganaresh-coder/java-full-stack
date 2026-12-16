package leetcode.strings.lc_2937_make_three_strings_equal.java;

// Problem: Make Three Strings Equal
// Approach 1/2: Easy | Beats 100% | Java
// Source: https://leetcode.com/problems/make-three-strings-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2937 - Make Three Strings Equal (Easy)
 *
 * You are given three strings: s1, s2, and s3. In one operation you can choose one of these strings and
 * delete its rightmost character. Note that you cannot completely empty a string.
 *
 * Return the minimum number of operations required to make the strings equal. If it is impossible to make
 * them equal, return -1.
 *
 * Example 1:
 *
 * Input: s1 = "abc", s2 = "abb", s3 = "ab"
 *
 * Output: 2
 *
 * Explanation: Deleting the rightmost character from both s1 and s2 will result in three equal strings.
 *
 * Example 2:
 *
 * Input: s1 = "dac", s2 = "bac", s3 = "cac"
 *
 * Output: -1
 *
 * Explanation: Since the first letters of s1 and s2 differ, they cannot be made equal.
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length, s3.length <= 100
 *
 * - s1, s2 and s3 consist only of lowercase English letters.
 */
public class Solution2937_MakeThreeStringsEqual_Approach1 {
    public int findMinimumOperations(String s1, String s2, String s3) {

        int len1 = s1.length();
        int len2 = s2.length();
        int len3 = s3.length();

        int minLen = len3;
        minLen = minLen > len2 ? len2 : minLen;
        minLen = minLen > len1 ? len1 : minLen;

        int i = 0;

        while (i < minLen && s1.charAt(i) == s2.charAt(i) && s1.charAt(i) == s3.charAt(i)) {
            i++;
        }

        if (i == 0) {
            return -1;
        }

        return len1 + len2 + len3 - (i * 3);
    }
}
