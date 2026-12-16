package leetcode.strings.lc_3498_reverse_degree_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3498_ReverseDegreeOfAString_Approach1}.
 * Problem: Reverse Degree of a String - https://leetcode.com/problems/reverse-degree-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3498_ReverseDegreeOfAString_Approach1Test {

    private final Solution3498_ReverseDegreeOfAString_Approach1 solution = new Solution3498_ReverseDegreeOfAString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc"
        // Output: 148
        String s = "abc";
        int expected = 148;

        int actual = solution.reverseDegree(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "zaza"
        // Output: 160
        String s = "zaza";
        int expected = 160;

        int actual = solution.reverseDegree(s);

        assertEquals(expected, actual);
    }
}
