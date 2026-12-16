package leetcode.dp.lc_1137_n_th_tribonacci_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1137_NThTribonacciNumber}.
 * Problem: N-th Tribonacci Number - https://leetcode.com/problems/n-th-tribonacci-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1137_NThTribonacciNumberTest {

    private final Solution1137_NThTribonacciNumber solution = new Solution1137_NThTribonacciNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: 4
        int n = 4;
        int expected = 4;

        int actual = solution.tribonacci(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 25
        // Output: 1389537
        int n = 25;
        int expected = 1389537;

        int actual = solution.tribonacci(n);

        assertEquals(expected, actual);
    }
}
