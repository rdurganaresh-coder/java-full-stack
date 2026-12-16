package leetcode.math_bits.lc_2607_make_k_subarray_sums_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2607_MakeKSubarraySumsEqual_Approach2}.
 * Problem: Make K-Subarray Sums Equal - https://leetcode.com/problems/make-k-subarray-sums-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2607_MakeKSubarraySumsEqual_Approach2Test {

    private final Solution2607_MakeKSubarraySumsEqual_Approach2 solution = new Solution2607_MakeKSubarraySumsEqual_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,4,1,3], k = 2
        // Output: 1
        int[] arr = new int[]{1, 4, 1, 3};
        int k = 2;
        long expected = 1L;

        long actual = solution.makeSubKSumEqual(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [2,5,5,7], k = 3
        // Output: 5
        int[] arr = new int[]{2, 5, 5, 7};
        int k = 3;
        long expected = 5L;

        long actual = solution.makeSubKSumEqual(arr, k);

        assertEquals(expected, actual);
    }
}
