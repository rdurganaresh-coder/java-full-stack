package leetcode.strings.lc_1556_thousand_separator.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1556_ThousandSeparator}.
 * Problem: Thousand Separator - https://leetcode.com/problems/thousand-separator/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1556_ThousandSeparatorTest {

    private final Solution1556_ThousandSeparator solution = new Solution1556_ThousandSeparator();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 987
        // Output: "987"
        int n = 987;
        String expected = "987";

        String actual = solution.thousandSeparator(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1234
        // Output: "1.234"
        int n = 1234;
        String expected = "1.234";

        String actual = solution.thousandSeparator(n);

        assertEquals(expected, actual);
    }
}
