package leetcode.math_bits.lc_1952_three_divisors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1952_ThreeDivisors}.
 * Problem: Three Divisors - https://leetcode.com/problems/three-divisors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1952_ThreeDivisorsTest {

    private final Solution1952_ThreeDivisors solution = new Solution1952_ThreeDivisors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: false
        int n = 2;
        boolean expected = false;

        boolean actual = solution.isThree(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4
        // Output: true
        int n = 4;
        boolean expected = true;

        boolean actual = solution.isThree(n);

        assertEquals(expected, actual);
    }
}
