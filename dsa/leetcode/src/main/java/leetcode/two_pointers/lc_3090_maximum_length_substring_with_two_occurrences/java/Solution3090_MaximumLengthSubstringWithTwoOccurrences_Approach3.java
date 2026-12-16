package leetcode.two_pointers.lc_3090_maximum_length_substring_with_two_occurrences.java;

// Problem: Maximum Length Substring With Two Occurrences
// Approach 3/3: Sliding Window | Freq. Array | Bit Manipulation | Beats 100% T&S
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
public class Solution3090_MaximumLengthSubstringWithTwoOccurrences_Approach3 {
public:
    int maximumLengthSubstring(string s) {
        int res = 0;
        int fq[26] = {0};

        for (int l = 0, r = 0; r < s.length(); r++) {
            fq[(s[r] & 31) - 1]++;

            while (fq[(s[r] & 31) - 1] > 2)
                fq[(s[l++] & 31) - 1]--;

            res = max(res, r - l + 1);
        }

        return res;
    }
};
