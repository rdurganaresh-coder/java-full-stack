package leetcode.binary_search.lc_0400_nth_digit.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0400_NthDigit_Approach1}.
 * Problem: Nth Digit - https://leetcode.com/problems/nth-digit/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0400_NthDigit_Approach1Test {

    private final Solution0400_NthDigit_Approach1 solution = new Solution0400_NthDigit_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 3
        int n = 3;
        int expected = 3;

        int actual = solution.findNthDigit(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 11
        // Output: 0
        int n = 11;
        int expected = 0;

        int actual = solution.findNthDigit(n);

        assertEquals(expected, actual);
    }
}
