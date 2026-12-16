package leetcode.math_bits.lc_0389_find_the_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0389_FindTheDifference}.
 * Problem: Find the Difference - https://leetcode.com/problems/find-the-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0389_FindTheDifferenceTest {

    private final Solution0389_FindTheDifference solution = new Solution0389_FindTheDifference();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcd", t = "abcde"
        // Output: "e"
        String s = "abcd";
        String t = "abcde";
        char expected = 'e';

        char actual = solution.findTheDifference(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "", t = "y"
        // Output: "y"
        String s = "";
        String t = "y";
        char expected = 'y';

        char actual = solution.findTheDifference(s, t);

        assertEquals(expected, actual);
    }
}
