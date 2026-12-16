package leetcode.strings.lc_0709_to_lower_case.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0709_ToLowerCase}.
 * Problem: To Lower Case - https://leetcode.com/problems/to-lower-case/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0709_ToLowerCaseTest {

    private final Solution0709_ToLowerCase solution = new Solution0709_ToLowerCase();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "Hello"
        // Output: "hello"
        String s = "Hello";
        String expected = "hello";

        String actual = solution.toLowerCase(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "here"
        // Output: "here"
        String s = "here";
        String expected = "here";

        String actual = solution.toLowerCase(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "LOVELY"
        // Output: "lovely"
        String s = "LOVELY";
        String expected = "lovely";

        String actual = solution.toLowerCase(s);

        assertEquals(expected, actual);
    }
}
