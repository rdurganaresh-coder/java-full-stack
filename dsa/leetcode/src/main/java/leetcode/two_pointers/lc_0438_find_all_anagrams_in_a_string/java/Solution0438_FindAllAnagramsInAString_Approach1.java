package leetcode.two_pointers.lc_0438_find_all_anagrams_in_a_string.java;

// Problem: Find All Anagrams in a String
// Approach 1/3: Simple Sliding Window Java Solution, O(n), (6ms, 90% beat)
// Source: https://leetcode.com/problems/find-all-anagrams-in-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #438 - Find All Anagrams in a String (Medium)
 *
 * Given two strings s and p, return an array of all the start indices of p's anagrams in s. You may return
 * the answer in any order.
 *
 * Example 1:
 *
 * Input: s = "cbaebabacd", p = "abc"
 * Output: [0,6]
 * Explanation:
 * The substring with start index = 0 is "cba", which is an anagram of "abc".
 * The substring with start index = 6 is "bac", which is an anagram of "abc".
 *
 * Example 2:
 *
 * Input: s = "abab", p = "ab"
 * Output: [0,1,2]
 * Explanation:
 * The substring with start index = 0 is "ab", which is an anagram of "ab".
 * The substring with start index = 1 is "ba", which is an anagram of "ab".
 * The substring with start index = 2 is "ab", which is an anagram of "ab".
 *
 * Constraints:
 *
 * - 1 <= s.length, p.length <= 3 * 10^4
 *
 * - s and p consist of lowercase English letters.
 */
public class Solution0438_FindAllAnagramsInAString_Approach1 {
    public List<Integer> findAnagrams(String s, String p) {
        int[] freq1 = new int[26]; // Frequency of current window in 's'
        int[] freq2 = new int[26]; // Frequency of characters in 'p'
        List<Integer> list = new ArrayList<>();

        // If 's' is shorter than 'p', no anagrams possible
        if (s.length() < p.length())
            return list;

        // Initialize frequency arrays with the first 'p.length()' characters
        for (int i = 0; i < p.length(); i++) {
            freq1[s.charAt(i) - 'a']++;
            freq2[p.charAt(i) - 'a']++;
        }

        int start = 0, end = p.length();

        // Check if initial window is an anagram
        if (Arrays.equals(freq1, freq2))
            list.add(start);

        // Slide the window over the rest of 's'
        while (end < s.length()) {
            freq1[s.charAt(start) - 'a']--; // Remove leftmost char of previous window
            freq1[s.charAt(end) - 'a']++;   // Add new char to current window

            start++;
            end++;

            // If window frequencies match, it's an anagram
            if (Arrays.equals(freq1, freq2))
                list.add(start);
        }

        return list;
    }
}
