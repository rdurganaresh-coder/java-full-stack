package leetcode.math_bits.lc_2425_bitwise_xor_of_all_pairings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2425_BitwiseXorOfAllPairings_Approach3}.
 * Problem: Bitwise XOR of All Pairings - https://leetcode.com/problems/bitwise-xor-of-all-pairings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2425_BitwiseXorOfAllPairings_Approach3Test {

    private final Solution2425_BitwiseXorOfAllPairings_Approach3 solution = new Solution2425_BitwiseXorOfAllPairings_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,1,3], nums2 = [10,2,5,0]
        // Output: 13
        int[] nums1 = new int[]{2, 1, 3};
        int[] nums2 = new int[]{10, 2, 5, 0};
        int expected = 13;

        int actual = solution.xorAllNums(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,2], nums2 = [3,4]
        // Output: 0
        int[] nums1 = new int[]{1, 2};
        int[] nums2 = new int[]{3, 4};
        int expected = 0;

        int actual = solution.xorAllNums(nums1, nums2);

        assertEquals(expected, actual);
    }
}
