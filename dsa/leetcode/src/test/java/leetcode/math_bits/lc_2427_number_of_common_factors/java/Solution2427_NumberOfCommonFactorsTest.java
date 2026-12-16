package leetcode.math_bits.lc_2427_number_of_common_factors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2427_NumberOfCommonFactors}.
 * Problem: Number of Common Factors - https://leetcode.com/problems/number-of-common-factors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2427_NumberOfCommonFactorsTest {

    private final Solution2427_NumberOfCommonFactors solution = new Solution2427_NumberOfCommonFactors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 12, b = 6
        // Output: 4
        int a = 12;
        int b = 6;
        int expected = 4;

        int actual = solution.commonFactors(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 25, b = 30
        // Output: 2
        int a = 25;
        int b = 30;
        int expected = 2;

        int actual = solution.commonFactors(a, b);

        assertEquals(expected, actual);
    }
}
