package leetcode.math_bits.lc_0168_excel_sheet_column_title.java;

// Problem: Excel Sheet Column Title
// Approach 3/3: NeetCode Optimal Java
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
public class Solution0168_ExcelSheetColumnTitle_Approach3 {
    public String convertToTitle(int columnNumber) {
        Map<Integer, Character> map = new HashMap<>();
        char c = 'A';

        for (int i = 1; i <= 26; i++) {
            map.put(i, c);
            c++;
        }

        StringBuilder res = new StringBuilder();

        while (columnNumber > 0) {
            int r = (columnNumber - 1) % 26;
            res.insert(0, map.get(r + 1));
            columnNumber = (columnNumber - 1) / 26;
        }

        return res.toString();
    }
}
