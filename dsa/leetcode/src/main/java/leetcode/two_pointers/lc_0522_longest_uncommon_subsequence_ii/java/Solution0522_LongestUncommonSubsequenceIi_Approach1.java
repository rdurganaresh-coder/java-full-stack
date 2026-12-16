package leetcode.two_pointers.lc_0522_longest_uncommon_subsequence_ii.java;

// Problem: Longest Uncommon Subsequence II
// Approach 1/2: 100% BEATS | JAVA | SORTING  GREEDT
// Source: https://leetcode.com/problems/longest-uncommon-subsequence-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #522 - Longest Uncommon Subsequence II (Medium)
 *
 * Given an array of strings strs, return the length of the longest uncommon subsequence between them. If
 * the longest uncommon subsequence does not exist, return -1.
 *
 * An uncommon subsequence between an array of strings is a string that is a subsequence of one string but
 * not the others.
 *
 * A subsequence of a string s is a string that can be obtained after deleting any number of characters from s.
 *
 * - For example, "abc" is a subsequence of "aebdc" because you can delete the underlined characters in
 * "aebdc" to get "abc". Other subsequences of "aebdc" include "aebdc", "aeb", and "" (empty string).
 *
 * Example 1:
 *
 * Input: strs = ["aba","cdc","eae"]
 * Output: 3
 *
 * Example 2:
 *
 * Input: strs = ["aaa","aaa","aa"]
 * Output: -1
 *
 * Constraints:
 *
 * - 2 <= strs.length <= 50
 *
 * - 1 <= strs[i].length <= 10
 *
 * - strs[i] consists of lowercase English letters.
 */
public class Solution0522_LongestUncommonSubsequenceIi_Approach1 {
    public int findLUSlength(String[] strs) {
        Arrays.sort(strs, (a, b) -> b.length() - a.length()); // Sort by length descending
        
        for (int i = 0; i < strs.length; i++) {
            boolean isUncommon = true;
            
            for (int j = 0; j < strs.length; j++) {
                if (i != j && isSubsequence(strs[i], strs[j])) {
                    isUncommon = false;
                    break;
                }
            }

            if (isUncommon) {
                return strs[i].length(); // First longest uncommon string
            }
        }

        return -1;
    }

    private static boolean isSubsequence(String a, String b) {
        int i = 0, j = 0;
        while (i < a.length() && j < b.length()) {
            if (a.charAt(i) == b.charAt(j)) {
                i++;
            }
            j++;
        }
        return i == a.length();
    }
}
