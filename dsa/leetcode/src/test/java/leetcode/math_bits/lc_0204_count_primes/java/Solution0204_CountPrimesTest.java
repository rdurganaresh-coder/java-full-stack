package leetcode.math_bits.lc_0204_count_primes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0204_CountPrimes}.
 * Problem: Count Primes - https://leetcode.com/problems/count-primes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0204_CountPrimesTest {

    private final Solution0204_CountPrimes solution = new Solution0204_CountPrimes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: 4
        int n = 10;
        int expected = 4;

        int actual = solution.countPrimes(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 0
        // Output: 0
        int n = 0;
        int expected = 0;

        int actual = solution.countPrimes(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 1
        // Output: 0
        int n = 1;
        int expected = 0;

        int actual = solution.countPrimes(n);

        assertEquals(expected, actual);
    }
}
