package leetcode.dp.lc_0664_strange_printer.java;

// Problem: Strange Printer
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/strange-printer/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #664 - Strange Printer (Hard)
 *
 * There is a strange printer with the following two special properties:
 *
 * - The printer can only print a sequence of the same character each time.
 *
 * - At each turn, the printer can print new characters starting from and ending at any place and will cover
 * the original existing characters.
 *
 * Given a string s, return the minimum number of turns the printer needed to print it.
 *
 * Example 1:
 *
 * Input: s = "aaabbb"
 * Output: 2
 * Explanation: Print "aaa" first and then print "bbb".
 *
 * Example 2:
 *
 * Input: s = "aba"
 * Output: 2
 * Explanation: Print "aaa" first and then print "b" from the second place of the string, which will cover
 * the existing character 'a'.
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consists of lowercase English letters.
 */
public class Solution0664_StrangePrinter_Approach2 {

    public int strangePrinter(String s) {
        // Preprocess the string to remove consecutive duplicate characters
        s = removeDuplicates(s);

        int n = s.length();

        // dp[i][j] represents the minimum number of turns to print s[i] to s[j]
        int[][] minTurns = new int[n][n];

        // Initialize base case
        for (int i = 0; i < n; i++) {
            // It takes 1 turn to print a single character
            minTurns[i][i] = 1;
        }

        // Fill the dp table
        for (int length = 2; length <= n; length++) {
            for (int start = 0; start + length - 1 < n; start++) {
                int end = start + length - 1;

                // Initialize with worst case: print each character separately
                minTurns[start][end] = length;

                // Try all possible splits and find the minimum
                for (int split = 0; split < length - 1; split++) {
                    int totalTurns =
                        minTurns[start][start + split] +
                        minTurns[start + split + 1][end];

                    // If the characters at the split and end match, we can save one turn
                    if (s.charAt(start + split) == s.charAt(end)) {
                        totalTurns--;
                    }

                    minTurns[start][end] = Math.min(
                        minTurns[start][end],
                        totalTurns
                    );
                }
            }
        }

        // Return the minimum turns needed to print the entire string
        return minTurns[0][n - 1];
    }

    private String removeDuplicates(String s) {
        StringBuilder uniqueChars = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            char currentChar = s.charAt(i);
            uniqueChars.append(currentChar);
            // Skip all consecutive occurrences of the current character
            while (i < s.length() && s.charAt(i) == currentChar) {
                i++;
            }
        }
        return uniqueChars.toString();
    }
}
