package leetcode.math_bits.lc_1371_find_the_longest_substring_containing_vowels_in_even_counts.java;

// Problem: Find the Longest Substring Containing Vowels in Even Counts
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/find-the-longest-substring-containing-vowels-in-even-counts/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1371 - Find the Longest Substring Containing Vowels in Even Counts (Medium)
 *
 * Given the string s, return the size of the longest substring containing each vowel an even number of
 * times. That is, 'a', 'e', 'i', 'o', and 'u' must appear an even number of times.
 *
 * Example 1:
 *
 * Input: s = "eleetminicoworoep"
 * Output: 13
 * Explanation: The longest substring is "leetminicowor" which contains two each of the vowels: e, i and o
 * and zero of the vowels: a and u.
 *
 * Example 2:
 *
 * Input: s = "leetcodeisgreat"
 * Output: 5
 * Explanation: The longest substring is "leetc" which contains two e's.
 *
 * Example 3:
 *
 * Input: s = "bcbcbc"
 * Output: 6
 * Explanation: In this case, the given string "bcbcbc" is the longest because all vowels: a, e, i, o and u
 * appear zero times.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 x 10^5
 *
 * - s contains only lowercase English letters.
 */
public class Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach1 {

    public int findTheLongestSubstring(String s) {
        int prefixXOR = 0;
        int[] characterMap = new int[26];
        characterMap['a' - 'a'] = 1;
        characterMap['e' - 'a'] = 2;
        characterMap['i' - 'a'] = 4;
        characterMap['o' - 'a'] = 8;
        characterMap['u' - 'a'] = 16;
        int[] mp = new int[32];
        for (int i = 0; i < 32; i++) mp[i] = -1;
        int longestSubstring = 0;
        for (int i = 0; i < s.length(); i++) {
            prefixXOR ^= characterMap[s.charAt(i) - 'a'];
            if (mp[prefixXOR] == -1 && prefixXOR != 0) mp[prefixXOR] = i;
            longestSubstring = Math.max(longestSubstring, i - mp[prefixXOR]);
        }
        return longestSubstring;
    }
}
