package leetcode.math_bits.lc_2835_minimum_operations_to_form_subsequence_with_target_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum}.
 * Problem: Minimum Operations to Form Subsequence With Target Sum - https://leetcode.com/problems/minimum-operations-to-form-subsequence-with-target-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2835_MinimumOperationsToFormSubsequenceWithTargetSumTest {

    private final Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum solution = new Solution2835_MinimumOperationsToFormSubsequenceWithTargetSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,8], target = 7
        // Output: 1
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 8));
        int target = 7;
        int expected = 1;

        int actual = solution.minOperations(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,32,1,2], target = 12
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(1, 32, 1, 2));
        int target = 12;
        int expected = 2;

        int actual = solution.minOperations(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,32,1], target = 35
        // Output: -1
        List<Integer> nums = new ArrayList<>(List.of(1, 32, 1));
        int target = 35;
        int expected = -1;

        int actual = solution.minOperations(nums, target);

        assertEquals(expected, actual);
    }
}
