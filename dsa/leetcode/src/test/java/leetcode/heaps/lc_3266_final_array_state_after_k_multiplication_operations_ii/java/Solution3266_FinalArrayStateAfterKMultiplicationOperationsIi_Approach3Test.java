package leetcode.heaps.lc_3266_final_array_state_after_k_multiplication_operations_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3}.
 * Problem: Final Array State After K Multiplication Operations II - https://leetcode.com/problems/final-array-state-after-k-multiplication-operations-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3Test {

    private final Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3 solution = new Solution3266_FinalArrayStateAfterKMultiplicationOperationsIi_Approach3();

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
        // Input:  nums = [100000,2000], k = 2, multiplier = 1000000
        // Output: [999999307,999999993]
        int[] nums = new int[]{100000, 2000};
        int k = 2;
        int multiplier = 1000000;
        int[] expected = new int[]{999999307, 999999993};

        int[] actual = solution.getFinalState(nums, k, multiplier);

        assertArrayEquals(expected, actual);
    }
}
