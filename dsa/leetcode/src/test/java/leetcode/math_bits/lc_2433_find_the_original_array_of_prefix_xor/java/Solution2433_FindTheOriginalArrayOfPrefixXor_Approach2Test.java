package leetcode.math_bits.lc_2433_find_the_original_array_of_prefix_xor.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2}.
 * Problem: Find The Original Array of Prefix Xor - https://leetcode.com/problems/find-the-original-array-of-prefix-xor/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2Test {

    private final Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2 solution = new Solution2433_FindTheOriginalArrayOfPrefixXor_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  pref = [5,2,0,3,1]
        // Output: [5,7,2,3,2]
        int[] pref = new int[]{5, 2, 0, 3, 1};
        int[] expected = new int[]{5, 7, 2, 3, 2};

        int[] actual = solution.findArray(pref);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  pref = [13]
        // Output: [13]
        int[] pref = new int[]{13};
        int[] expected = new int[]{13};

        int[] actual = solution.findArray(pref);

        assertArrayEquals(expected, actual);
    }
}
