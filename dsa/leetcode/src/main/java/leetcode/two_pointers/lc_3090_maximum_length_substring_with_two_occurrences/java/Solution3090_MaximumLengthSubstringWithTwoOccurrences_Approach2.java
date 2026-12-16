package leetcode.two_pointers.lc_3090_maximum_length_substring_with_two_occurrences.java;

// Problem: Maximum Length Substring With Two Occurrences
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/maximum-length-substring-with-two-occurrences/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3090 - Maximum Length Substring With Two Occurrences (Easy)
 *
 * Given a string s, return the maximum length of a substring such that it contains at most two occurrences
 * of each character.
 *
 * Example 1:
 *
 * Input: s = "bcbbbcba"
 *
 * Output: 4
 *
 * Explanation:
 *
 * The following substring has a length of 4 and contains at most two occurrences of each character: "bcbbbcba".
 *
 * Example 2:
 *
 * Input: s = "aaaa"
 *
 * Output: 2
 *
 * Explanation:
 *
 * The following substring has a length of 2 and contains at most two occurrences of each character: "aaaa".
 *
 * Constraints:
 *
 * - 2 <= s.length <= 100
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach2 {

    public int maximumLengthSubstring(String s) {
        int[] count = new int[26];
        int left = 0;
        int res = 0;
        for (int right = 0; right < s.length(); right++) {
            int ch = s.charAt(right) - 'a';
            count[ch]++;
            while (count[ch] > 2) {
                int ch2 = s.charAt(left) - 'a';
                count[ch2]--;
                left++;
            }
            res = Math.max(res, right - left + 1);
        }
        return res;
    }
}
