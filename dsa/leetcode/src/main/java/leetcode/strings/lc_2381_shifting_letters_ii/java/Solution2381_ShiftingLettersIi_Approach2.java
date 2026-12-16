package leetcode.strings.lc_2381_shifting_letters_ii.java;

// Problem: Shifting Letters II
// Approach 2/3: Optimised Prefix Sum Detailed Expiation Beats 100%
// Source: https://leetcode.com/problems/shifting-letters-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2381 - Shifting Letters II (Medium)
 *
 * You are given a string s of lowercase English letters and a 2D integer array shifts where shifts[i] =
 * [start_i, end_i, direction_i]. For every i, shift the characters in s from the index start_i to the index
 * end_i (inclusive) forward if direction_i = 1, or shift the characters backward if direction_i = 0.
 *
 * Shifting a character forward means replacing it with the next letter in the alphabet (wrapping around so
 * that 'z' becomes 'a'). Similarly, shifting a character backward means replacing it with the previous
 * letter in the alphabet (wrapping around so that 'a' becomes 'z').
 *
 * Return the final string after all such shifts to s are applied.
 *
 * Example 1:
 *
 * Input: s = "abc", shifts = [[0,1,0],[1,2,1],[0,2,1]]
 * Output: "ace"
 * Explanation: Firstly, shift the characters from index 0 to index 1 backward. Now s = "zac".
 * Secondly, shift the characters from index 1 to index 2 forward. Now s = "zbd".
 * Finally, shift the characters from index 0 to index 2 forward. Now s = "ace".
 *
 * Example 2:
 *
 * Input: s = "dztz", shifts = [[0,0,0],[1,1,1]]
 * Output: "catz"
 * Explanation: Firstly, shift the characters from index 0 to index 0 backward. Now s = "cztz".
 * Finally, shift the characters from index 1 to index 1 forward. Now s = "catz".
 *
 * Constraints:
 *
 * - 1 <= s.length, shifts.length <= 5 * 10^4
 *
 * - shifts[i].length == 3
 *
 * - 0 <= start_i <= end_i < s.length
 *
 * - 0 <= direction_i <= 1
 *
 * - s consists of lowercase English letters.
 */
public class Solution2381_ShiftingLettersIi_Approach2 {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] shift = new int[n + 1];

        for (int[] shiftOp : shifts) {
            int start = shiftOp[0], end = shiftOp[1], direction = shiftOp[2];
            shift[start] += (direction == 1 ? 1 : -1);
            if (end + 1 < n) shift[end + 1] -= (direction == 1 ? 1 : -1);
        }

        int currentShift = 0;
        for (int i = 0; i < n; ++i) {
            currentShift += shift[i];
            shift[i] = currentShift;
        }

        StringBuilder result = new StringBuilder(s);
        for (int i = 0; i < n; ++i) {
            int netShift = (shift[i] % 26 + 26) % 26;
            result.setCharAt(i, (char) ('a' + (s.charAt(i) - 'a' + netShift) % 26));
        }

        return result.toString();
    }
}
