package leetcode.math_bits.lc_1734_decode_xored_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1734_DecodeXoredPermutation_Approach2}.
 * Problem: Decode XORed Permutation - https://leetcode.com/problems/decode-xored-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1734_DecodeXoredPermutation_Approach2Test {

    private final Solution1734_DecodeXoredPermutation_Approach2 solution = new Solution1734_DecodeXoredPermutation_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  encoded = [3,1]
        // Output: [1,2,3]
        int[] encoded = new int[]{3, 1};
        int[] expected = new int[]{1, 2, 3};

        int[] actual = solution.decode(encoded);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  encoded = [6,5,4,6]
        // Output: [2,4,1,5,3]
        int[] encoded = new int[]{6, 5, 4, 6};
        int[] expected = new int[]{2, 4, 1, 5, 3};

        int[] actual = solution.decode(encoded);

        assertArrayEquals(expected, actual);
    }
}
