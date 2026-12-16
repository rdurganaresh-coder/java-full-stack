package leetcode.heaps.lc_3264_final_array_state_after_k_multiplication_operations_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2}.
 * Problem: Final Array State After K Multiplication Operations I - https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2Test {

    private final Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2 solution = new Solution3264_FinalArrayStateAfterKMultiplicationOperationsI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3,5,6], k = 5, multiplier = 2
        // Output: [8,4,6,5,6]
        int[] nums = new int[]{2, 1, 3, 5, 6};
        int k = 5;
        int multiplier = 2;
        int[] expected = new int[]{8, 4, 6, 5, 6};

        int[] actual = solution.getFinalState(nums, k, multiplier);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2], k = 3, multiplier = 4
        // Output: [16,8]
        int[] nums = new int[]{1, 2};
        int k = 3;
        int multiplier = 4;
        int[] expected = new int[]{16, 8};

        int[] actual = solution.getFinalState(nums, k, multiplier);

        assertArrayEquals(expected, actual);
    }
}
