package leetcode.math_bits.lc_0868_binary_gap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0868_BinaryGap_Approach2}.
 * Problem: Binary Gap - https://leetcode.com/problems/binary-gap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0868_BinaryGap_Approach2Test {

    private final Solution0868_BinaryGap_Approach2 solution = new Solution0868_BinaryGap_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 22
        // Output: 2
        int N = 22;
        int expected = 2;

        int actual = solution.binaryGap(N);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 8
        // Output: 0
        int N = 8;
        int expected = 0;

        int actual = solution.binaryGap(N);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5
        // Output: 2
        int N = 5;
        int expected = 2;

        int actual = solution.binaryGap(N);

        assertEquals(expected, actual);
    }
}
