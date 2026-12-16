package leetcode.dp.lc_0343_integer_break.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0343_IntegerBreak_Approach2}.
 * Problem: Integer Break - https://leetcode.com/problems/integer-break/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0343_IntegerBreak_Approach2Test {

    private final Solution0343_IntegerBreak_Approach2 solution = new Solution0343_IntegerBreak_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: 1
        int n = 2;
        int expected = 1;

        int actual = solution.integerBreak(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: 36
        int n = 10;
        int expected = 36;

        int actual = solution.integerBreak(n);

        assertEquals(expected, actual);
    }
}
