package leetcode.math_bits.lc_2119_a_number_after_a_double_reversal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2119_ANumberAfterADoubleReversal_Approach1}.
 * Problem: A Number After a Double Reversal - https://leetcode.com/problems/a-number-after-a-double-reversal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2119_ANumberAfterADoubleReversal_Approach1Test {

    private final Solution2119_ANumberAfterADoubleReversal_Approach1 solution = new Solution2119_ANumberAfterADoubleReversal_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 526
        // Output: true
        int num = 526;
        boolean expected = true;

        boolean actual = solution.isSameAfterReversals(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 1800
        // Output: false
        int num = 1800;
        boolean expected = false;

        boolean actual = solution.isSameAfterReversals(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 0
        // Output: true
        int num = 0;
        boolean expected = true;

        boolean actual = solution.isSameAfterReversals(num);

        assertEquals(expected, actual);
    }
}
