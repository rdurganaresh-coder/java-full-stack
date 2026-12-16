package leetcode.dp.lc_0072_edit_distance.java;

// Problem: Edit Distance
// Approach 1/2: 【Video】Edit Distance Explained: Insert, Delete, or Replace?
// Source: https://leetcode.com/problems/edit-distance/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #72 - Edit Distance (Medium)
 *
 * Given two strings word1 and word2, return the minimum number of operations required to convert word1 to word2.
 *
 * You have the following three operations permitted on a word:
 *
 * - Insert a character
 *
 * - Delete a character
 *
 * - Replace a character
 *
 * Example 1:
 *
 * Input: word1 = "horse", word2 = "ros"
 * Output: 3
 * Explanation:
 * horse -> rorse (replace 'h' with 'r')
 * rorse -> rose (remove 'r')
 * rose -> ros (remove 'e')
 *
 * Example 2:
 *
 * Input: word1 = "intention", word2 = "execution"
 * Output: 5
 * Explanation:
 * intention -> inention (remove 't')
 * inention -> enention (replace 'i' with 'e')
 * enention -> exention (replace 'n' with 'x')
 * exention -> exection (replace 'n' with 'c')
 * exection -> execution (insert 'u')
 *
 * Constraints:
 *
 * - 0 <= word1.length, word2.length <= 500
 *
 * - word1 and word2 consist of lowercase English letters.
 */
public class Solution0072_EditDistance_Approach1 {
    public int minDistance(String word1, String word2) {
        int[][] cache = new int[word1.length() + 1][word2.length() + 1];

        for (int i = 0; i <= word1.length(); i++) {
            for (int j = 0; j <= word2.length(); j++) {
                cache[i][j] = -1;
            }
        }

        return dp(word1, word2, word1.length(), word2.length(), cache);      
    }

    private int dp(String word1, String word2, int i, int j, int[][] cache) {
        if (i == 0) return j;
        if (j == 0) return i;
        if (cache[i][j] != -1) return cache[i][j];

        if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
            cache[i][j] = dp(word1, word2, i - 1, j - 1, cache);
        } else {
            cache[i][j] = 1 + Math.min(
                dp(word1, word2, i - 1, j, cache),        // Delete
                Math.min(
                    dp(word1, word2, i, j - 1, cache),    // Insert
                    dp(word1, word2, i - 1, j - 1, cache) // Replace
                )
            );
        }

        return cache[i][j];
    }   
}
