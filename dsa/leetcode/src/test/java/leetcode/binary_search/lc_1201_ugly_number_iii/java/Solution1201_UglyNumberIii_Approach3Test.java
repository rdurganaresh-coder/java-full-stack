package leetcode.binary_search.lc_1201_ugly_number_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1201_UglyNumberIii_Approach3}.
 * Problem: Ugly Number III - https://leetcode.com/problems/ugly-number-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1201_UglyNumberIii_Approach3Test {

    private final Solution1201_UglyNumberIii_Approach3 solution = new Solution1201_UglyNumberIii_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, a = 2, b = 3, c = 5
        // Output: 4
        int n = 3;
        int a = 2;
        int b = 3;
        int c = 5;
        int expected = 4;

        int actual = solution.nthUglyNumber(n, a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, a = 2, b = 3, c = 4
        // Output: 6
        int n = 4;
        int a = 2;
        int b = 3;
        int c = 4;
        int expected = 6;

        int actual = solution.nthUglyNumber(n, a, b, c);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, a = 2, b = 11, c = 13
        // Output: 10
        int n = 5;
        int a = 2;
        int b = 11;
        int c = 13;
        int expected = 10;

        int actual = solution.nthUglyNumber(n, a, b, c);

        assertEquals(expected, actual);
    }
}
