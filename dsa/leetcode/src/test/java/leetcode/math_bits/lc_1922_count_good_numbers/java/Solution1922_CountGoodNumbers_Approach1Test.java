package leetcode.math_bits.lc_1922_count_good_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1922_CountGoodNumbers_Approach1}.
 * Problem: Count Good Numbers - https://leetcode.com/problems/count-good-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1922_CountGoodNumbers_Approach1Test {

    private final Solution1922_CountGoodNumbers_Approach1 solution = new Solution1922_CountGoodNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 5
        long n = 1L;
        int expected = 5;

        int actual = solution.countGoodNumbers(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4
        // Output: 400
        long n = 4L;
        int expected = 400;

        int actual = solution.countGoodNumbers(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 50
        // Output: 564908303
        long n = 50L;
        int expected = 564908303;

        int actual = solution.countGoodNumbers(n);

        assertEquals(expected, actual);
    }
}
