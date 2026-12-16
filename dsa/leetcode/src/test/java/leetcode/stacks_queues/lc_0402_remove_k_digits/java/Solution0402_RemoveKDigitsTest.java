package leetcode.stacks_queues.lc_0402_remove_k_digits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0402_RemoveKDigits}.
 * Problem: Remove K Digits - https://leetcode.com/problems/remove-k-digits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0402_RemoveKDigitsTest {

    private final Solution0402_RemoveKDigits solution = new Solution0402_RemoveKDigits();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "1432219", k = 3
        // Output: "1219"
        String num = "1432219";
        int k = 3;
        String expected = "1219";

        String actual = solution.removeKdigits(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "10200", k = 1
        // Output: "200"
        String num = "10200";
        int k = 1;
        String expected = "200";

        String actual = solution.removeKdigits(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "10", k = 2
        // Output: "0"
        String num = "10";
        int k = 2;
        String expected = "0";

        String actual = solution.removeKdigits(num, k);

        assertEquals(expected, actual);
    }
}
