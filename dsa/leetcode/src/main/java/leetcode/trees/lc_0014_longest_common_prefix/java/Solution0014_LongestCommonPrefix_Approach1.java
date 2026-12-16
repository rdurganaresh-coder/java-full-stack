package leetcode.trees.lc_0014_longest_common_prefix.java;

// Problem: Longest Common Prefix
// Approach 1/3: Official Editorial #1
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
public class Solution0014_LongestCommonPrefix_Approach1 {
    public String longestCommonPrefix(String[] strs) {
        if (strs.length == 0) return "";
        String prefix = strs[0];
        for (int i = 1; i < strs.length; i++) while (
            strs[i].indexOf(prefix) != 0
        ) {
            prefix = prefix.substring(0, prefix.length() - 1);
            if (prefix.isEmpty()) return "";
        }
        return prefix;
    }
}
