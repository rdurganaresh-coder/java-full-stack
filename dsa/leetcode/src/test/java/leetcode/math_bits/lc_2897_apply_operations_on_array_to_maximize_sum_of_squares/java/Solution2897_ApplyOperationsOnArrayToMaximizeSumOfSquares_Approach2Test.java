package leetcode.math_bits.lc_2897_apply_operations_on_array_to_maximize_sum_of_squares.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2}.
 * Problem: Apply Operations on Array to Maximize Sum of Squares - https://leetcode.com/problems/apply-operations-on-array-to-maximize-sum-of-squares/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2Test {

    private final Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2 solution = new Solution2897_ApplyOperationsOnArrayToMaximizeSumOfSquares_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,6,5,8], k = 2
        // Output: 261
        List<Integer> nums = new ArrayList<>(List.of(2, 6, 5, 8));
        int k = 2;
        int expected = 261;

        int actual = solution.maxSum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,4,7], k = 3
        // Output: 90
        List<Integer> nums = new ArrayList<>(List.of(4, 5, 4, 7));
        int k = 3;
        int expected = 90;

        int actual = solution.maxSum(nums, k);

        assertEquals(expected, actual);
    }
}
