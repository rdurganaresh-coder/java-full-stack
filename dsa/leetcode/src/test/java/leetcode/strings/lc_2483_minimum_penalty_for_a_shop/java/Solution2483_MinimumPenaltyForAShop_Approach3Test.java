package leetcode.strings.lc_2483_minimum_penalty_for_a_shop.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2483_MinimumPenaltyForAShop_Approach3}.
 * Problem: Minimum Penalty for a Shop - https://leetcode.com/problems/minimum-penalty-for-a-shop/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2483_MinimumPenaltyForAShop_Approach3Test {

    private final Solution2483_MinimumPenaltyForAShop_Approach3 solution = new Solution2483_MinimumPenaltyForAShop_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  customers = "YYNY"
        // Output: 2
        String s = "YYNY";
        int expected = 2;

        int actual = solution.bestClosingTime(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  customers = "NNNNN"
        // Output: 0
        String s = "NNNNN";
        int expected = 0;

        int actual = solution.bestClosingTime(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  customers = "YYYY"
        // Output: 4
        String s = "YYYY";
        int expected = 4;

        int actual = solution.bestClosingTime(s);

        assertEquals(expected, actual);
    }
}
