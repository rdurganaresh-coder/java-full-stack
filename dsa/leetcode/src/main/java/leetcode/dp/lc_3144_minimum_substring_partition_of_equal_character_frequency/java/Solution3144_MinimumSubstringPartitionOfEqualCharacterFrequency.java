package leetcode.dp.lc_3144_minimum_substring_partition_of_equal_character_frequency.java;

// Problem: Minimum Substring Partition of Equal Character Frequency
// Approach 1/1: How to Think | JAVA
// Source: https://leetcode.com/problems/minimum-substring-partition-of-equal-character-frequency/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3144 - Minimum Substring Partition of Equal Character Frequency (Medium)
 *
 * Given a string s, you need to partition it into one or more balanced substrings. For example, if s ==
 * "ababcc" then ("abab", "c", "c"), ("ab", "abc", "c"), and ("ababcc") are all valid partitions, but ("a",
 * "bab", "cc"), ("aba", "bc", "c"), and ("ab", "abcc") are not. The unbalanced substrings are bolded.
 *
 * Return the minimum number of substrings that you can partition s into.
 *
 * Note: A balanced string is a string where each character in the string occurs the same number of times.
 *
 * Example 1:
 *
 * Input: s = "fabccddg"
 *
 * Output: 3
 *
 * Explanation:
 *
 * We can partition the string s into 3 substrings in one of the following ways: ("fab, "ccdd", "g"), or
 * ("fabc", "cd", "dg").
 *
 * Example 2:
 *
 * Input: s = "abababaccddb"
 *
 * Output: 2
 *
 * Explanation:
 *
 * We can partition the string s into 2 substrings like so: ("abab", "abaccddb").
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consists only of English lowercase letters.
 */
public class Solution3144_MinimumSubstringPartitionOfEqualCharacterFrequency {
    public int minimumSubstringsInPartition(String s) {
        int n = s.length();
        Integer[] memo = new Integer[n];
        return help(0, s, memo);
    }

    int help(int i, String s, Integer[] memo) {
        if (i == s.length()) return 0;
        if (memo[i] != null) return memo[i];

        int[] freq = new int[26];
        int res = Integer.MAX_VALUE;

        for (int j = i; j < s.length(); j++) {
            freq[s.charAt(j) - 'a']++;
            if (isBalanced(freq)) {
                res = Math.min(res, 1 + help(j + 1, s, memo));
            }
        }
        return memo[i] = res;
    }

    boolean isBalanced(int[] freq) {
        int min = Integer.MAX_VALUE, max = Integer.MIN_VALUE;
        for (int f : freq) {
            if (f > 0) {
                min = Math.min(min, f);
                max = Math.max(max, f);
            }
        }
        return min == max;
    }
}
