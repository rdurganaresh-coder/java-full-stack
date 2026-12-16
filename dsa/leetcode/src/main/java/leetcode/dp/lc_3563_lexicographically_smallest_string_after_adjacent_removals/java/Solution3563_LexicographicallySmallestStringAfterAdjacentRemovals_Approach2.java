package leetcode.dp.lc_3563_lexicographically_smallest_string_after_adjacent_removals.java;

// Problem: Lexicographically Smallest String After Adjacent Removals
// Approach 2/3: Simple Solution - Java | 92ms | Beats 100%
// Source: https://leetcode.com/problems/lexicographically-smallest-string-after-adjacent-removals/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3563 - Lexicographically Smallest String After Adjacent Removals (Hard)
 *
 * You are given a string s consisting of lowercase English letters.
 *
 * You can perform the following operation any number of times (including zero):
 *
 * - Remove any pair of adjacent characters in the string that are consecutive in the alphabet, in either
 * order (e.g., 'a' and 'b', or 'b' and 'a').
 *
 * - Shift the remaining characters to the left to fill the gap.
 *
 * Return the lexicographically smallest string that can be obtained after performing the operations optimally.
 *
 * Note: Consider the alphabet as circular, thus 'a' and 'z' are consecutive.
 *
 * Example 1:
 *
 * Input: s = "abc"
 *
 * Output: "a"
 *
 * Explanation:
 *
 * - Remove "bc" from the string, leaving "a" as the remaining string.
 *
 * - No further operations are possible. Thus, the lexicographically smallest string after all possible
 * removals is "a".
 *
 * Example 2:
 *
 * Input: s = "bcda"
 *
 * Output: ""
 *
 * Explanation:
 *
 * - Remove "cd" from the string, leaving "ba" as the remaining string.
 *
 * - Remove "ba" from the string, leaving "" as the remaining string.
 *
 * - No further operations are possible. Thus, the lexicographically smallest string after all possible
 * removals is "".
 *
 * Example 3:
 *
 * Input: s = "zdce"
 *
 * Output: "zdce"
 *
 * Explanation:
 *
 * - Remove "dc" from the string, leaving "ze" as the remaining string.
 *
 * - No further operations are possible on "ze".
 *
 * - However, since "zdce" is lexicographically smaller than "ze", the smallest string after all possible
 * removals is "zdce".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 250
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach2 {
    public String lexicographicallySmallestString(String s) {
        int n = s.length();
        char[] arr = s.toCharArray(); // For Faster Lookup
        String[] dp = new String[n + 1]; // dp[i] is Lexicographically Smallest Possible String from index i
        Set<Integer>[] startIndices = new Set[n + 1]; // startIndices[i] are the starting indices from index i after excluding the removable prefixes

        // Base Conditions
        dp[n] = "";
        startIndices[n] = Set.of(n);

        for (int i = n - 1; i >= 0; i--) {
            startIndices[i] = new HashSet<>();

            // Add possible start indices for index i to startIndices[i], by finding removable prefixes
            for (int j = i + 1; j < n; j += 2) {
                int abs = Math.abs(arr[j] - arr[i]);
                if ((abs == 1 || abs == 25) && startIndices[i + 1].contains(j)) {
                    startIndices[i].addAll(startIndices[j + 1]);
                }
            }

            dp[i] = arr[i] + dp[i + 1]; // Lexicographically Smallest String if ith character is included.

            // Find Lexicographically smallest string by comparing the dp values of all startIndices.
            for (int startIndex : startIndices[i]) {
                if (dp[i].compareTo(dp[startIndex]) > 0) {
                    dp[i] = dp[startIndex];
                }
            }

            startIndices[i].add(i); // Adding for future comparison.
        }

        return dp[0];
    }
}
