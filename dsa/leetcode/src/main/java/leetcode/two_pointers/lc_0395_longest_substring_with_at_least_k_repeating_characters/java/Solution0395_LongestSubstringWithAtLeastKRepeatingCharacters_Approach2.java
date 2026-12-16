package leetcode.two_pointers.lc_0395_longest_substring_with_at_least_k_repeating_characters.java;

// Problem: Longest Substring with At Least K Repeating Characters
// Approach 2/3: Official Editorial #2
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
public class Solution0395_LongestSubstringWithAtLeastKRepeatingCharacters_Approach2 {
    public int longestSubstring(String s, int k) {
        return longestSubstringUtil(s, 0, s.length(), k);
    }

    int longestSubstringUtil(String s, int start, int end, int k) {
        if (end < k) return 0;
        int[] countMap = new int[26];
        // update the countMap with the count of each character
        for (int i = start; i < end; i++)
            countMap[s.charAt(i) - 'a']++;
        for (int mid = start; mid < end; mid++) {
            if (countMap[s.charAt(mid) - 'a'] >= k) continue;
            int midNext = mid + 1;
            while (midNext < end && countMap[s.charAt(midNext) - 'a'] < k) midNext++;
            return Math.max(longestSubstringUtil(s, start, mid, k),
                    longestSubstringUtil(s, midNext, end, k));
        }
        return (end - start);
    }
}
