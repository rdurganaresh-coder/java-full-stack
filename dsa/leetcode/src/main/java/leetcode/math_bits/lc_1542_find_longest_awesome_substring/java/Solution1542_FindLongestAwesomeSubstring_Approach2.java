package leetcode.math_bits.lc_1542_find_longest_awesome_substring.java;

// Problem: Find Longest Awesome Substring
// Approach 2/3: Solution in Java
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
public class Solution1542_FindLongestAwesomeSubstring_Approach2 {
    public int longestAwesome(String s) {
        int n = s.length();
        int[] first = new int[1 << 10];
        Arrays.fill(first, n);
        first[0] = -1;

        int mask = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            int d = s.charAt(i) - '0';
            mask ^= (1 << d);

            ans = Math.max(ans, i - first[mask]);

            for (int b = 0; b < 10; b++) {
                ans = Math.max(ans, i - first[mask ^ (1 << b)]);
            }

            first[mask] = Math.min(first[mask], i);
        }
        return ans;
    }
}
