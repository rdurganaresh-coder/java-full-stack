package leetcode.math_bits.lc_2939_maximum_xor_product.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2939_MaximumXorProduct_Approach1}.
 * Problem: Maximum Xor Product - https://leetcode.com/problems/maximum-xor-product/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2939_MaximumXorProduct_Approach1Test {

    private final Solution2939_MaximumXorProduct_Approach1 solution = new Solution2939_MaximumXorProduct_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 12, b = 5, n = 4
        // Output: 98
        long a = 12L;
        long b = 5L;
        int n = 4;
        int expected = 98;

        int actual = solution.maximumXorProduct(a, b, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 6, b = 7 , n = 5
        // Output: 930
        long a = 6L;
        long b = 7L;
        int n = 5;
        int expected = 930;

        int actual = solution.maximumXorProduct(a, b, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  a = 1, b = 6, n = 3
        // Output: 12
        long a = 1L;
        long b = 6L;
        int n = 3;
        int expected = 12;

        int actual = solution.maximumXorProduct(a, b, n);

        assertEquals(expected, actual);
    }
}
