package leetcode.strings.lc_1392_longest_happy_prefix.java;

// Problem: Longest Happy Prefix
// Approach 1/3: Easy Beginner Friendly 🔥|| Beats 100% || Notes++ || Java, C++, Python
// Source: https://leetcode.com/problems/longest-happy-prefix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1392 - Longest Happy Prefix (Hard)
 *
 * A string is called a happy prefix if it is a non-empty prefix which is also a suffix (excluding itself).
 *
 * Given a string s, return the longest happy prefix of s. Return an empty string "" if no such prefix exists.
 *
 * Example 1:
 *
 * Input: s = "level"
 * Output: "l"
 * Explanation: s contains 4 prefix excluding itself ("l", "le", "lev", "leve"), and suffix ("l", "el",
 * "vel", "evel"). The largest prefix which is also suffix is given by "l".
 *
 * Example 2:
 *
 * Input: s = "ababab"
 * Output: "abab"
 * Explanation: "abab" is the largest prefix which is also suffix. They can overlap in the original string.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s contains only lowercase English letters.
 */
public class Solution1392_LongestHappyPrefix_Approach1 {
    public String longestPrefix(String s) {
        int[] dp = new int[s.length()];
        int len = 0, i = 1;
        while(i < s.length()){
            if(s.charAt(i) == s.charAt(len)){
                dp[i] = ++len;
                i++;
            }
            else{
                if(len>0){
                    len = dp[len-1];
                }
                else{
                    dp[i] = 0;
                    i++;
                }
            }
        }
        return s.substring(0,dp[dp.length-1]);
    }
}
