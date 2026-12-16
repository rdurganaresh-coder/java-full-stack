package leetcode.strings.lc_1433_check_if_a_string_can_break_another_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1433_CheckIfAStringCanBreakAnotherString}.
 * Problem: Check If a String Can Break Another String - https://leetcode.com/problems/check-if-a-string-can-break-another-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1433_CheckIfAStringCanBreakAnotherStringTest {

    private final Solution1433_CheckIfAStringCanBreakAnotherString solution = new Solution1433_CheckIfAStringCanBreakAnotherString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "abc", s2 = "xya"
        // Output: true
        String s1 = "abc";
        String s2 = "xya";
        boolean expected = true;

        boolean actual = solution.checkIfCanBreak(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "abe", s2 = "acd"
        // Output: false
        String s1 = "abe";
        String s2 = "acd";
        boolean expected = false;

        boolean actual = solution.checkIfCanBreak(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s1 = "leetcodee", s2 = "interview"
        // Output: true
        String s1 = "leetcodee";
        String s2 = "interview";
        boolean expected = true;

        boolean actual = solution.checkIfCanBreak(s1, s2);

        assertEquals(expected, actual);
    }
}
