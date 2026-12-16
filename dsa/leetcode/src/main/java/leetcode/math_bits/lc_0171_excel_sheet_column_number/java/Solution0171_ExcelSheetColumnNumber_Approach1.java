package leetcode.math_bits.lc_0171_excel_sheet_column_number.java;

// Problem: Excel Sheet Column Number
// Approach 1/2: Excel Base-26 Magic Explained (Very Easy) ⚡
// Source: https://leetcode.com/problems/excel-sheet-column-number/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #171 - Excel Sheet Column Number (Easy)
 *
 * Given a string columnTitle that represents the column title as appears in an Excel sheet, return its
 * corresponding column number.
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
 * Input: columnTitle = "A"
 * Output: 1
 *
 * Example 2:
 *
 * Input: columnTitle = "AB"
 * Output: 28
 *
 * Example 3:
 *
 * Input: columnTitle = "ZY"
 * Output: 701
 *
 * Constraints:
 *
 * - 1 <= columnTitle.length <= 7
 *
 * - columnTitle consists only of uppercase English letters.
 *
 * - columnTitle is in the range ["A", "FXSHRXW"].
 */
public class Solution0171_ExcelSheetColumnNumber_Approach1 {
    public int titleToNumber(String columnTitle) {
        long ans = 0;

        // Same idea as decimal parsing, but base is 26.
        for (int i = 0; i < columnTitle.length(); i++) {
            char ch = columnTitle.charAt(i);
            ans = ans * 26 + (ch - 'A' + 1);
        }

        return (int) ans;
    }
}
