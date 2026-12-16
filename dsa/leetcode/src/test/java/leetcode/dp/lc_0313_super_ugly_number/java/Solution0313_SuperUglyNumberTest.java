package leetcode.dp.lc_0313_super_ugly_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0313_SuperUglyNumber}.
 * Problem: Super Ugly Number - https://leetcode.com/problems/super-ugly-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0313_SuperUglyNumberTest {

    private final Solution0313_SuperUglyNumber solution = new Solution0313_SuperUglyNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 12, primes = [2,7,13,19]
        // Output: 32
        int n = 12;
        int[] primes = new int[]{2, 7, 13, 19};
        int expected = 32;

        int actual = solution.nthSuperUglyNumber(n, primes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1, primes = [2,3,5]
        // Output: 1
        int n = 1;
        int[] primes = new int[]{2, 3, 5};
        int expected = 1;

        int actual = solution.nthSuperUglyNumber(n, primes);

        assertEquals(expected, actual);
    }
}
