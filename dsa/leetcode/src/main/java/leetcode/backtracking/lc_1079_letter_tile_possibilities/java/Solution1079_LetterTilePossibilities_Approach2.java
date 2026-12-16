package leetcode.backtracking.lc_1079_letter_tile_possibilities.java;

// Problem: Letter Tile Possibilities
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/letter-tile-possibilities/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1079 - Letter Tile Possibilities (Medium)
 *
 * You have n  tiles, where each tile has one letter tiles[i] printed on it.
 *
 * Return the number of possible non-empty sequences of letters you can make using the letters printed on
 * those tiles.
 *
 * Example 1:
 *
 * Input: tiles = "AAB"
 * Output: 8
 * Explanation: The possible sequences are "A", "B", "AA", "AB", "BA", "AAB", "ABA", "BAA".
 *
 * Example 2:
 *
 * Input: tiles = "AAABBC"
 * Output: 188
 *
 * Example 3:
 *
 * Input: tiles = "V"
 * Output: 1
 *
 * Constraints:
 *
 * - 1 <= tiles.length <= 7
 *
 * - tiles consists of uppercase English letters.
 */
public class Solution1079_LetterTilePossibilities_Approach2 {

    public int numTilePossibilities(String tiles) {
        // Track frequency of each uppercase letter (A-Z)
        int[] charCount = new int[26];
        for (char c : tiles.toCharArray()) {
            charCount[c - 'A']++;
        }

        // Find all possible sequences using character frequencies
        return findSequences(charCount);
    }

    private int findSequences(int[] charCount) {
        int totalCount = 0;

        // Try using each available character
        for (int pos = 0; pos < 26; pos++) {
            if (charCount[pos] == 0) {
                continue;
            }

            // Add current character and recurse
            totalCount++;
            charCount[pos]--;
            totalCount += findSequences(charCount);
            charCount[pos]++;
        }

        return totalCount;
    }
}
