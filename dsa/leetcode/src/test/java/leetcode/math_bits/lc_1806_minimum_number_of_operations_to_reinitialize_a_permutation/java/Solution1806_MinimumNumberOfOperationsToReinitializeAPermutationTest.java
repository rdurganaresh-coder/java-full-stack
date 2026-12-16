package leetcode.math_bits.lc_1806_minimum_number_of_operations_to_reinitialize_a_permutation.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation}.
 * Problem: Minimum Number of Operations to Reinitialize a Permutation - https://leetcode.com/problems/minimum-number-of-operations-to-reinitialize-a-permutation/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1806_MinimumNumberOfOperationsToReinitializeAPermutationTest {

    private final Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation solution = new Solution1806_MinimumNumberOfOperationsToReinitializeAPermutation();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 1
        int n = 2;
        int expected = 1;

        int actual = solution.reinitializePermutation(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4
        // Output: 2
        int n = 4;
        int expected = 2;

        int actual = solution.reinitializePermutation(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 6
        // Output: 4
        int n = 6;
        int expected = 4;

        int actual = solution.reinitializePermutation(n);

        assertEquals(expected, actual);
    }
}
