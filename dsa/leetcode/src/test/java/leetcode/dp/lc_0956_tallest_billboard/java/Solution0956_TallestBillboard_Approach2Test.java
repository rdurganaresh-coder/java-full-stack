package leetcode.dp.lc_0956_tallest_billboard.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0956_TallestBillboard_Approach2}.
 * Problem: Tallest Billboard - https://leetcode.com/problems/tallest-billboard/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0956_TallestBillboard_Approach2Test {

    private final Solution0956_TallestBillboard_Approach2 solution = new Solution0956_TallestBillboard_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rods = [1,2,3,6]
        // Output: 6
        int[] rods = new int[]{1, 2, 3, 6};
        int expected = 6;

        int actual = solution.tallestBillboard(rods);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rods = [1,2,3,4,5,6]
        // Output: 10
        int[] rods = new int[]{1, 2, 3, 4, 5, 6};
        int expected = 10;

        int actual = solution.tallestBillboard(rods);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rods = [1,2]
        // Output: 0
        int[] rods = new int[]{1, 2};
        int expected = 0;

        int actual = solution.tallestBillboard(rods);

        assertEquals(expected, actual);
    }
}
