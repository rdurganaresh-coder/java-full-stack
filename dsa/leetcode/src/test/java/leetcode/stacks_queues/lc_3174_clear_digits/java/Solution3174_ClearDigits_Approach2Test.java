package leetcode.stacks_queues.lc_3174_clear_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3174_ClearDigits_Approach2}.
 * Problem: Clear Digits - https://leetcode.com/problems/clear-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3174_ClearDigits_Approach2Test {

    private final Solution3174_ClearDigits_Approach2 solution = new Solution3174_ClearDigits_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc"
        // Output: "abc"
        String s = "abc";
        String expected = "abc";

        String actual = solution.clearDigits(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cb34"
        // Output: ""
        String s = "cb34";
        String expected = "";

        String actual = solution.clearDigits(s);

        assertEquals(expected, actual);
    }
}
