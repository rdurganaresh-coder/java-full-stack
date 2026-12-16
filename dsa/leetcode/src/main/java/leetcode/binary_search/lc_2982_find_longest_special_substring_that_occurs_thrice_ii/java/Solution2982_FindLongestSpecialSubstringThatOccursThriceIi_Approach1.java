package leetcode.binary_search.lc_2982_find_longest_special_substring_that_occurs_thrice_ii.java;

// Problem: Find Longest Special Substring That Occurs Thrice II
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/find-longest-special-substring-that-occurs-thrice-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2982 - Find Longest Special Substring That Occurs Thrice II (Medium)
 *
 * You are given a string s that consists of lowercase English letters.
 *
 * A string is called special if it is made up of only a single character. For example, the string "abc" is
 * not special, whereas the strings "ddd", "zz", and "f" are special.
 *
 * Return the length of the longest special substring of s which occurs at least thrice, or -1 if no special
 * substring occurs at least thrice.
 *
 * A substring is a contiguous non-empty sequence of characters within a string.
 *
 * Example 1:
 *
 * Input: s = "aaaa"
 * Output: 2
 * Explanation: The longest special substring which occurs thrice is "aa": substrings "aaaa", "aaaa", and "aaaa".
 * It can be shown that the maximum length achievable is 2.
 *
 * Example 2:
 *
 * Input: s = "abcdef"
 * Output: -1
 * Explanation: There exists no special substring which occurs at least thrice. Hence return -1.
 *
 * Example 3:
 *
 * Input: s = "abcaba"
 * Output: 1
 * Explanation: The longest special substring which occurs thrice is "a": substrings "abcaba", "abcaba", and
 * "abcaba".
 * It can be shown that the maximum length achievable is 1.
 *
 * Constraints:
 *
 * - 3 <= s.length <= 5 * 10^5
 *
 * - s consists of only lowercase English letters.
 */
public class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach1 {

    public int maximumLength(String s) {
        int[][] frequency = new int[26][s.length() + 1];
        char previousCharacter = s.charAt(0);
        int substringLength = 1;

        frequency[s.charAt(0) - 'a'][1] = 1;
        int ans = -1;

        for (int charIdx = 1; charIdx < s.length(); charIdx++) {
            char currentCharacter = s.charAt(charIdx);
            // If the current character is equal to the previous character, add it to the
            // mapping and increment the substring length.
            if (currentCharacter == previousCharacter) {
                substringLength++;
                int count = 1;
                frequency[currentCharacter - 'a'][substringLength] += 1;
            } else {
                // Otherwise, reset substring length to 1.
                previousCharacter = currentCharacter;
                substringLength = 1;
                frequency[currentCharacter - 'a'][1] += 1;
            }
        }

        // Calculate the cumulative sum from the end for every character and find the
        // maximum possible answer.
        for (int charIdx = 0; charIdx < 26; charIdx++) {
            for (int len = s.length() - 1; len >= 1; len--) {
                frequency[charIdx][len] += frequency[charIdx][len + 1];
                if (frequency[charIdx][len] >= 3) {
                    ans = Math.max(ans, len);
                    break;
                }
            }
        }

        return ans;
    }
}
