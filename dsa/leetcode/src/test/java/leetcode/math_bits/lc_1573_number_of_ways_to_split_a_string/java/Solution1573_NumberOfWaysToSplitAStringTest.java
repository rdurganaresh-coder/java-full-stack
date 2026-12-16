package leetcode.math_bits.lc_1573_number_of_ways_to_split_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1573_NumberOfWaysToSplitAString}.
 * Problem: Number of Ways to Split a String - https://leetcode.com/problems/number-of-ways-to-split-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1573_NumberOfWaysToSplitAStringTest {

    private final Solution1573_NumberOfWaysToSplitAString solution = new Solution1573_NumberOfWaysToSplitAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "10101"
        // Output: 4
        String s = "10101";
        int expected = 4;

        int actual = solution.numWays(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "1001"
        // Output: 0
        String s = "1001";
        int expected = 0;

        int actual = solution.numWays(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "0000"
        // Output: 3
        String s = "0000";
        int expected = 3;

        int actual = solution.numWays(s);

        assertEquals(expected, actual);
    }
}
