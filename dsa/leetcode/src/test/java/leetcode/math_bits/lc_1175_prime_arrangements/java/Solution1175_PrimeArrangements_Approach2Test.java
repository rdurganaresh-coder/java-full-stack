package leetcode.math_bits.lc_1175_prime_arrangements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1175_PrimeArrangements_Approach2}.
 * Problem: Prime Arrangements - https://leetcode.com/problems/prime-arrangements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1175_PrimeArrangements_Approach2Test {

    private final Solution1175_PrimeArrangements_Approach2 solution = new Solution1175_PrimeArrangements_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 12
        int n = 5;
        int expected = 12;

        int actual = solution.numPrimeArrangements(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 100
        // Output: 682289015
        int n = 100;
        int expected = 682289015;

        int actual = solution.numPrimeArrangements(n);

        assertEquals(expected, actual);
    }
}
