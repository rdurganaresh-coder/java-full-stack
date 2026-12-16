package leetcode.math_bits.lc_0171_excel_sheet_column_number.java;

// Problem: Excel Sheet Column Number
// Approach 2/2: CPP / JAVA / PYTHON ||🫅Math ||👍100% beats ||😊easy to understand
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
public class Solution0171_ExcelSheetColumnNumber_Approach2 {
    public int titleToNumber(String columnTitle) {
        int result = 0;
        for (int i = 0; i < columnTitle.length(); i++) {
            result = result * 26 + (columnTitle.charAt(i) - 'A' + 1);
        }
        return result;
    }
}
