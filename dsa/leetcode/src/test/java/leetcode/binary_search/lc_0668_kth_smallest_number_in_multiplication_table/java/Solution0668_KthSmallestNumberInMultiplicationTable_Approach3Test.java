package leetcode.binary_search.lc_0668_kth_smallest_number_in_multiplication_table.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0668_KthSmallestNumberInMultiplicationTable_Approach3}.
 * Problem: Kth Smallest Number in Multiplication Table - https://leetcode.com/problems/kth-smallest-number-in-multiplication-table/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0668_KthSmallestNumberInMultiplicationTable_Approach3Test {

    private final Solution0668_KthSmallestNumberInMultiplicationTable_Approach3 solution = new Solution0668_KthSmallestNumberInMultiplicationTable_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 3, n = 3, k = 5
        // Output: 3
        int m = 3;
        int n = 3;
        int k = 5;
        int expected = 3;

        int actual = solution.findKthNumber(m, n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 2, n = 3, k = 6
        // Output: 6
        int m = 2;
        int n = 3;
        int k = 6;
        int expected = 6;

        int actual = solution.findKthNumber(m, n, k);

        assertEquals(expected, actual);
    }
}
