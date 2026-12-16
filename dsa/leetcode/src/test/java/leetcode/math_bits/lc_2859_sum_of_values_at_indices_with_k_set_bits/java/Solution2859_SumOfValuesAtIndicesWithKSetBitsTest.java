package leetcode.math_bits.lc_2859_sum_of_values_at_indices_with_k_set_bits.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2859_SumOfValuesAtIndicesWithKSetBits}.
 * Problem: Sum of Values at Indices With K Set Bits - https://leetcode.com/problems/sum-of-values-at-indices-with-k-set-bits/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2859_SumOfValuesAtIndicesWithKSetBitsTest {

    private final Solution2859_SumOfValuesAtIndicesWithKSetBits solution = new Solution2859_SumOfValuesAtIndicesWithKSetBits();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,10,1,5,2], k = 1
        // Output: 13
        List<Integer> nums = new ArrayList<>(List.of(5, 10, 1, 5, 2));
        int k = 1;
        int expected = 13;

        int actual = solution.sumIndicesWithKSetBits(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,3,2,1], k = 2
        // Output: 1
        List<Integer> nums = new ArrayList<>(List.of(4, 3, 2, 1));
        int k = 2;
        int expected = 1;

        int actual = solution.sumIndicesWithKSetBits(nums, k);

        assertEquals(expected, actual);
    }
}
