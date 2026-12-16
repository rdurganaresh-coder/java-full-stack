package leetcode.strings.lc_0796_rotate_string.java;

// Problem: Rotate String
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/rotate-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #796 - Rotate String (Easy)
 *
 * Given two strings s and goal, return true if and only if s can become goal after some number of shifts on s.
 *
 * A shift on s consists of moving the leftmost character of s to the rightmost position.
 *
 * - For example, if s = "abcde", then it will be "bcdea" after one shift.
 *
 * Example 1:
 *
 * Input: s = "abcde", goal = "cdeab"
 *
 * Output: true
 *
 * Explanation:
 *
 * Rotating s to the left by 2 positions moves "ab" to the end, resulting in "cdeab", which is equal to goal.
 *
 * Example 2:
 *
 * Input: s = "abcde", goal = "abced"
 *
 * Output: false
 *
 * Explanation:
 *
 * No sequence of rotations of s can produce "abced". The characters appear in a different relative order,
 * so goal is not a rotation of s.
 *
 * Constraints:
 *
 * - 1 <= s.length, goal.length <= 100
 *
 * - s and goal consist of lowercase English letters.
 */
public class Solution0796_RotateString_Approach2 {

    public boolean rotateString(String s, String goal) {
        // Check if the lengths are different
        if (s.length() != goal.length()) return false;

        // Create a new string by concatenating 's' with itself
        String doubledString = s + s;

        // Use contains to search for 'goal' in 'doubledString'
        // If contains return true, 'goal' is a substring
        return doubledString.contains(goal);
    }
}
