package leetcode.strings.lc_1790_check_if_one_string_swap_can_make_strings_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3}.
 * Problem: Check if One String Swap Can Make Strings Equal - https://leetcode.com/problems/check-if-one-string-swap-can-make-strings-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3Test {

    private final Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3 solution = new Solution1790_CheckIfOneStringSwapCanMakeStringsEqual_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s1 = "bank", s2 = "kanb"
        // Output: true
        String s1 = "bank";
        String s2 = "kanb";
        boolean expected = true;

        boolean actual = solution.areAlmostEqual(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s1 = "attack", s2 = "defend"
        // Output: false
        String s1 = "attack";
        String s2 = "defend";
        boolean expected = false;

        boolean actual = solution.areAlmostEqual(s1, s2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s1 = "kelb", s2 = "kelb"
        // Output: true
        String s1 = "kelb";
        String s2 = "kelb";
        boolean expected = true;

        boolean actual = solution.areAlmostEqual(s1, s2);

        assertEquals(expected, actual);
    }
}
