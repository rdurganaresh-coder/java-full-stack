package leetcode.two_pointers.lc_0395_longest_substring_with_at_least_k_repeating_characters.java;

// Problem: Longest Substring with At Least K Repeating Characters
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/longest-substring-with-at-least-k-repeating-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #395 - Longest Substring with At Least K Repeating Characters (Medium)
 *
 * Given a string s and an integer k, return the length of the longest substring of s such that the
 * frequency of each character in this substring is greater than or equal to k.
 *
 * if no such substring exists, return 0.
 *
 * Example 1:
 *
 * Input: s = "aaabb", k = 3
 * Output: 3
 * Explanation: The longest substring is "aaa", as 'a' is repeated 3 times.
 *
 * Example 2:
 *
 * Input: s = "ababbc", k = 2
 * Output: 5
 * Explanation: The longest substring is "ababb", as 'a' is repeated 2 times and 'b' is repeated 3 times.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^4
 *
 * - s consists of only lowercase English letters.
 *
 * - 1 <= k <= 10^5
 */
public class Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach1 {
    public int longestSubstring(String s, int k) {
        if (s == null || s.isEmpty() || k > s.length()) {
            return 0;
        }
        int[] countMap = new int[26];
        int n = s.length();
        int result = 0;
        for (int start = 0; start < n; start++) {
            // reset the count map
            Arrays.fill(countMap, 0);
            for (int end = start; end < n; end++) {
                countMap[s.charAt(end) - 'a']++;
                if (isValid(s, start, end, k, countMap)) {
                    result = Math.max(result, end - start + 1);
                }
            }
        }
        return result;
    }

    private boolean isValid(String s, int start, int end, int k, int[] countMap) {
        int countLetters = 0, countAtLeastK = 0;
        for (int freq : countMap) {
            if (freq > 0) countLetters++;
            if (freq >= k) countAtLeastK++;
        }
        return countAtLeastK == countLetters;
    }
}
