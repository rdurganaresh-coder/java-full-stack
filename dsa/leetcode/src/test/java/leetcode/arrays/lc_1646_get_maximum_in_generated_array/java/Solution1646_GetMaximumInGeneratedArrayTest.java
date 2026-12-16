package leetcode.arrays.lc_1646_get_maximum_in_generated_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1646_GetMaximumInGeneratedArray}.
 * Problem: Get Maximum in Generated Array - https://leetcode.com/problems/get-maximum-in-generated-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1646_GetMaximumInGeneratedArrayTest {

    private final Solution1646_GetMaximumInGeneratedArray solution = new Solution1646_GetMaximumInGeneratedArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7
        // Output: 3
        int n = 7;
        int expected = 3;

        int actual = solution.getMaximumGenerated(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 1
        int n = 2;
        int expected = 1;

        int actual = solution.getMaximumGenerated(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3
        // Output: 2
        int n = 3;
        int expected = 2;

        int actual = solution.getMaximumGenerated(n);

        assertEquals(expected, actual);
    }
}
