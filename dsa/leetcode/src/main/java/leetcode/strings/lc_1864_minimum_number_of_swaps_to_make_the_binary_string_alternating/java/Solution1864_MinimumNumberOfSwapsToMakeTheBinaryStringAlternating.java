package leetcode.strings.lc_1864_minimum_number_of_swaps_to_make_the_binary_string_alternating.java;

// Problem: Minimum Number of Swaps to Make the Binary String Alternating
// Approach 1/1: Minimum Swaps to Make Binary String Alternating || 100% Beats
// Source: https://leetcode.com/problems/minimum-number-of-swaps-to-make-the-binary-string-alternating/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1864 - Minimum Number of Swaps to Make the Binary String Alternating (Medium)
 *
 * Given a binary string s, return the minimum number of character swaps to make it alternating, or -1 if it
 * is impossible.
 *
 * The string is called alternating if no two adjacent characters are equal. For example, the strings "010"
 * and "1010" are alternating, while the string "0100" is not.
 *
 * Any two characters may be swapped, even if they are not adjacent.
 *
 * Example 1:
 *
 * Input: s = "111000"
 * Output: 1
 * Explanation: Swap positions 1 and 4: "111000" -> "101010"
 * The string is now alternating.
 *
 * Example 2:
 *
 * Input: s = "010"
 * Output: 0
 * Explanation: The string is already alternating, no swaps are needed.
 *
 * Example 3:
 *
 * Input: s = "1110"
 * Output: -1
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s[i] is either '0' or '1'.
 */
public class Solution1864_MinimumNumberOfSwapsToMakeTheBinaryStringAlternating {
    public int minSwaps(String s) {
        int cnt0=0,cnt1=0,miss0=0,miss1=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='0'){
                cnt0++;
            }
            else{
                cnt1++;
            }
        }
        if(Math.abs(cnt0-cnt1)>1){
            return -1;
        }
        for(int i=0;i<s.length();i+=2){
            if(s.charAt(i)!='0'){
                miss0++;
            }
            else{
                miss1++;
            }
        }
        return cnt0==cnt1?Math.min(miss0,miss1):cnt0>cnt1?miss0:miss1;
    }
}
