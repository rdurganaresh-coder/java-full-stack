package leetcode.dp.lc_1547_minimum_cost_to_cut_a_stick.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1547_MinimumCostToCutAStick_Approach1}.
 * Problem: Minimum Cost to Cut a Stick - https://leetcode.com/problems/minimum-cost-to-cut-a-stick/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1547_MinimumCostToCutAStick_Approach1Test {

    private final Solution1547_MinimumCostToCutAStick_Approach1 solution = new Solution1547_MinimumCostToCutAStick_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 7, cuts = [1,3,4,5]
        // Output: 16
        int n = 7;
        int[] cuts = new int[]{1, 3, 4, 5};
        int expected = 16;

        int actual = solution.minCost(n, cuts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 9, cuts = [5,6,1,4,2]
        // Output: 22
        int n = 9;
        int[] cuts = new int[]{5, 6, 1, 4, 2};
        int expected = 22;

        int actual = solution.minCost(n, cuts);

        assertEquals(expected, actual);
    }
}
