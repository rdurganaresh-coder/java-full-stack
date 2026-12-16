package leetcode.math_bits.lc_1371_find_the_longest_substring_containing_vowels_in_even_counts.java;

// Problem: Find the Longest Substring Containing Vowels in Even Counts
// Approach 2/2: NeetCode Optimal Java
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
public class Solution1371_FindTheLongestSubstringContainingVowelsInEvenCounts_Approach2 {
    public int findTheLongestSubstring(String s) {
        char[] char_mask = {1,0,0,0,2,0,0,0,4,0,0,0,0,0,8,0,0,0,0,0,16,0,0,0,0,0};
        int crr_mask = 0, res = 0;
        int[] mask_map = new int[32];
        Arrays.fill(mask_map, -1);

        for(int i = 0; i < s.length(); i++){
            crr_mask ^= char_mask[s.charAt(i) - 'a'];
            if(crr_mask != 0 && mask_map[crr_mask] == -1){
                mask_map[crr_mask] = i;
            }
            res = Math.max(res, i - mask_map[crr_mask]);
        }

        return res;
    }
}
