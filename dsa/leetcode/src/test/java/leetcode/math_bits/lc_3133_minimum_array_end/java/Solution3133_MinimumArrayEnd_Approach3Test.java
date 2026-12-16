package leetcode.math_bits.lc_3133_minimum_array_end.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3133_MinimumArrayEnd_Approach3}.
 * Problem: Minimum Array End - https://leetcode.com/problems/minimum-array-end/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3133_MinimumArrayEnd_Approach3Test {

    private final Solution3133_MinimumArrayEnd_Approach3 solution = new Solution3133_MinimumArrayEnd_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, x = 4
        // Output: 6
        int n = 3;
        int x = 4;
        long expected = 6L;

        long actual = solution.minEnd(n, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2, x = 7
        // Output: 15
        int n = 2;
        int x = 7;
        long expected = 15L;

        long actual = solution.minEnd(n, x);

        assertEquals(expected, actual);
    }
}
