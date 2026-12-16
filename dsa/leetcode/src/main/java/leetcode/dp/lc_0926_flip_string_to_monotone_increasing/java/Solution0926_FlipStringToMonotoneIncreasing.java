package leetcode.dp.lc_0926_flip_string_to_monotone_increasing.java;

// Problem: Flip String to Monotone Increasing
// Approach 1/1: Simple Explanation With Images || O(n) time, O(1) Space
// Source: https://leetcode.com/problems/flip-string-to-monotone-increasing/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #926 - Flip String to Monotone Increasing (Medium)
 *
 * A binary string is monotone increasing if it consists of some number of 0's (possibly none), followed by
 * some number of 1's (also possibly none).
 *
 * You are given a binary string s. You can flip s[i] changing it from 0 to 1 or from 1 to 0.
 *
 * Return the minimum number of flips to make s monotone increasing.
 *
 * Example 1:
 *
 * Input: s = "00110"
 * Output: 1
 * Explanation: We flip the last digit to get 00111.
 *
 * Example 2:
 *
 * Input: s = "010110"
 * Output: 2
 * Explanation: We flip to get 011111, or alternatively 000111.
 *
 * Example 3:
 *
 * Input: s = "00011000"
 * Output: 2
 * Explanation: We flip to get 00000000.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s[i] is either '0' or '1'.
 */
public class Solution0926_FlipStringToMonotoneIncreasing {
    /**
     * Time Complexity: O(n) where n is the length of string s
     * - We iterate through the string twice, each taking O(n) time
     * 
     * Space Complexity: O(1)
     * - We only use a constant amount of extra space regardless of input size
     * - No additional data structures that scale with input
     */
    public int minFlipsMonoIncr(String s) {
        int zeroes = 0;
        int ones = 0;
        
        // First pass: count total zeroes
        for(char ch : s.toCharArray()){
            if(ch == '0'){
                zeroes++;
            }
        }
        
        int output = zeroes; // Initialize with flipping all zeroes to ones
        
        // Second pass: find minimum flips needed
        for(char ch : s.toCharArray()){
            if(ch == '0'){
                zeroes--; // One less zero to flip if we include this position in prefix
            }
            else if(ch == '1'){
                ones++; // Need to flip this one to zero if in prefix
            }
            output = Math.min(output, zeroes+ones);
        }
        
        return output;
    }
}
