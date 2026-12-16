package leetcode.math_bits.lc_1542_find_longest_awesome_substring.java;

// Problem: Find Longest Awesome Substring
// Approach 3/3: 1542. Find Longest Awesome Substring solution, Beats 98% in java
// Source: https://leetcode.com/problems/find-longest-awesome-substring/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1542 - Find Longest Awesome Substring (Hard)
 *
 * You are given a string s. An awesome substring is a non-empty substring of s such that we can make any
 * number of swaps in order to make it a palindrome.
 *
 * Return the length of the maximum length awesome substring of s.
 *
 * Example 1:
 *
 * Input: s = "3242415"
 * Output: 5
 * Explanation: "24241" is the longest awesome substring, we can form the palindrome "24142" with some swaps.
 *
 * Example 2:
 *
 * Input: s = "12345678"
 * Output: 1
 *
 * Example 3:
 *
 * Input: s = "213123"
 * Output: 6
 * Explanation: "213123" is the longest awesome substring, we can form the palindrome "231132" with some swaps.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists only of digits.
 */
public class Solution1542_FindLongestAwesomeSubstring_Approach3 {
    public int longestAwesome(String s) {
        int n = s.length();
        int[] dp = new int[1 << 10]; 
        for (int i = 0; i < (1 << 10); i++) 
            dp[i] = n;
        dp[0] = -1; 

        int ans = 1; 
        int currentMask = 0; 

        for (int i = 0; i < n; i++) {
            int digit = s.charAt(i) - '0';
            currentMask ^= (1 << digit); 
            ans = Math.max(ans, i - dp[currentMask]);
            for (int k = 0; k < 10; k++) {
                int targetMask = currentMask ^ (1 << k);
                ans = Math.max(ans, i - dp[targetMask]);
            }
            if (dp[currentMask] == n) 
                dp[currentMask] = i;
        }
        return ans;
    }
}
