package leetcode.binary_search.lc_2982_find_longest_special_substring_that_occurs_thrice_ii.java;

// Problem: Find Longest Special Substring That Occurs Thrice II
// Approach 2/2: Official Editorial #2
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
public class Solution2982_FindLongestSpecialSubstringThatOccursThriceIi_Approach2 {

    // Method to return the minimum of three values
    public int min(int a, int b, int c) {
        return a < Math.min(b, c) ? a : Math.min(b, c);
    }

    public int maximumLength(String s) {
        int substringLength = 0, ans = -1;
        char previousCharacter = '\0';
        int[][] substringLengths = new int[26][3];

        // Initialize the substringLengths array to -1
        for (int charIdx = 0; charIdx < 26; charIdx++) {
            for (int lenIdx = 0; lenIdx < 3; lenIdx++) {
                substringLengths[charIdx][lenIdx] = -1;
            }
        }

        for (char character : s.toCharArray()) {
            if (character == previousCharacter) {
                substringLength++;
            } else {
                substringLength = 1;
                previousCharacter = character;
            }

            // Replace the minimum frequency with the current length if it is greater
            int index = character - 'a';
            int minLength = min(
                substringLengths[index][0],
                substringLengths[index][1],
                substringLengths[index][2]
            );
            if (substringLength > minLength) {
                if (substringLengths[index][0] == minLength) {
                    substringLengths[index][0] = substringLength;
                } else if (substringLengths[index][1] == minLength) {
                    substringLengths[index][1] = substringLength;
                } else {
                    substringLengths[index][2] = substringLength;
                }
            }
        }

        // Find the character with the maximum value of its minimum frequency
        for (int charIdx = 0; charIdx < 26; charIdx++) {
            ans = Math.max(
                ans,
                min(
                    substringLengths[charIdx][0],
                    substringLengths[charIdx][1],
                    substringLengths[charIdx][2]
                )
            );
        }

        return ans;
    }
}
