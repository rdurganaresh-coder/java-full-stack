package leetcode.dp.lc_0926_flip_string_to_monotone_increasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0926_FlipStringToMonotoneIncreasing}.
 * Problem: Flip String to Monotone Increasing - https://leetcode.com/problems/flip-string-to-monotone-increasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0926_FlipStringToMonotoneIncreasingTest {

    private final Solution0926_FlipStringToMonotoneIncreasing solution = new Solution0926_FlipStringToMonotoneIncreasing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "00110"
        // Output: 1
        String s = "00110";
        int expected = 1;

        int actual = solution.minFlipsMonoIncr(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "010110"
        // Output: 2
        String s = "010110";
        int expected = 2;

        int actual = solution.minFlipsMonoIncr(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "00011000"
        // Output: 2
        String s = "00011000";
        int expected = 2;

        int actual = solution.minFlipsMonoIncr(s);

        assertEquals(expected, actual);
    }
}
