package leetcode.math_bits.lc_1720_decode_xored_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1720_DecodeXoredArray}.
 * Problem: Decode XORed Array - https://leetcode.com/problems/decode-xored-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1720_DecodeXoredArrayTest {

    private final Solution1720_DecodeXoredArray solution = new Solution1720_DecodeXoredArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  encoded = [1,2,3], first = 1
        // Output: [1,0,2,1]
        int[] encoded = new int[]{1, 2, 3};
        int first = 1;
        int[] expected = new int[]{1, 0, 2, 1};

        int[] actual = solution.decode(encoded, first);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  encoded = [6,2,7,3], first = 4
        // Output: [4,2,0,7,4]
        int[] encoded = new int[]{6, 2, 7, 3};
        int first = 4;
        int[] expected = new int[]{4, 2, 0, 7, 4};

        int[] actual = solution.decode(encoded, first);

        assertArrayEquals(expected, actual);
    }
}
