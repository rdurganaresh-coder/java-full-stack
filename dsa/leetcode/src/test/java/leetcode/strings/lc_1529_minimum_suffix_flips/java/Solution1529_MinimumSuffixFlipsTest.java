package leetcode.strings.lc_1529_minimum_suffix_flips.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1529_MinimumSuffixFlips}.
 * Problem: Minimum Suffix Flips - https://leetcode.com/problems/minimum-suffix-flips/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1529_MinimumSuffixFlipsTest {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = "10111"
        // Output: 3
        String target = "10111";
        int expected = 3;

        int actual = Solution1529_MinimumSuffixFlips.minFlips(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = "101"
        // Output: 3
        String target = "101";
        int expected = 3;

        int actual = Solution1529_MinimumSuffixFlips.minFlips(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = "00000"
        // Output: 0
        String target = "00000";
        int expected = 0;

        int actual = Solution1529_MinimumSuffixFlips.minFlips(target);

        assertEquals(expected, actual);
    }
}
