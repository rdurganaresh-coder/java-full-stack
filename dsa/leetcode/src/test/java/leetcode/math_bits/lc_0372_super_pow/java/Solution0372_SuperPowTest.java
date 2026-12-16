package leetcode.math_bits.lc_0372_super_pow.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0372_SuperPow}.
 * Problem: Super Pow - https://leetcode.com/problems/super-pow/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0372_SuperPowTest {

    private final Solution0372_SuperPow solution = new Solution0372_SuperPow();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 2, b = [3]
        // Output: 8
        int a = 2;
        int[] b = new int[]{3};
        int expected = 8;

        int actual = solution.superPow(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 2, b = [1,0]
        // Output: 1024
        int a = 2;
        int[] b = new int[]{1, 0};
        int expected = 1024;

        int actual = solution.superPow(a, b);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  a = 1, b = [4,3,3,8,5,2]
        // Output: 1
        int a = 1;
        int[] b = new int[]{4, 3, 3, 8, 5, 2};
        int expected = 1;

        int actual = solution.superPow(a, b);

        assertEquals(expected, actual);
    }
}
