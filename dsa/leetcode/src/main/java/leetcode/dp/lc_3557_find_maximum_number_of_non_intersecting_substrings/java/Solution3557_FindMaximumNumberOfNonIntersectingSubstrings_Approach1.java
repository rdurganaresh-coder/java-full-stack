package leetcode.dp.lc_3557_find_maximum_number_of_non_intersecting_substrings.java;

// Problem: Find Maximum Number of Non Intersecting Substrings
// Approach 1/3: [Java/C++/Python] DP and Greedy Solution, O(1) Space
// Source: https://leetcode.com/problems/find-maximum-number-of-non-intersecting-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3557 - Find Maximum Number of Non Intersecting Substrings (Medium)
 *
 * You are given a string word.
 *
 * Return the maximum number of non-intersecting substrings of word that are at least four characters long
 * and start and end with the same letter.
 *
 * Example 1:
 *
 * Input: word = "abcdeafdef"
 *
 * Output: 2
 *
 * Explanation:
 *
 * The two substrings are "abcdea" and "fdef".
 *
 * Example 2:
 *
 * Input: word = "bcdaaaab"
 *
 * Output: 1
 *
 * Explanation:
 *
 * The only substring is "aaaa". Note that we cannot also choose "bcdaaaab" since it intersects with the
 * other substring.
 *
 * Constraints:
 *
 * - 1 <= word.length <= 2 * 10^5
 *
 * - word consists only of lowercase English letters.
 */
public class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach1 {
    public int maxSubstrings(String s) {
            Deque<Integer>[] pos = new LinkedList[26];
            for (int k = 0; k < 26; k++) {
                pos[k] = new LinkedList<>();
            }
            int n = s.length();
            int[] dp = new int[n + 1];
            for (int i = 0; i < n; i++) {
                int c = s.charAt(i) - 'a';
                dp[i + 1] = dp[i];
                for (int j : pos[c]) {
                    if (i - j + 1 >= 4) {
                        dp[i + 1] = Math.max(dp[i + 1], dp[j] + 1);
                    }
                }
                pos[c].addpos(i);
                if (pos[c].size() > 4) {
                    pos[c].removeFirst();
                }
            }
            return dp[n];
        }
}
