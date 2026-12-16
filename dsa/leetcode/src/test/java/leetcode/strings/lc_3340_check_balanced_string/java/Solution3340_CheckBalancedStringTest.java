package leetcode.strings.lc_3340_check_balanced_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3340_CheckBalancedString}.
 * Problem: Check Balanced String - https://leetcode.com/problems/check-balanced-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3340_CheckBalancedStringTest {

    private final Solution3340_CheckBalancedString solution = new Solution3340_CheckBalancedString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "1234"
        // Output: false
        String num = "1234";
        boolean expected = false;

        boolean actual = solution.isBalanced(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "24123"
        // Output: true
        String num = "24123";
        boolean expected = true;

        boolean actual = solution.isBalanced(num);

        assertEquals(expected, actual);
    }
}
