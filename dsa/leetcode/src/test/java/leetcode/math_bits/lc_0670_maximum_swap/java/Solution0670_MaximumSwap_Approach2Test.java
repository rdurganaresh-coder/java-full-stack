package leetcode.math_bits.lc_0670_maximum_swap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0670_MaximumSwap_Approach2}.
 * Problem: Maximum Swap - https://leetcode.com/problems/maximum-swap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0670_MaximumSwap_Approach2Test {

    private final Solution0670_MaximumSwap_Approach2 solution = new Solution0670_MaximumSwap_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 2736
        // Output: 7236
        int num = 2736;
        int expected = 7236;

        int actual = solution.maximumSwap(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 9973
        // Output: 9973
        int num = 9973;
        int expected = 9973;

        int actual = solution.maximumSwap(num);

        assertEquals(expected, actual);
    }
}
