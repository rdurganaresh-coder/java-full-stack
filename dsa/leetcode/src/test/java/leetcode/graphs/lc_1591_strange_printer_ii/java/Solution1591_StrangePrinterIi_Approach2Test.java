package leetcode.graphs.lc_1591_strange_printer_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1591_StrangePrinterIi_Approach2}.
 * Problem: Strange Printer II - https://leetcode.com/problems/strange-printer-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1591_StrangePrinterIi_Approach2Test {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  targetGrid = [[1,1,1,1],[1,2,2,1],[1,2,2,1],[1,1,1,1]]
        // Output: true
        int[][] targetGrid = new int[][]{{1, 1, 1, 1}, {1, 2, 2, 1}, {1, 2, 2, 1}, {1, 1, 1, 1}};
        boolean expected = true;

        boolean actual = Solution1591_StrangePrinterIi_Approach2.isPrintable(targetGrid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  targetGrid = [[1,1,1,1],[1,1,3,3],[1,1,3,4],[5,5,1,4]]
        // Output: true
        int[][] targetGrid = new int[][]{{1, 1, 1, 1}, {1, 1, 3, 3}, {1, 1, 3, 4}, {5, 5, 1, 4}};
        boolean expected = true;

        boolean actual = Solution1591_StrangePrinterIi_Approach2.isPrintable(targetGrid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  targetGrid = [[1,2,1],[2,1,2],[1,2,1]]
        // Output: false
        int[][] targetGrid = new int[][]{{1, 2, 1}, {2, 1, 2}, {1, 2, 1}};
        boolean expected = false;

        boolean actual = Solution1591_StrangePrinterIi_Approach2.isPrintable(targetGrid);

        assertEquals(expected, actual);
    }
}
