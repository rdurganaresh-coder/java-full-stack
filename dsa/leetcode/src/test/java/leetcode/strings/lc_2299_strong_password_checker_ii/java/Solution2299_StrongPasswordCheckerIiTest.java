package leetcode.strings.lc_2299_strong_password_checker_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2299_StrongPasswordCheckerIi}.
 * Problem: Strong Password Checker II - https://leetcode.com/problems/strong-password-checker-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2299_StrongPasswordCheckerIiTest {

    private final Solution2299_StrongPasswordCheckerIi solution = new Solution2299_StrongPasswordCheckerIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  password = "IloveLe3tcode!"
        // Output: true
        String password = "IloveLe3tcode!";
        boolean expected = true;

        boolean actual = solution.strongPasswordCheckerII(password);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  password = "Me+You--IsMyDream"
        // Output: false
        String password = "Me+You--IsMyDream";
        boolean expected = false;

        boolean actual = solution.strongPasswordCheckerII(password);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  password = "1aB!"
        // Output: false
        String password = "1aB!";
        boolean expected = false;

        boolean actual = solution.strongPasswordCheckerII(password);

        assertEquals(expected, actual);
    }
}
