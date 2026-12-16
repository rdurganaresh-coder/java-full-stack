package leetcode.math_bits.lc_2413_smallest_even_multiple.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2413_SmallestEvenMultiple_Approach2}.
 * Problem: Smallest Even Multiple - https://leetcode.com/problems/smallest-even-multiple/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2413_SmallestEvenMultiple_Approach2Test {

    private final Solution2413_SmallestEvenMultiple_Approach2 solution = new Solution2413_SmallestEvenMultiple_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 10
        int n = 5;
        int expected = 10;

        int actual = solution.smallestEvenMultiple(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 6
        // Output: 6
        int n = 6;
        int expected = 6;

        int actual = solution.smallestEvenMultiple(n);

        assertEquals(expected, actual);
    }
}
