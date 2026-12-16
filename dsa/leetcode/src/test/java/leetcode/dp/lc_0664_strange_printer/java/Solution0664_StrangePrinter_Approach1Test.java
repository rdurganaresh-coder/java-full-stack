package leetcode.dp.lc_0664_strange_printer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0664_StrangePrinter_Approach1}.
 * Problem: Strange Printer - https://leetcode.com/problems/strange-printer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0664_StrangePrinter_Approach1Test {

    private final Solution0664_StrangePrinter_Approach1 solution = new Solution0664_StrangePrinter_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaabbb"
        // Output: 2
        String s = "aaabbb";
        int expected = 2;

        int actual = solution.strangePrinter(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aba"
        // Output: 2
        String s = "aba";
        int expected = 2;

        int actual = solution.strangePrinter(s);

        assertEquals(expected, actual);
    }
}
