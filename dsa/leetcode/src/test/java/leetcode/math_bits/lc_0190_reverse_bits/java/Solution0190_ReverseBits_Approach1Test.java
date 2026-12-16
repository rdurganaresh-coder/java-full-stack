package leetcode.math_bits.lc_0190_reverse_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0190_ReverseBits_Approach1}.
 * Problem: Reverse Bits - https://leetcode.com/problems/reverse-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0190_ReverseBits_Approach1Test {

    private final Solution0190_ReverseBits_Approach1 solution = new Solution0190_ReverseBits_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 43261596
        // Output: 964176192
        int n = 43261596;
        int expected = 964176192;

        int actual = solution.reverseBits(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2147483644
        // Output: 1073741822
        int n = 2147483644;
        int expected = 1073741822;

        int actual = solution.reverseBits(n);

        assertEquals(expected, actual);
    }
}
