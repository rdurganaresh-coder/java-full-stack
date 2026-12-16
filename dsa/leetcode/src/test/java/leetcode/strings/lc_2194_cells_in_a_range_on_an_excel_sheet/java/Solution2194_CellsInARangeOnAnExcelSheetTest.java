package leetcode.strings.lc_2194_cells_in_a_range_on_an_excel_sheet.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2194_CellsInARangeOnAnExcelSheet}.
 * Problem: Cells in a Range on an Excel Sheet - https://leetcode.com/problems/cells-in-a-range-on-an-excel-sheet/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2194_CellsInARangeOnAnExcelSheetTest {

    private final Solution2194_CellsInARangeOnAnExcelSheet solution = new Solution2194_CellsInARangeOnAnExcelSheet();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "K1:L2"
        // Output: ["K1","K2","L1","L2"]
        String s = "K1:L2";
        List<String> expected = List.of("K1", "K2", "L1", "L2");

        List<String> actual = solution.cellsInRange(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "A1:F1"
        // Output: ["A1","B1","C1","D1","E1","F1"]
        String s = "A1:F1";
        List<String> expected = List.of("A1", "B1", "C1", "D1", "E1", "F1");

        List<String> actual = solution.cellsInRange(s);

        assertEquals(expected, actual);
    }
}
