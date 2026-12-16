package leetcode.strings.lc_1790_check_if_one_string_swap_can_make_strings_equal.java;

// Problem: Check if One String Swap Can Make Strings Equal
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/check-if-one-string-swap-can-make-strings-equal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1790 - Check if One String Swap Can Make Strings Equal (Easy)
 *
 * You are given two strings s1 and s2 of equal length. A string swap is an operation where you choose two
 * indices in a string (not necessarily different) and swap the characters at these indices.
 *
 * Return true if it is possible to make both strings equal by performing at most one string swap on exactly
 * one of the strings. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: s1 = "bank", s2 = "kanb"
 * Output: true
 * Explanation: For example, swap the first character with the last character of s2 to make "bank".
 *
 * Example 2:
 *
 * Input: s1 = "attack", s2 = "defend"
 * Output: false
 * Explanation: It is impossible to make them equal with one string swap.
 *
 * Example 3:
 *
 * Input: s1 = "kelb", s2 = "kelb"
 * Output: true
 * Explanation: The two strings are already equal, so no string swap operation is required.
 *
 * Constraints:
 *
 * - 1 <= s1.length, s2.length <= 100
 *
 * - s1.length == s2.length
 *
 * - s1 and s2 consist of only lowercase English letters.
 */
public class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach2 {

    public boolean areAlmostEqual(String s1, String s2) {
        int firstIndexDiff = 0;
        int secondIndexDiff = 0;
        int numDiffs = 0;
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                numDiffs++;
                // numDiffs is more than 2, one string swap will not make two strings equal
                if (numDiffs > 2) return false;
                else if (numDiffs == 1) {
                    // store the index of first difference
                    firstIndexDiff = i;
                } else {
                    // store the index of second difference
                    secondIndexDiff = i;
                }
            }
        }
        // check if swap is possible
        return (
            s1.charAt(firstIndexDiff) == s2.charAt(secondIndexDiff) &&
            s1.charAt(secondIndexDiff) == s2.charAt(firstIndexDiff)
        );
    }
}
