package leetcode.dp.lc_1866_number_of_ways_to_rearrange_sticks_with_k_sticks_visible.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1}.
 * Problem: Number of Ways to Rearrange Sticks With K Sticks Visible - https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1Test {

    private final Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1 solution = new Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 2
        // Output: 3
        int n = 3;
        int k = 2;
        int expected = 3;

        int actual = solution.rearrangeSticks(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, k = 5
        // Output: 1
        int n = 5;
        int k = 5;
        int expected = 1;

        int actual = solution.rearrangeSticks(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 20, k = 11
        // Output: 647427950
        int n = 20;
        int k = 11;
        int expected = 647427950;

        int actual = solution.rearrangeSticks(n, k);

        assertEquals(expected, actual);
    }
}
