package leetcode.heaps.lc_0420_strong_password_checker.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0420_StrongPasswordChecker}.
 * Problem: Strong Password Checker - https://leetcode.com/problems/strong-password-checker/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0420_StrongPasswordCheckerTest {

    private final Solution0420_StrongPasswordChecker solution = new Solution0420_StrongPasswordChecker();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  password = "a"
        // Output: 5
        String password = "a";
        int expected = 5;

        int actual = solution.strongPasswordChecker(password);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  password = "aA1"
        // Output: 3
        String password = "aA1";
        int expected = 3;

        int actual = solution.strongPasswordChecker(password);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  password = "1337C0d3"
        // Output: 0
        String password = "1337C0d3";
        int expected = 0;

        int actual = solution.strongPasswordChecker(password);

        assertEquals(expected, actual);
    }
}
