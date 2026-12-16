package leetcode.stacks_queues.lc_3412_find_mirror_score_of_a_string.java;

// Problem: Find Mirror Score of a String
// Approach 2/3: [Java/C++/Python] Simulate, 26 Stacks
// Source: https://leetcode.com/problems/find-mirror-score-of-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3412 - Find Mirror Score of a String (Medium)
 *
 * You are given a string s.
 *
 * We define the mirror of a letter in the English alphabet as its corresponding letter when the alphabet is
 * reversed. For example, the mirror of 'a' is 'z', and the mirror of 'y' is 'b'.
 *
 * Initially, all characters in the string s are unmarked.
 *
 * You start with a score of 0, and you perform the following process on the string s:
 *
 * - Iterate through the string from left to right.
 *
 * - At each index i, find the closest unmarked index j such that j < i and s[j] is the mirror of s[i].
 * Then, mark both indices i and j, and add the value i - j to the total score.
 *
 * - If no such index j exists for the index i, move on to the next index without making any changes.
 *
 * Return the total score at the end of the process.
 *
 * Example 1:
 *
 * Input: s = "aczzx"
 *
 * Output: 5
 *
 * Explanation:
 *
 * - i = 0. There is no index j that satisfies the conditions, so we skip.
 *
 * - i = 1. There is no index j that satisfies the conditions, so we skip.
 *
 * - i = 2. The closest index j that satisfies the conditions is j = 0, so we mark both indices 0 and 2, and
 * then add 2 - 0 = 2 to the score.
 *
 * - i = 3. There is no index j that satisfies the conditions, so we skip.
 *
 * - i = 4. The closest index j that satisfies the conditions is j = 1, so we mark both indices 1 and 4, and
 * then add 4 - 1 = 3 to the score.
 *
 * Example 2:
 *
 * Input: s = "abcdef"
 *
 * Output: 0
 *
 * Explanation:
 *
 * For each index i, there is no index j that satisfies the conditions.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 10^5
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3412_FindMirrorScoreOfAString_Approach2 {
    public long calculateScore(String s) {
            LinkedList<Integer>[] seen = new LinkedList[26];
            for (int i = 0; i < 26; ++i) {
                seen[i] = new LinkedList<>();
            }
            long res = 0;
            for (int i = 0; i < s.length(); ++i) {
                int a = s.charAt(i) - 'a';
                if (seen[25 - a].isEmpty()) {
                    seen[a].add(i);
                } else {
                    int j = seen[25 - a].pollLast();
                    res += i - j;
                }
            }
            return res;
        }
}
