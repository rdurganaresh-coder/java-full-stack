package leetcode.math_bits.lc_0171_excel_sheet_column_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0171_ExcelSheetColumnNumber_Approach1}.
 * Problem: Excel Sheet Column Number - https://leetcode.com/problems/excel-sheet-column-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0171_ExcelSheetColumnNumber_Approach1Test {

    private final Solution0171_ExcelSheetColumnNumber_Approach1 solution = new Solution0171_ExcelSheetColumnNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  columnTitle = "A"
        // Output: 1
        String columnTitle = "A";
        int expected = 1;

        int actual = solution.titleToNumber(columnTitle);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  columnTitle = "AB"
        // Output: 28
        String columnTitle = "AB";
        int expected = 28;

        int actual = solution.titleToNumber(columnTitle);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  columnTitle = "ZY"
        // Output: 701
        String columnTitle = "ZY";
        int expected = 701;

        int actual = solution.titleToNumber(columnTitle);

        assertEquals(expected, actual);
    }
}
