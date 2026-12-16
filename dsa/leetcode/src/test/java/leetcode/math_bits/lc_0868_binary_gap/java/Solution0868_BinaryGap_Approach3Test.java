package leetcode.math_bits.lc_0868_binary_gap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0868_BinaryGap_Approach3}.
 * Problem: Binary Gap - https://leetcode.com/problems/binary-gap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0868_BinaryGap_Approach3Test {

    private final Solution0868_BinaryGap_Approach3 solution = new Solution0868_BinaryGap_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 22
        // Output: 2
        int n = 22;
        int expected = 2;

        int actual = solution.binaryGap(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 8
        // Output: 0
        int n = 8;
        int expected = 0;

        int actual = solution.binaryGap(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5
        // Output: 2
        int n = 5;
        int expected = 2;

        int actual = solution.binaryGap(n);

        assertEquals(expected, actual);
    }
}
