package leetcode.strings.lc_1446_consecutive_characters.java;

// Problem: Consecutive Characters
// Approach 3/3: 😼 Easy to Understand in Java (Most optimal approach Beats 100%)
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
public class Solution1446_ConsecutiveCharacters_Approach3 {
    public int maxPower(String s) {
        int best = 1;
        int streak = 1;
        for(int i = 1; i < s.length(); i++) {
            if(s.charAt(i) == s.charAt(i-1)) {
                streak++;
                best = Math.max(best,streak);
                continue;
            }
            streak = 1;
        }
        return best;
    }
}
