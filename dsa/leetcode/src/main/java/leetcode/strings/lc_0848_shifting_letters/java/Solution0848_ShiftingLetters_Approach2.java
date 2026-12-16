package leetcode.strings.lc_0848_shifting_letters.java;

// Problem: Shifting Letters
// Approach 2/3: ✅[2-lines Single loop]✅ SUPER SIMPLE CODE🗝️| BEATS 100%⚡🍨(all💯) w EXPLANATION
// Source: https://leetcode.com/problems/shifting-letters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #848 - Shifting Letters (Medium)
 *
 * You are given a string s of lowercase English letters and an integer array shifts of the same length.
 *
 * Call the shift() of a letter, the next letter in the alphabet, (wrapping around so that 'z' becomes 'a').
 *
 * - For example, shift('a') = 'b', shift('t') = 'u', and shift('z') = 'a'.
 *
 * Now for each shifts[i] = x, we want to shift the first i + 1 letters of s, x times.
 *
 * Return the final string after all such shifts to s are applied.
 *
 * Example 1:
 *
 * Input: s = "abc", shifts = [3,5,9]
 * Output: "rpl"
 * Explanation: We start with "abc".
 * After shifting the first 1 letters of s by 3, we have "dbc".
 * After shifting the first 2 letters of s by 5, we have "igc".
 * After shifting the first 3 letters of s by 9, we have "rpl", the answer.
 *
 * Example 2:
 *
 * Input: s = "aaa", shifts = [1,2,3]
 * Output: "gfd"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 *
 * - shifts.length == s.length
 *
 * - 0 <= shifts[i] <= 10^9
 */
public class Solution0848_ShiftingLetters_Approach2 {
    public String shiftingLetters(String s, int[] shifts) {
        long maxi = 0;
        char[] chars = s.toCharArray();
        for (int i = shifts.length - 1; i >= 0; i--) {
            maxi += shifts[i];
            chars[i] = (char) ('a' + (chars[i] - 'a' + maxi) % 26);
        }
        return new String(chars);
    }
}
