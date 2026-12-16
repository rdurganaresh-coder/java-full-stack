package leetcode.strings.lc_1507_reformat_date.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1507_ReformatDate}.
 * Problem: Reformat Date - https://leetcode.com/problems/reformat-date/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1507_ReformatDateTest {

    private final Solution1507_ReformatDate solution = new Solution1507_ReformatDate();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  date = "20th Oct 2052"
        // Output: "2052-10-20"
        String date = "20th Oct 2052";
        String expected = "2052-10-20";

        String actual = solution.reformatDate(date);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  date = "6th Jun 1933"
        // Output: "1933-06-06"
        String date = "6th Jun 1933";
        String expected = "1933-06-06";

        String actual = solution.reformatDate(date);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  date = "26th May 1960"
        // Output: "1960-05-26"
        String date = "26th May 1960";
        String expected = "1960-05-26";

        String actual = solution.reformatDate(date);

        assertEquals(expected, actual);
    }
}
