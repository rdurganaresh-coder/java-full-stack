package leetcode.stacks_queues.lc_1717_maximum_score_from_removing_substrings.java;

// Problem: Maximum Score From Removing Substrings
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/maximum-score-from-removing-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1717 - Maximum Score From Removing Substrings (Medium)
 *
 * You are given a string s and two integers x and y. You can perform two types of operations any number of
 * times.
 *
 * - Remove substring "ab" and gain x points.
 *
 * - For example, when removing "ab" from "cabxbae" it becomes "cxbae".
 *
 * - Remove substring "ba" and gain y points.
 *
 * - For example, when removing "ba" from "cabxbae" it becomes "cabxe".
 *
 * Return the maximum points you can gain after applying the above operations on s.
 *
 * Example 1:
 *
 * Input: s = "cdbcbbaaabab", x = 4, y = 5
 * Output: 19
 * Explanation:
 * - Remove the "ba" underlined in "cdbcbbaaabab". Now, s = "cdbcbbaaab" and 5 points are added to the score.
 * - Remove the "ab" underlined in "cdbcbbaaab". Now, s = "cdbcbbaa" and 4 points are added to the score.
 * - Remove the "ba" underlined in "cdbcbbaa". Now, s = "cdbcba" and 5 points are added to the score.
 * - Remove the "ba" underlined in "cdbcba". Now, s = "cdbc" and 5 points are added to the score.
 * Total score = 5 + 4 + 5 + 5 = 19.
 *
 * Example 2:
 *
 * Input: s = "aabbaaxybbaabb", x = 5, y = 4
 * Output: 20
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - 1 <= x, y <= 10^4
 *
 * - s consists of lowercase English letters.
 */
public class Solution1717_MaximumScoreFromRemovingSubstrings_Approach3 {

    public int maximumGain(String s, int x, int y) {
        // Ensure "ab" always has higher points than "ba"
        if (x < y) {
            // Swap points
            int temp = x;
            x = y;
            y = temp;
            // Reverse the string to maintain logic
            s = new StringBuilder(s).reverse().toString();
        }

        int aCount = 0, bCount = 0, totalPoints = 0;

        for (int i = 0; i < s.length(); i++) {
            char currentChar = s.charAt(i);

            if (currentChar == 'a') {
                aCount++;
            } else if (currentChar == 'b') {
                if (aCount > 0) {
                    // Can form "ab", remove it and add points
                    aCount--;
                    totalPoints += x;
                } else {
                    // Can't form "ab", keep 'b' for potential future "ba"
                    bCount++;
                }
            } else {
                // Non 'a' or 'b' character encountered
                // Calculate points for any remaining "ba" pairs
                totalPoints += Math.min(bCount, aCount) * y;
                // Reset counters for next segment
                aCount = bCount = 0;
            }
        }

        // Calculate points for any remaining "ba" pairs at the end
        totalPoints += Math.min(bCount, aCount) * y;

        return totalPoints;
    }
}
