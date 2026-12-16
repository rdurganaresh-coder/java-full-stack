package leetcode.math_bits.lc_3091_apply_operations_to_make_sum_of_array_greater_than_or_equal_to.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK}.
 * Problem: Apply Operations to Make Sum of Array Greater Than or Equal to k - https://leetcode.com/problems/apply-operations-to-make-sum-of-array-greater-than-or-equal-to-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToKTest {

    private final Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK solution = new Solution3091_ApplyOperationsToMakeSumOfArrayGreaterThanOrEqualToK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 11
        // Output: 5
        int k = 11;
        int expected = 5;

        int actual = solution.minOperations(k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 1
        // Output: 0
        int k = 1;
        int expected = 0;

        int actual = solution.minOperations(k);

        assertEquals(expected, actual);
    }
}
