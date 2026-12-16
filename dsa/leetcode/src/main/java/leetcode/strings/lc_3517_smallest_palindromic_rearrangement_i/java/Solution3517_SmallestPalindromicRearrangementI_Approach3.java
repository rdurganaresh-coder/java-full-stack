package leetcode.strings.lc_3517_smallest_palindromic_rearrangement_i.java;

// Problem: Smallest Palindromic Rearrangement I
// Approach 3/3: Sort the First Half and Reverse | Counting Sort | Beats 100%
// Source: https://leetcode.com/problems/smallest-palindromic-rearrangement-i/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3517 - Smallest Palindromic Rearrangement I (Medium)
 *
 * You are given a palindromic string s.
 *
 * Return the lexicographically smallest palindromic permutation of s.
 *
 * Example 1:
 *
 * Input: s = "z"
 *
 * Output: "z"
 *
 * Explanation:
 *
 * A string of only one character is already the lexicographically smallest palindrome.
 *
 * Example 2:
 *
 * Input: s = "babab"
 *
 * Output: "abbba"
 *
 * Explanation:
 *
 * Rearranging "babab" -> "abbba" gives the smallest lexicographic palindrome.
 *
 * Example 3:
 *
 * Input: s = "daccad"
 *
 * Output: "acddca"
 *
 * Explanation:
 *
 * Rearranging "daccad" -> "acddca" gives the smallest lexicographic palindrome.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists of lowercase English letters.
 *
 * - s is guaranteed to be palindromic.
 */
public class Solution3517_SmallestPalindromicRearrangementI_Approach3 {
public:
    string smallestPalindrome(string s) {
        int n = s.size(), j = 0;
        int freq[26]{};

        // Traverse the first half
        for (int i = 0; i < n >> 1; i++)            
            freq[(s[i] & 31) - 1]++;      // ASCII → char freq index

        for (int i = 0; i < 26; i++) {
            while (freq[i]--) {                
                s[j] = 'a' + i;           // construct 1st half →                
                s[n - 1 - j++] = 'a' + i; // construct 2nd half ←
            }
        }

        return s;
    }
};
