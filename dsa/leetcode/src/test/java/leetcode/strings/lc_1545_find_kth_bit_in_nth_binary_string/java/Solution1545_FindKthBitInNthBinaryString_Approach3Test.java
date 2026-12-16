package leetcode.strings.lc_1545_find_kth_bit_in_nth_binary_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1545_FindKthBitInNthBinaryString_Approach3}.
 * Problem: Find Kth Bit in Nth Binary String - https://leetcode.com/problems/find-kth-bit-in-nth-binary-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1545_FindKthBitInNthBinaryString_Approach3Test {

    private final Solution1545_FindKthBitInNthBinaryString_Approach3 solution = new Solution1545_FindKthBitInNthBinaryString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 1
        // Output: "0"
        int n = 3;
        int k = 1;
        char expected = '0';

        char actual = solution.findKthBit(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, k = 11
        // Output: "1"
        int n = 4;
        int k = 11;
        char expected = '1';

        char actual = solution.findKthBit(n, k);

        assertEquals(expected, actual);
    }
}
