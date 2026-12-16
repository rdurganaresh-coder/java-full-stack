package leetcode.math_bits.lc_2997_minimum_number_of_operations_to_make_array_xor_equal_to_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2}.
 * Problem: Minimum Number of Operations to Make Array XOR Equal to K - https://leetcode.com/problems/minimum-number-of-operations-to-make-array-xor-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2Test {

    private final Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2 solution = new Solution2997_MinimumNumberOfOperationsToMakeArrayXorEqualToK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3,4], k = 1
        // Output: 2
        int[] nums = new int[]{2, 1, 3, 4};
        int k = 1;
        int expected = 2;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,0,2,0], k = 0
        // Output: 0
        int[] nums = new int[]{2, 0, 2, 0};
        int k = 0;
        int expected = 0;

        int actual = solution.minOperations(nums, k);

        assertEquals(expected, actual);
    }
}
