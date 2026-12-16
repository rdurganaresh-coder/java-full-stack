package leetcode.strings.lc_0520_detect_capital.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0520_DetectCapital}.
 * Problem: Detect Capital - https://leetcode.com/problems/detect-capital/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0520_DetectCapitalTest {

    private final Solution0520_DetectCapital solution = new Solution0520_DetectCapital();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "USA"
        // Output: true
        String word = "USA";
        boolean expected = true;

        boolean actual = solution.detectCapitalUse(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "FlaG"
        // Output: false
        String word = "FlaG";
        boolean expected = false;

        boolean actual = solution.detectCapitalUse(word);

        assertEquals(expected, actual);
    }
}
