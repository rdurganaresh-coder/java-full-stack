package leetcode.math_bits.lc_1808_maximize_number_of_nice_divisors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1808_MaximizeNumberOfNiceDivisors}.
 * Problem: Maximize Number of Nice Divisors - https://leetcode.com/problems/maximize-number-of-nice-divisors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1808_MaximizeNumberOfNiceDivisorsTest {

    private final Solution1808_MaximizeNumberOfNiceDivisors solution = new Solution1808_MaximizeNumberOfNiceDivisors();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  primeFactors = 5
        // Output: 6
        int n = 5;
        int expected = 6;

        int actual = solution.maxNiceDivisors(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  primeFactors = 8
        // Output: 18
        int n = 8;
        int expected = 18;

        int actual = solution.maxNiceDivisors(n);

        assertEquals(expected, actual);
    }
}
