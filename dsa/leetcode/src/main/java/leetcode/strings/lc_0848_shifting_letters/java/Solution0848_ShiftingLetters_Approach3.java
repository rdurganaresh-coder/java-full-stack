package leetcode.strings.lc_0848_shifting_letters.java;

// Problem: Shifting Letters
// Approach 3/3: Beats 98.71%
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
public class Solution0848_ShiftingLetters_Approach3 {
    public String shiftingLetters(String s, int[] shifts) {
        char[] c=s.toCharArray();
        int sum=0;
       
        for(int i=c.length-1;i>=0;i--){
            sum=(sum+shifts[i])%26;
             c[i]=(char)('a'+((sum+c[i]-'a')%26));
        }
        return new String(c);
    }
}
