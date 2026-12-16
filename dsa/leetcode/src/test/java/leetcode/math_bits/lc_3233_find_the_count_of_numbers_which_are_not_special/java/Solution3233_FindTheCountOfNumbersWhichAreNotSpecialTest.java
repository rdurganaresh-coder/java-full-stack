package leetcode.math_bits.lc_3233_find_the_count_of_numbers_which_are_not_special.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3233_FindTheCountOfNumbersWhichAreNotSpecial}.
 * Problem: Find the Count of Numbers Which Are Not Special - https://leetcode.com/problems/find-the-count-of-numbers-which-are-not-special/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3233_FindTheCountOfNumbersWhichAreNotSpecialTest {

    private final Solution3233_FindTheCountOfNumbersWhichAreNotSpecial solution = new Solution3233_FindTheCountOfNumbersWhichAreNotSpecial();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  l = 5, r = 7
        // Output: 3
        int l = 5;
        int r = 7;
        int expected = 3;

        int actual = solution.nonSpecialCount(l, r);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  l = 4, r = 16
        // Output: 11
        int l = 4;
        int r = 16;
        int expected = 11;

        int actual = solution.nonSpecialCount(l, r);

        assertEquals(expected, actual);
    }
}
