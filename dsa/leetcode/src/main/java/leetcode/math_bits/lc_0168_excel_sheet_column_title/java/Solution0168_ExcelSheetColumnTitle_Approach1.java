package leetcode.math_bits.lc_0168_excel_sheet_column_title.java;

// Problem: Excel Sheet Column Title
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/excel-sheet-column-title/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #168 - Excel Sheet Column Title (Easy)
 *
 * Given an integer columnNumber, return its corresponding column title as it appears in an Excel sheet.
 *
 * For example:
 *
 * A -> 1
 * B -> 2
 * C -> 3
 * ...
 * Z -> 26
 * AA -> 27
 * AB -> 28
 * ...
 *
 * Example 1:
 *
 * Input: columnNumber = 1
 * Output: "A"
 *
 * Example 2:
 *
 * Input: columnNumber = 28
 * Output: "AB"
 *
 * Example 3:
 *
 * Input: columnNumber = 701
 * Output: "ZY"
 *
 * Constraints:
 *
 * - 1 <= columnNumber <= 2^31 - 1
 */
public class Solution0168_ExcelSheetColumnTitle_Approach1 {
    public String convertToTitle(int columnNumber) {
        StringBuilder ans = new StringBuilder();

        while (columnNumber > 0) {
            columnNumber--;
            // Get the last character and append it at the end of the string.
            ans.append((char) (((columnNumber) % 26) + 'A'));
            columnNumber = (columnNumber) / 26;
        }

        // Reverse it, as we appended characters in reverse order.
        return ans.reverse().toString();
    }
}
