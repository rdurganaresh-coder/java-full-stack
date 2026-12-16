package leetcode.math_bits.lc_2657_find_the_prefix_common_array_of_two_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1}.
 * Problem: Find the Prefix Common Array of Two Arrays - https://leetcode.com/problems/find-the-prefix-common-array-of-two-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1Test {

    private final Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1 solution = new Solution2657_FindThePrefixCommonArrayOfTwoArrays_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  A = [1,3,2,4], B = [3,1,2,4]
        // Output: [0,2,3,4]
        int[] A = new int[]{1, 3, 2, 4};
        int[] B = new int[]{3, 1, 2, 4};
        int[] expected = new int[]{0, 2, 3, 4};

        int[] actual = solution.findThePrefixCommonArray(A, B);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  A = [2,3,1], B = [3,1,2]
        // Output: [0,1,3]
        int[] A = new int[]{2, 3, 1};
        int[] B = new int[]{3, 1, 2};
        int[] expected = new int[]{0, 1, 3};

        int[] actual = solution.findThePrefixCommonArray(A, B);

        assertArrayEquals(expected, actual);
    }
}
