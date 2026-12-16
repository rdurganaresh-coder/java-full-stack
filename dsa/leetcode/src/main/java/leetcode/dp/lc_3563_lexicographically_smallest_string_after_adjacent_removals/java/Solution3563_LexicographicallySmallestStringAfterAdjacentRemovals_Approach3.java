package leetcode.dp.lc_3563_lexicographically_smallest_string_after_adjacent_removals.java;

// Problem: Lexicographically Smallest String After Adjacent Removals
// Approach 3/3: Top down dp solution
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
public class Solution3563_LexicographicallySmallestStringAfterAdjacentRemovals_Approach3 {
    public String lexicographicallySmallestString(String s) {
        int n = s.length();
        StringBuilder[][] dp = new StringBuilder[n][n];

        return findSmallestString(0, n-1, s, dp).toString();
    }

    private StringBuilder findSmallestString(int l, int r, String s, StringBuilder[][] dp) {
        if (l == r){
            new StringBuilder().append(s.charAt(l));
        }
        if (l > r){
            return new StringBuilder();
        }
        if (dp[l][r] != null){
            return dp[l][r];
        }
        StringBuilder result = new StringBuilder().append(s.charAt(l));
        result.append(findSmallestString(l+1, r, s, dp));
        char ch1 = s.charAt(l);
        for(int j=l+1; j<= r; j++){
            char ch2 = s.charAt(j);
            boolean condition = ((ch1-'a')-(ch2-'a')+26)%26 == 1 || ((ch1-'a')-(ch2-'a')+26)%26 == 25;
            if (condition && findSmallestString(l+1, j-1, s, dp).length() == 0){
                StringBuilder temp = findSmallestString(j+1, r, s, dp);
                if (temp.compareTo(result) < 0){
                    result = temp;
                }
            }
        }
        return dp[l][r] = result;
    }
}
