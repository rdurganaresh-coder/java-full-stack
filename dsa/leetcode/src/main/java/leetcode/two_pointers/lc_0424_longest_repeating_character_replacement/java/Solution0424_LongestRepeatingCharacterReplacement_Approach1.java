package leetcode.two_pointers.lc_0424_longest_repeating_character_replacement.java;

// Problem: Longest Repeating Character Replacement
// Approach 1/2: Easy & Highly Optimized Approach✅| Sliding Window & 2 Pointer | JAVA/C++/Python/JS | O(n) Time & O(1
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
public class Solution0424_LongestRepeatingCharacterReplacement_Approach1 {
    public int characterReplacement(String s, int k) {
        int n = s.length();
        int[] freq = new int[26];
        int maxLen = 0, maxFreq = 0, left = 0, right = 0;

        while(right < n){
            char ch = s.charAt(right);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            if((right - left + 1) - maxFreq > k){
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            maxLen = Math.max(maxLen , (right - left + 1));
            right++;
        }

        return maxLen;
    }
}
