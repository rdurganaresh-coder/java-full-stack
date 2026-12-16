package leetcode.strings.lc_1446_consecutive_characters.java;

// Problem: Consecutive Characters
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/consecutive-characters/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1446 - Consecutive Characters (Easy)
 *
 * The power of the string is the maximum length of a non-empty substring that contains only one unique
 * character.
 *
 * Given a string s, return the power of s.
 *
 * Example 1:
 *
 * Input: s = "leetcode"
 * Output: 2
 * Explanation: The substring "ee" is of length 2 with the character 'e' only.
 *
 * Example 2:
 *
 * Input: s = "abbcccddddeeeeedcba"
 * Output: 5
 * Explanation: The substring "eeeee" is of length 5 with the character 'e' only.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 500
 *
 * - s consists of only lowercase English letters.
 */
public class Solution1446_ConsecutiveCharacters_Approach1 {
    public int maxPower(String s) {
        int count = 0;
        int maxCount = 0;
        char previous = ' ';
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == previous) {
                // if same as previous one, increase the count
                count++;
            } else {
                // else, reset the count
                count = 1;
                previous = c;
            }
            maxCount = Math.max(maxCount, count);
        }
        return maxCount;
    }
}
