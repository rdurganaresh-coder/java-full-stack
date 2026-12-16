package leetcode.math_bits.lc_0168_excel_sheet_column_title.java;

// Problem: Excel Sheet Column Title
// Approach 2/3: Video Solution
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
public class Solution0168_ExcelSheetColumnTitle_Approach2 {
    public String convertToTitle(int columnNumber) {
        StringBuilder res = new StringBuilder();

        while (columnNumber > 0) {
            columnNumber--;
            res.insert(0, (char) ((columnNumber % 26) + 'A'));
            columnNumber /= 26;
        }
        
        return res.toString();        
    }
}
