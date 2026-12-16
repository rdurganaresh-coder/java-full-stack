package leetcode.strings.lc_0434_number_of_segments_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0434_NumberOfSegmentsInAString_Approach1}.
 * Problem: Number of Segments in a String - https://leetcode.com/problems/number-of-segments-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0434_NumberOfSegmentsInAString_Approach1Test {

    private final Solution0434_NumberOfSegmentsInAString_Approach1 solution = new Solution0434_NumberOfSegmentsInAString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "Hello, my name is John"
        // Output: 5
        String s = "Hello, my name is John";
        int expected = 5;

        int actual = solution.countSegments(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "Hello"
        // Output: 1
        String s = "Hello";
        int expected = 1;

        int actual = solution.countSegments(s);

        assertEquals(expected, actual);
    }
}
