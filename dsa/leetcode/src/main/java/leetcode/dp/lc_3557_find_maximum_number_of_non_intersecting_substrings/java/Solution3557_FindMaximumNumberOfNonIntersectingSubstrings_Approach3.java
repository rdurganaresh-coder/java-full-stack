package leetcode.dp.lc_3557_find_maximum_number_of_non_intersecting_substrings.java;

// Problem: Find Maximum Number of Non Intersecting Substrings
// Approach 3/3: [Python3/C++/Java/Go] DP + Greedy - Simple Solution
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
public class Solution3557_FindMaximumNumberOfNonIntersectingSubstrings_Approach3 {
    public int maxSubstrings(String word) {
        Map<Character, List<Integer>> charIndices = new HashMap<>();
        int n = word.length();
        int[] dp = new int[n + 1]; // dp[0] = 0 is implicit

        for (int i = 0; i < n; ++i) {
            char c = word.charAt(i);
            dp[i + 1] = dp[i];

            charIndices.putIfAbsent(c, new ArrayList<>());
            List<Integer> indices = charIndices.get(c);
            int j = indices.size() - 1;
            int count = 0; // To limit the check to the last 4 occurrences

            while (j >= 0 && count < 4) {
                if (i - indices.get(j) >= 3) {
                    dp[i + 1] = Math.max(dp[i + 1], dp[indices.get(j)] + 1);
                }
                j -= 1;
                count++;
            }
            indices.add(i);
        }
        return dp[n];
    }
}
