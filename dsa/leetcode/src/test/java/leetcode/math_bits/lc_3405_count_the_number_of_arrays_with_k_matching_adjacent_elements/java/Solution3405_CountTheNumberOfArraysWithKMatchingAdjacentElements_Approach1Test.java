package leetcode.math_bits.lc_3405_count_the_number_of_arrays_with_k_matching_adjacent_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1}.
 * Problem: Count the Number of Arrays with K Matching Adjacent Elements - https://leetcode.com/problems/count-the-number-of-arrays-with-k-matching-adjacent-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1Test {

    private final Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1 solution = new Solution3405_CountTheNumberOfArraysWithKMatchingAdjacentElements_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, m = 2, k = 1
        // Output: 4
        int n = 3;
        int m = 2;
        int k = 1;
        int expected = 4;

        int actual = solution.countGoodArrays(n, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4, m = 2, k = 2
        // Output: 6
        int n = 4;
        int m = 2;
        int k = 2;
        int expected = 6;

        int actual = solution.countGoodArrays(n, m, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, m = 2, k = 0
        // Output: 2
        int n = 5;
        int m = 2;
        int k = 0;
        int expected = 2;

        int actual = solution.countGoodArrays(n, m, k);

        assertEquals(expected, actual);
    }
}
