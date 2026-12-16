package leetcode.math_bits.lc_0168_excel_sheet_column_title.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0168_ExcelSheetColumnTitle_Approach1}.
 * Problem: Excel Sheet Column Title - https://leetcode.com/problems/excel-sheet-column-title/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0168_ExcelSheetColumnTitle_Approach1Test {

    private final Solution0168_ExcelSheetColumnTitle_Approach1 solution = new Solution0168_ExcelSheetColumnTitle_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  columnNumber = 1
        // Output: "A"
        int columnNumber = 1;
        String expected = "A";

        String actual = solution.convertToTitle(columnNumber);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  columnNumber = 28
        // Output: "AB"
        int columnNumber = 28;
        String expected = "AB";

        String actual = solution.convertToTitle(columnNumber);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  columnNumber = 701
        // Output: "ZY"
        int columnNumber = 701;
        String expected = "ZY";

        String actual = solution.convertToTitle(columnNumber);

        assertEquals(expected, actual);
    }
}
