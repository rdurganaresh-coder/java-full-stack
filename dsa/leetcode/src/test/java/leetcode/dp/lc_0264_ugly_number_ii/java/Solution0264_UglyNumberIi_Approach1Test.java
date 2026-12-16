package leetcode.dp.lc_0264_ugly_number_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0264_UglyNumberIi_Approach1}.
 * Problem: Ugly Number II - https://leetcode.com/problems/ugly-number-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0264_UglyNumberIi_Approach1Test {

    private final Solution0264_UglyNumberIi_Approach1 solution = new Solution0264_UglyNumberIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: 12
        int n = 10;
        int expected = 12;

        int actual = solution.nthUglyNumber(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 1
        int n = 1;
        int expected = 1;

        int actual = solution.nthUglyNumber(n);

        assertEquals(expected, actual);
    }
}
