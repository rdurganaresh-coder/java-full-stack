package leetcode.stacks_queues.lc_3561_resulting_string_after_adjacent_removals.java;

// Problem: Resulting String After Adjacent Removals
// Approach 2/3: ✅ Don't Start Over, Step Back | No Arithmetic
// Source: https://leetcode.com/problems/resulting-string-after-adjacent-removals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3561 - Resulting String After Adjacent Removals (Medium)
 *
 * You are given a string s consisting of lowercase English letters.
 *
 * You must repeatedly perform the following operation while the string s has at least two consecutive
 * characters:
 *
 * - Remove the leftmost pair of adjacent characters in the string that are consecutive in the alphabet, in
 * either order (e.g., 'a' and 'b', or 'b' and 'a').
 *
 * - Shift the remaining characters to the left to fill the gap.
 *
 * Return the resulting string after no more operations can be performed.
 *
 * Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
 *
 * Example 1:
 *
 * Input: s = "abc"
 *
 * Output: "c"
 *
 * Explanation:
 *
 * - Remove "ab" from the string, leaving "c" as the remaining string.
 *
 * - No further operations are possible. Thus, the resulting string after all possible removals is "c".
 *
 * Example 2:
 *
 * Input: s = "adcb"
 *
 * Output: ""
 *
 * Explanation:
 *
 * - Remove "dc" from the string, leaving "ab" as the remaining string.
 *
 * - Remove "ab" from the string, leaving "" as the remaining string.
 *
 * - No further operations are possible. Thus, the resulting string after all possible removals is "".
 *
 * Example 3:
 *
 * Input: s = "zadb"
 *
 * Output: "db"
 *
 * Explanation:
 *
 * - Remove "za" from the string, leaving "db" as the remaining string.
 *
 * - No further operations are possible. Thus, the resulting string after all possible removals is "db".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3561_ResultingStringAfterAdjacentRemovals_Approach2 {
    // the two neighbours of every letter
    private static final String[] NEAR = new String[128];
    static {
        for (int i = 0; i < 26; i++)
            NEAR['a' + i] = "" + (char) ('a' + (i + 25) % 26) + (char) ('a' + (i + 1) % 26);
    }

    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder(" ");
        for (char ch : s.toCharArray())
            if (NEAR[ch].indexOf(stack.charAt(stack.length() - 1)) >= 0)
                stack.setLength(stack.length() - 1);
            else
                stack.append(ch);
        return stack.substring(1);
    }
}
