package leetcode.dp.lc_1611_minimum_one_bit_operations_to_make_integers_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1}.
 * Problem: Minimum One Bit Operations to Make Integers Zero - https://leetcode.com/problems/minimum-one-bit-operations-to-make-integers-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1Test {

    private final Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1 solution = new Solution1611_MinimumOneBitOperationsToMakeIntegersZero_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 2
        int n = 3;
        int expected = 2;

        int actual = solution.minimumOneBitOperations(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6
        // Output: 4
        int n = 6;
        int expected = 4;

        int actual = solution.minimumOneBitOperations(n);

        assertEquals(expected, actual);
    }
}
