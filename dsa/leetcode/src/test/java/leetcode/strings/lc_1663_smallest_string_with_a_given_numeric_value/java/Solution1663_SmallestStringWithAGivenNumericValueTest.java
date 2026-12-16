package leetcode.strings.lc_1663_smallest_string_with_a_given_numeric_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1663_SmallestStringWithAGivenNumericValue}.
 * Problem: Smallest String With A Given Numeric Value - https://leetcode.com/problems/smallest-string-with-a-given-numeric-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1663_SmallestStringWithAGivenNumericValueTest {

    private final Solution1663_SmallestStringWithAGivenNumericValue solution = new Solution1663_SmallestStringWithAGivenNumericValue();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 27
        // Output: "aay"
        int n = 3;
        int k = 27;
        String expected = "aay";

        String actual = solution.getSmallestString(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, k = 73
        // Output: "aaszz"
        int n = 5;
        int k = 73;
        String expected = "aaszz";

        String actual = solution.getSmallestString(n, k);

        assertEquals(expected, actual);
    }
}
