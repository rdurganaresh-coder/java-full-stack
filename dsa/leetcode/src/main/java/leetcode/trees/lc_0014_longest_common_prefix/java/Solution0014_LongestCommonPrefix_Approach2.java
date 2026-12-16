package leetcode.trees.lc_0014_longest_common_prefix.java;

// Problem: Longest Common Prefix
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/longest-common-prefix/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #14 - Longest Common Prefix (Easy)
 *
 * Write a function to find the longest common prefix string amongst an array of strings.
 *
 * If there is no common prefix, return an empty string "".
 *
 * Example 1:
 *
 * Input: strs = ["flower","flow","flight"]
 * Output: "fl"
 *
 * Example 2:
 *
 * Input: strs = ["dog","racecar","car"]
 * Output: ""
 * Explanation: There is no common prefix among the input strings.
 *
 * Constraints:
 *
 * - 1 <= strs.length <= 200
 *
 * - 0 <= strs[i].length <= 200
 *
 * - strs[i] consists of only lowercase English letters if it is non-empty.
 */
public class Solution0014_LongestCommonPrefix_Approach2 {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        for (int i = 0; i < strs[0].length(); i++) {
            char c = strs[0].charAt(i);
            for (int j = 1; j < strs.length; j++) {
                if (
                    i == strs[j].length() || strs[j].charAt(i) != c
                ) return strs[0].substring(0, i);
            }
        }
        return strs[0];
    }
}
