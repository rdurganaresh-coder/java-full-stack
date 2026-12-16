package leetcode.dp.lc_0509_fibonacci_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0509_FibonacciNumber}.
 * Problem: Fibonacci Number - https://leetcode.com/problems/fibonacci-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0509_FibonacciNumberTest {

    private final Solution0509_FibonacciNumber solution = new Solution0509_FibonacciNumber();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 1
        int n = 2;
        int expected = 1;

        int actual = solution.fib(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3
        // Output: 2
        int n = 3;
        int expected = 2;

        int actual = solution.fib(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4
        // Output: 3
        int n = 4;
        int expected = 3;

        int actual = solution.fib(n);

        assertEquals(expected, actual);
    }
}
