package leetcode.two_pointers.lc_0424_longest_repeating_character_replacement.java;

// Problem: Longest Repeating Character Replacement
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/longest-repeating-character-replacement/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #424 - Longest Repeating Character Replacement (Medium)
 *
 * You are given a string s and an integer k. You can choose any character of the string and change it to
 * any other uppercase English character. You can perform this operation at most k times.
 *
 * Return the length of the longest substring containing the same letter you can get after performing the
 * above operations.
 *
 * Example 1:
 *
 * Input: s = "ABAB", k = 2
 * Output: 4
 * Explanation: Replace the two 'A's with two 'B's or vice versa.
 *
 * Example 2:
 *
 * Input: s = "AABABBA", k = 1
 * Output: 4
 * Explanation: Replace the one 'A' in the middle with 'B' and form "AABBBBA".
 * The substring "BBBB" has the longest repeating letters, which is 4.
 * There may exists other ways to achieve this answer too.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of only uppercase English letters.
 *
 * - 0 <= k <= s.length
 */
public class Solution0424_LongestRepeatingCharacterReplacement_Approach2 {

    public int characterReplacement(String s, int k) {
        int[] arr = new int[26];
        int ans = 0;
        int max = 0;
        int i = 0;
        for (int j = 0; j < s.length(); j++) {
            arr[s.charAt(j) - 'A']++;
            max = Math.max(max, arr[s.charAt(j) - 'A']);
            if (j - i + 1 - max > k) {
                arr[s.charAt(i) - 'A']--;
                i++;
            }
            ans = Math.max(ans, j - i + 1);
        }
        return ans;
    }
}
