package leetcode.dp.lc_2430_maximum_deletions_on_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2430_MaximumDeletionsOnAString}.
 * Problem: Maximum Deletions on a String - https://leetcode.com/problems/maximum-deletions-on-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2430_MaximumDeletionsOnAStringTest {

    private final Solution2430_MaximumDeletionsOnAString solution = new Solution2430_MaximumDeletionsOnAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcabcdabc"
        // Output: 2
        String s = "abcabcdabc";
        int expected = 2;

        int actual = solution.deleteString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aaabaab"
        // Output: 4
        String s = "aaabaab";
        int expected = 4;

        int actual = solution.deleteString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aaaaa"
        // Output: 5
        String s = "aaaaa";
        int expected = 5;

        int actual = solution.deleteString(s);

        assertEquals(expected, actual);
    }
}
