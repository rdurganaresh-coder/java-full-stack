package leetcode.binary_search.lc_0441_arranging_coins.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0441_ArrangingCoins_Approach2}.
 * Problem: Arranging Coins - https://leetcode.com/problems/arranging-coins/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0441_ArrangingCoins_Approach2Test {

    private final Solution0441_ArrangingCoins_Approach2 solution = new Solution0441_ArrangingCoins_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 2
        int n = 5;
        int expected = 2;

        int actual = solution.arrangeCoins(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 8
        // Output: 3
        int n = 8;
        int expected = 3;

        int actual = solution.arrangeCoins(n);

        assertEquals(expected, actual);
    }
}
