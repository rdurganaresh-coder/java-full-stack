package leetcode.strings.lc_0006_zigzag_conversion.java;

// Problem: Zigzag Conversion
// Approach 1/3: 【Video】Two points to solve the question
// Source: https://leetcode.com/problems/zigzag-conversion/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #6 - Zigzag Conversion (Medium)
 *
 * The string "PAYPALISHIRING" is written in a zigzag pattern on a given number of rows like this: (you may
 * want to display this pattern in a fixed font for better legibility)
 *
 * P   A   H   N
 * A P L S I I G
 * Y   I   R
 *
 * And then read line by line: "PAHNAPLSIIGYIR"
 *
 * Write the code that will take a string and make this conversion given a number of rows:
 *
 * string convert(string s, int numRows);
 *
 * Example 1:
 *
 * Input: s = "PAYPALISHIRING", numRows = 3
 * Output: "PAHNAPLSIIGYIR"
 *
 * Example 2:
 *
 * Input: s = "PAYPALISHIRING", numRows = 4
 * Output: "PINALSIGYAHRPI"
 * Explanation:
 * P     I    N
 * A   L S  I G
 * Y A   H R
 * P     I
 *
 * Example 3:
 *
 * Input: s = "A", numRows = 1
 * Output: "A"
 *
 * Constraints:
 *
 * - 1 <= s.length <= 1000
 *
 * - s consists of English letters (lower-case and upper-case), ',' and '.'.
 *
 * - 1 <= numRows <= 1000
 */
public class Solution0006_ZigzagConversion_Approach1 {
    public String convert(String s, int numRows) {
       if (numRows == 1 || numRows >= s.length()) {
            return s;
        }

        int idx = 0, d = 1;
        List<Character>[] rows = new ArrayList[numRows];
        for (int i = 0; i < numRows; i++) {
            rows[i] = new ArrayList<>();
        }

        for (char c : s.toCharArray()) {
            rows[idx].add(c);
            if (idx == 0) {
                d = 1;
            } else if (idx == numRows - 1) {
                d = -1;
            }
            idx += d;
        }

        StringBuilder result = new StringBuilder();
        for (List<Character> row : rows) {
            for (char c : row) {
                result.append(c);
            }
        }

        return result.toString();        
    }
}
