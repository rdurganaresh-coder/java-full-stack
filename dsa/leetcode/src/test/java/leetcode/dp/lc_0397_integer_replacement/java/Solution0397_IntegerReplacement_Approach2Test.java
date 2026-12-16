package leetcode.dp.lc_0397_integer_replacement.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0397_IntegerReplacement_Approach2}.
 * Problem: Integer Replacement - https://leetcode.com/problems/integer-replacement/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0397_IntegerReplacement_Approach2Test {

    private final Solution0397_IntegerReplacement_Approach2 solution = new Solution0397_IntegerReplacement_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 8
        // Output: 3
        int n = 8;
        int expected = 3;

        int actual = solution.integerReplacement(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 7
        // Output: 4
        int n = 7;
        int expected = 4;

        int actual = solution.integerReplacement(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4
        // Output: 2
        int n = 4;
        int expected = 2;

        int actual = solution.integerReplacement(n);

        assertEquals(expected, actual);
    }
}
