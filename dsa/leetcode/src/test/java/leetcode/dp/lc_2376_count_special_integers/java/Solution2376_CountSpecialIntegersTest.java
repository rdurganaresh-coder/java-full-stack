package leetcode.dp.lc_2376_count_special_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2376_CountSpecialIntegers}.
 * Problem: Count Special Integers - https://leetcode.com/problems/count-special-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2376_CountSpecialIntegersTest {

    private final Solution2376_CountSpecialIntegers solution = new Solution2376_CountSpecialIntegers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 20
        // Output: 19
        int n = 20;
        int expected = 19;

        int actual = solution.countSpecialNumbers(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5
        // Output: 5
        int n = 5;
        int expected = 5;

        int actual = solution.countSpecialNumbers(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 135
        // Output: 110
        int n = 135;
        int expected = 110;

        int actual = solution.countSpecialNumbers(n);

        assertEquals(expected, actual);
    }
}
