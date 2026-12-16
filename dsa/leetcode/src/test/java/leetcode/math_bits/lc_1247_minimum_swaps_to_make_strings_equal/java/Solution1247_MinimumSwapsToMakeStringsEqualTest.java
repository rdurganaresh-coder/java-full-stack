package leetcode.math_bits.lc_1247_minimum_swaps_to_make_strings_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1247_MinimumSwapsToMakeStringsEqual}.
 * Problem: Minimum Swaps to Make Strings Equal - https://leetcode.com/problems/minimum-swaps-to-make-strings-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1247_MinimumSwapsToMakeStringsEqualTest {

    private final Solution1247_MinimumSwapsToMakeStringsEqual solution = new Solution1247_MinimumSwapsToMakeStringsEqual();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "xx", s2 = "yy"
        // Output: 1
        String s1 = "xx";
        String s2 = "yy";
        int expected = 1;

        int actual = solution.minimumSwap(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "xy", s2 = "yx"
        // Output: 2
        String s1 = "xy";
        String s2 = "yx";
        int expected = 2;

        int actual = solution.minimumSwap(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s1 = "xx", s2 = "xy"
        // Output: -1
        String s1 = "xx";
        String s2 = "xy";
        int expected = -1;

        int actual = solution.minimumSwap(s1, s2);

        assertEquals(expected, actual);
    }
}
