package leetcode.strings.lc_2716_minimize_string_length.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2716_MinimizeStringLength}.
 * Problem: Minimize String Length - https://leetcode.com/problems/minimize-string-length/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2716_MinimizeStringLengthTest {

    private final Solution2716_MinimizeStringLength solution = new Solution2716_MinimizeStringLength();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaabc"
        // Output: 3
        String s = "aaabc";
        int expected = 3;

        int actual = solution.minimizedStringLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cbbd"
        // Output: 3
        String s = "cbbd";
        int expected = 3;

        int actual = solution.minimizedStringLength(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "baadccab"
        // Output: 4
        String s = "baadccab";
        int expected = 4;

        int actual = solution.minimizedStringLength(s);

        assertEquals(expected, actual);
    }
}
