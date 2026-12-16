package leetcode.trees.lc_0440_k_th_smallest_in_lexicographical_order.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0440_KThSmallestInLexicographicalOrder_Approach1}.
 * Problem: K-th Smallest in Lexicographical Order - https://leetcode.com/problems/k-th-smallest-in-lexicographical-order/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0440_KThSmallestInLexicographicalOrder_Approach1Test {

    private final Solution0440_KThSmallestInLexicographicalOrder_Approach1 solution = new Solution0440_KThSmallestInLexicographicalOrder_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 13, k = 2
        // Output: 10
        int n = 13;
        int k = 2;
        int expected = 10;

        int actual = solution.findKthNumber(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, k = 1
        // Output: 1
        int n = 1;
        int k = 1;
        int expected = 1;

        int actual = solution.findKthNumber(n, k);

        assertEquals(expected, actual);
    }
}
