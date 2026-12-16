package leetcode.matrix.lc_3529_count_cells_in_overlapping_horizontal_and_vertical_substrings.java;

// Problem: Count Cells in Overlapping Horizontal and Vertical Substrings
// Approach 2/3: KMP-Based Pattern Intersection Detection in 2D Wrapped Grid
// Source: https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3529 - Count Cells in Overlapping Horizontal and Vertical Substrings (Medium)
 *
 * You are given an m x n matrix grid consisting of characters and a string pattern.
 *
 * A horizontal substring is a contiguous sequence of characters read from left to right. If the end of a
 * row is reached before the substring is complete, it wraps to the first column of the next row and
 * continues as needed. You do not wrap from the bottom row back to the top.
 *
 * A vertical substring is a contiguous sequence of characters read from top to bottom. If the bottom of a
 * column is reached before the substring is complete, it wraps to the first row of the next column and
 * continues as needed. You do not wrap from the last column back to the first.
 *
 * Count the number of cells in the matrix that satisfy the following condition:
 *
 * - The cell must be part of at least one horizontal substring and at least one vertical substring, where
 * both substrings are equal to the given pattern.
 *
 * Return the count of these cells.
 *
 * Example 1:
 *
 * Input: grid =
 * [["a","a","c","c"],["b","b","b","c"],["a","a","b","a"],["c","a","a","c"],["a","a","b","a"]], pattern =
 * "abaca"
 *
 * Output: 1
 *
 * Explanation:
 *
 * The pattern "abaca" appears once as a horizontal substring (colored blue) and once as a vertical
 * substring (colored red), intersecting at one cell (colored purple).
 *
 * Example 2:
 *
 * Input: grid = [["c","a","a","a"],["a","a","b","a"],["b","b","a","a"],["a","a","b","a"]], pattern = "aba"
 *
 * Output: 4
 *
 * Explanation:
 *
 * The cells colored above are all part of at least one horizontal and one vertical substring matching the
 * pattern "aba".
 *
 * Example 3:
 *
 * Input: grid = [["a"]], pattern = "a"
 *
 * Output: 1
 *
 * Constraints:
 *
 * - m == grid.length
 *
 * - n == grid[i].length
 *
 * - 1 <= m, n <= 1000
 *
 * - 1 <= m * n <= 10^5
 *
 * - 1 <= pattern.length <= m * n
 *
 * - grid and pattern consist of only lowercase English letters.
 */
public class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2 {
    public int countCells(char[][] grid, String pattern) {
        int rows = grid.length;
        int cols = grid[0].length;
        int totalCells = rows * cols;
        int patternLength = pattern.length();

        // Build the full horizontal and vertical wrapped strings
        StringBuilder horizontalString = new StringBuilder();
        StringBuilder verticalString = new StringBuilder();

        // Horizontal wrap: left to right row-wise
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < cols; j++)
                horizontalString.append(grid[i][j]);

        // Vertical wrap: top to bottom column-wise
        for (int j = 0; j < cols; j++)
            for (int i = 0; i < rows; i++)
                verticalString.append(grid[i][j]);

        // Mark cells involved in horizontal and vertical pattern matches
        boolean[] horizontalMatches = markPatternMatches(horizontalString.toString(), pattern, totalCells, patternLength);
        boolean[] verticalMatches = markPatternMatches(verticalString.toString(), pattern, totalCells, patternLength);

        int result = 0;
        for (int linearIdx = 0; linearIdx < totalCells; linearIdx++) {
            int row = linearIdx / cols;
            int col = linearIdx % cols;

            // Compute vertical index for same cell in vertical flattened form
            int verticalIndex = col * rows + row;

            // Count if this cell is part of both a horizontal and vertical match
            if (horizontalMatches[linearIdx] && verticalMatches[verticalIndex]) {
                result++;
            }
        }

        return result;
    }

    // Returns a boolean array marking which indices are part of at least one match
    private boolean[] markPatternMatches(String text, String pattern, int totalCells, int patternLength) {
        boolean[] matchedCells = new boolean[totalCells];
        int[] diff = new int[totalCells + 2]; // Difference array for range marking

        // Find all pattern start positions using KMP
        List<Integer> patternStartPositions = kmpSearch(text, pattern);

        // Range update: mark each range of pattern match
        for (int start : patternStartPositions) {
            diff[start]++;
            if (start + patternLength < totalCells) {
                diff[start + patternLength]--;
            }
        }

        // Convert diff array to final matchedCells array using prefix sum
        int prefix = 0;
        for (int i = 0; i < totalCells; i++) {
            prefix += diff[i];
            matchedCells[i] = prefix > 0;
        }

        return matchedCells;
    }

    // KMP search algorithm to find all occurrences of pattern in text
    private List<Integer> kmpSearch(String text, String pattern) {
        int textLength = text.length(), patternLength = pattern.length();
        int[] lps = buildLPSArray(pattern);
        List<Integer> matchPositions = new ArrayList<>();

        for (int i = 0, j = 0; i < textLength;) {
            if (text.charAt(i) == pattern.charAt(j)) {
                i++;
                j++;
            }

            if (j == patternLength) {
                matchPositions.add(i - j);
                j = lps[j - 1]; // Use LPS to find next possible match
            } else if (i < textLength && text.charAt(i) != pattern.charAt(j)) {
                if (j > 0) {
                    j = lps[j - 1]; // Fallback in pattern
                } else {
                    i++; // Move to next character in text
                }
            }
        }

        return matchPositions;
    }

    // Build Longest Prefix Suffix (LPS) array for KMP
    private int[] buildLPSArray(String pattern) {
        int patternLength = pattern.length();
        int[] lps = new int[patternLength];
        int len = 0;

        for (int i = 1; i < patternLength;) {
            if (pattern.charAt(i) == pattern.charAt(len)) {
                lps[i++] = ++len;
            } else if (len != 0) {
                len = lps[len - 1]; // Fallback in prefix
            } else {
                lps[i++] = 0;
            }
        }

        return lps;
    }
}
